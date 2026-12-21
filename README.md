# Mist · 晴空

DBeaver Community 的 macOS 界面插件。一次安装即可获得 **Mist Light 晴空亮色**、**Mist Dark 石墨** 和可选的 **晴空网格**。只想换肤的话，继续用原生网格即可。

**适用范围**　macOS · DBeaver Community 26.3.x · [v1.0.1 预发布版](https://github.com/zuozh11/dbeaver-mist/releases/tag/v1.0.1)

## 在线安装

复制下面一整行到 DBeaver 的 **Work with** 输入框，末尾的斜杠保留。

```text
https://zuozh11.github.io/dbeaver-mist/
```

1. 打开 **帮助 → 安装新软件**（Help → Install New Software），粘贴上面的地址，按回车。也可以点 **添加…**，名称填 `Mist`，位置填上面的地址，保存为更新站点。
2. 展开 **Mist · DBeaver 晴空**，勾选 **Mist for DBeaver · 晴空双主题**，点 **下一步**。如果其他更新站点响应很慢，可取消勾选 **Contact all update sites during install to find required software**。
3. 核对安装列表和许可。当前插件没有代码签名，如果出现信任提示，请先确认来源与插件名称，仅信任本次核对过的条目。
4. 点 **完成**。先保存脚本、处理未提交的事务，再按提示重启 DBeaver。

## 切换外观

从 macOS 菜单栏打开 **DBeaver → 设置（或偏好设置）→ 用户界面 → 外观**，在应用主题下拉框选择下表中的主题，然后点击 **应用并关闭**。如果开启了跟随系统外观，先关闭自动切换。部分系统控件可能需要重启才会更新。

| 选择 | 导航区 | 数据区 | SQL 高亮 |
| --- | --- | --- | --- |
| Mist Light · 晴空亮色 | 雾蓝 | 白底、浅蓝选区 | 蓝色关键字、紫色函数、青绿表名 |
| Mist Dark · 石墨 | 石墨灰 | 近黑底、灰紫选区 | 淡紫关键字、暖橙字符串、浅灰表名 |

两套主题沿用系统窗口、DBeaver 工具栏和连接标签。手动指定的字体、配色、连接类型颜色和 macOS 系统控件会影响最终显示。插件不修改数据库连接、事务设置或 SQL 脚本。

### 使用底部行详情

打开表的 **数据** 页或执行已有查询。在结果区左侧的 **网格 / 文本** 切换栏里选 **晴空网格**。

- 选中单元格，底部 **行详情** 随当前行更新。长值会省略，完整内容请在原网格或数值查看器查看。
- 点 **字段** 查看列类型，用 **‹ / ›** 翻列，点击底栏字段定位到对应列。
- 需要更多纵向空间时，切回普通 **网格**。记录模式下需先切回表格模式才能查看行详情。

## 更新与卸载

**从 1.0.0 升级**　打开「帮助 → 检查更新」，只勾选 Mist 1.0.1。重启后原来的深色主题会沿用同一主题 ID，名称变为 Mist Dark · 石墨。若旧颜色仍在，切到内置主题应用一次，再切回石墨并重启。亮色主题保持不变。

**更新**　保留上面的更新站点，以后用 **帮助 → 检查更新**。也可以重新打开安装向导，使用同一个地址查看新版本。无需先卸载。

**只恢复外观**　切回普通网格，回到「用户界面 → 外观」选回原来的应用主题。

**卸载插件**　先恢复原来的主题及网格。打开 **帮助 → 安装新软件**，点右下方的 **already installed**，在 **Installed Software** 选中 **Mist for DBeaver**，点 **Uninstall…**，核对列表、完成并重启。移除更新站点只会停止检查该来源的更新。

## 连接不上或列表为空

- **站点打不开**　可在 Work with 使用同一份更新文件的[备用地址](https://raw.githubusercontent.com/zuozh11/dbeaver-mist/main/docs/)，复制链接地址即可。仓库主页与 Release 页面用于查看说明，不能填进 Work with。
- **已加载但找不到插件**　清空筛选框，取消勾选 **Group items by category** 和 **Hide items that are already installed**，再确认版本与平台。
- **出现依赖错误**　当前版本限定 macOS 和 DBeaver Community 26.3.x。其他平台或版本请勿强制安装。
- **界面颜色异常**　先切回内置主题并重启。提交 [Issue](https://github.com/zuozh11/dbeaver-mist/issues) 时请写明 DBeaver 和 macOS 版本，截图请遮挡连接地址、库表名和业务数据。

### 离线安装

从 [GitHub Release 下载 ZIP](https://github.com/zuozh11/dbeaver-mist/releases/download/v1.0.1/Mist-DBeaver-1.0.1.zip)，无需解压。打开 **帮助 → 安装新软件 → 添加… → 归档…（Archive…）**，选择 ZIP，从在线安装的第 2 步继续。

可在下载目录运行 `shasum -a 256 Mist-DBeaver-1.0.1.zip`，核对 v1.0.1 文件摘要。

```text
5881ccad7392ec695df5e347ab99de7430950af4917513be62b6c39c01d4d5eb
```

## 验证范围与构建

在 macOS 的 DBeaver Community 26.3.1 副本中通过 P2 安装和卸载，确认 Eclipse 主题引擎识别并切换两个主题，DBeaver 结果视图注册表能实例化晴空网格。未连接真实数据库验证底部详情，尚未完成实际工作台外观、数据编辑和滚动的验收。

构建需要 macOS、JDK 25 和 DBeaver Community 26.3.x。将 `JAVA_HOME` 指向 JDK 25，在项目根目录运行 `./build.sh`。默认从 `/Applications/DBeaver.app/Contents/Eclipse` 读取依赖，也可指定 `DBEAVER_ECLIPSE`。脚本在临时目录调用 Eclipse P2 发布工具，生成 `dist/` 下的 ZIP，不启动图形工作台或向现有应用安装插件。

更新站点由 GitHub Pages 从 `main` 分支的 `docs/` 发布。发布新版时同步更新功能、插件、分类和构建版本，重新构建后将 ZIP 内容解压到 `docs/`，保留 `p2.index`、`.nojekyll` 和站点说明页。
