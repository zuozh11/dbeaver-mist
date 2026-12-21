package mist;

import org.eclipse.swt.SWT;
import org.eclipse.swt.graphics.*;
import org.eclipse.swt.layout.*;
import org.eclipse.swt.widgets.*;
import org.jkiss.dbeaver.model.data.DBDAttributeBinding;
import org.jkiss.dbeaver.ui.controls.resultset.IResultSetController;
import org.jkiss.dbeaver.ui.controls.resultset.spreadsheet.SpreadsheetPresentation;

/** Keep DBeaver's own grid, editing, formatting, copy and transaction handling. */
public final class MistGrid extends SpreadsheetPresentation {
    private Canvas strip;
    private boolean metadata;
    private int first;
    private int slots = 1;

    @Override public void createPresentation(IResultSetController controller, Composite parent) {
        Composite container = new Composite(parent, SWT.NONE);
        container.setLayoutData(new GridData(SWT.FILL, SWT.FILL, true, true));
        GridLayout layout = new GridLayout();
        layout.marginHeight = layout.marginWidth = layout.verticalSpacing = 0;
        container.setLayout(layout);
        super.createPresentation(controller, container);
        strip = new Canvas(container, SWT.DOUBLE_BUFFERED | SWT.NO_FOCUS);
        GridData data = new GridData(SWT.FILL, SWT.CENTER, true, false);
        data.heightHint = 94;
        strip.setLayoutData(data);
        strip.setToolTipText("切换字段或行详情 · 左右翻页查看更多列 · 单击字段定位");
        strip.addPaintListener(e -> paint(e.gc));
        strip.addListener(SWT.MouseDown, e -> {
            int w = strip.getClientArea().width;
            if (e.y < 35) {
                if (e.x < 135) metadata = e.x < 62;
                else if (e.x > w - 66) first += e.x > w - 34 ? slots : -slots;
            } else if (e.x >= 10 && e.x < w-10 && !controller.isRecordMode()) {
                int i = first + (e.x - 10) / Math.max(1, (w-20)/slots);
                var grid = getSpreadsheet();
                if (i < grid.getColumnCount() && grid.getColumnElement(i) instanceof DBDAttributeBinding attr) {
                    setCurrentAttribute(attr);
                    showAttribute(attr);
                    grid.setFocus();
                }
            }
            strip.redraw();
        });
        getSpreadsheet().addCursorChangeListener(e -> {
            var col = getSpreadsheet().getFocusColumn();
            if (col != null && !strip.isDisposed()) {
                int index = col.getIndex();
                if (index < first || index >= first + slots) first = Math.max(0, index / slots * slots);
                strip.redraw();
            }
        });
        addSelectionChangedListener(e -> redrawStrip());
    }

    private void redrawStrip() {
        if (strip != null && !strip.isDisposed()) strip.redraw();
    }

    @Override public void refreshData(boolean refreshMetadata, boolean append, boolean keepState) {
        super.refreshData(refreshMetadata, append, keepState);
        redrawStrip();
    }

    @Override public void updateValueView() {
        super.updateValueView();
        redrawStrip();
    }

    private static void text(GC gc, String value, int x, int y, Color color) {
        gc.setForeground(color);
        gc.drawText(value, x, y, true);
    }

    private void paint(GC gc) {
        var grid = getSpreadsheet();
        if (grid == null || grid.isDisposed()) return;
        int w = strip.getClientArea().width;
        if (w < 40) return;
        boolean dark = grid.getBackground().getGreen() < 138;
        // SWT 4.17+ colors do not own native handles.
        Color bg = dark ? new Color(25,26,32) : new Color(247,250,255);
        Color edge = dark ? new Color(45,46,54) : new Color(218,228,241);
        Color muted = dark ? new Color(173,176,191) : new Color(83,103,130);
        Color accent = dark ? new Color(167,162,255) : new Color(12,99,209);
        Color ink = dark ? new Color(224,225,234) : new Color(27,44,68);
        gc.setAntialias(SWT.ON);
        gc.setBackground(bg);
        gc.fillRectangle(strip.getClientArea());
        gc.setForeground(edge);
        gc.drawLine(0, 0, w, 0);
        gc.setBackground(dark ? new Color(48,45,75) : new Color(222,237,255));
        gc.fillRoundRectangle(metadata ? 10 : 64, 6, metadata ? 50 : 64, 25, 12, 12);
        text(gc, "字段", 22, 10, metadata ? accent : muted);
        text(gc, "行详情", 76, 10, metadata ? muted : accent);
        if (controller.isRecordMode()) {
            text(gc, "切回表格模式查看行详情", 16, 49, muted);
            return;
        }
        var row = grid.getFocusRow();
        int count = grid.getColumnCount();
        slots = Math.max(1, (w-20)/173);
        first = Math.max(0, Math.min(first, Math.max(0, count-slots)));
        if (w >= 320) {
            String position = row == null ? "" : "第 " + (row.getVisualPosition()+1) + " 行    ";
            String label = position + (count == 0 ? "0" : (first+1)+"–"+Math.min(first+slots,count))+" / "+count+" 列";
            text(gc, label, w-78-gc.textExtent(label).x, 10, muted);
            text(gc, "‹", w-53, 9, first > 0 ? accent : muted);
            text(gc, "›", w-25, 9, first+slots < count ? accent : muted);
        }
        if (!metadata && row == null) {
            text(gc, "选择一行查看详情", 16, 49, muted);
            return;
        }
        int width = (w-20)/slots;
        Rectangle clip = gc.getClipping();
        for (int i=first; i<Math.min(count, first+slots); ++i) {
            var column = grid.getColumn(i);
            int x = 10 + (i-first)*width;
            gc.setForeground(edge);
            if (i != first) gc.drawLine(x, 41, x, 81);
            gc.setClipping(clip.intersection(new Rectangle(x+6, 36, Math.max(1,width-14), 54)));
            text(gc, grid.getLabelProvider().getText(column), x+8, 38, muted);
            String value = "—";
            if (metadata) {
                if (column.getElement() instanceof DBDAttributeBinding a) value = a.getTypeName();
            } else {
                // Only the formatted grid text, never raw values, streams or full-text providers.
                var info = grid.getContentProvider().getCellInfo(column, row, false);
                if (info != null && info.text instanceof CharSequence cs) value = cs.subSequence(0, Math.min(128, cs.length())).toString();
            }
            if (value == null) value = "—";
            value = value.replace('\n',' ').replace('\r',' ');
            if (gc.textExtent(value).x > width-18) {
                int n = Math.min(value.length(), Math.max(1,(width-30)/7));
                while (n>1 && gc.textExtent(value.substring(0,n)+"…").x > width-18) --n;
                value = value.substring(0,n)+"…";
            }
            text(gc, value, x+8, 61, column == grid.getFocusColumn() ? accent : ink);
            gc.setClipping(clip);
        }
    }
}
