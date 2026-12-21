# Mist · 晴空

为 macOS 上的 DBeaver Community 26.3.x 制作的界面插件。一个离线 ZIP 包含两套外观和一个可选的结果视图。

- **Mist Light · 晴空亮色** 使用雾蓝导航区、白色表格、蓝色选区和低对比度分隔线。
- **Mist Dark · 晴空深色** 使用深蓝灰导航区、墨蓝表格和浅蓝选区。
- **晴空网格** 沿用 DBeaver 的表格，在底部加上「行详情 / 字段」。点左右箭头翻列，点字段定位到对应列。长值在底栏省略，完整内容仍在原网格中查看。

插件保留 DBeaver 的系统窗口、工具栏、连接标签绘制和数据编辑逻辑。不会导入连接、修改提交模式或执行 SQL。主题颜色受现有手动配色、系统控件和连接类型设置影响。

## 安装

1. 在 Releases 下载 `Mist-DBeaver-1.0.0.zip`，保留 ZIP，无需解压。先保存脚本，处理尚未提交的事务，以便重启。
2. 在 DBeaver 打开「帮助 → 安装新软件」，点「添加… → 归档…（Archive…）」选择 ZIP。名称可填 Mist。
3. 展开「Mist · DBeaver 晴空」，勾选「Mist for DBeaver · 晴空双主题」。可取消底部的「Contact all update sites during install」以便离线安装。若列表为空，取消「Group items by category」后确认是否已安装。
4. 按向导继续。此版本未签名，只在核对来源和 SHA-256 后信任本次安装的 Mist，保留全局安全设置。完成后重启 DBeaver。
5. 进入「DBeaver → 设置 / 偏好设置 → 用户界面 → 外观」，在应用主题一栏选择 Mist Light 或 Mist Dark，应用并按提示重启。若主题框被锁定，先关闭跟随系统主题。
6. 打开一张表的「数据」页或 SQL 查询结果。在左侧「网格 / 文本」附近选择「晴空网格」以显示底栏。只想换颜色时继续使用原「网格」即可。

## 恢复和卸载

先切回「网格」并选回原来的应用主题。打开「帮助 → 安装新软件」，点窗口下方的「already installed」，在「已安装的软件」选中 Mist for DBeaver，点「卸载…」，核对列表，完成并重启。删除安装站点本身不会卸载插件。

## 兼容性和验证

在 macOS 的 DBeaver Community 26.3.1 副本中通过 P2 安装和卸载，确认 Eclipse 主题引擎识别并切换两个主题、DBeaver 结果视图注册表能实例化晴空网格。没有接入真实数据库检验底栏，未完成工作台外观、编辑和滚动的实机验收。此版作为预发布提供。遇到显示异常可随时切回原网格或内置主题。

## 构建

macOS 上使用 JDK 25，将 JAVA_HOME 指向 JDK，运行 `./build.sh`。默认从 /Applications/DBeaver.app/Contents/Eclipse 读取依赖，也可设置 DBEAVER_ECLIPSE。脚本在临时目录使用 Eclipse 的 P2 发布器生成 dist 下的 ZIP，不启动图形工作台，不向现有应用安装插件。
