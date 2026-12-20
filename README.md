<div align="center">

<img src="https://raw.githubusercontent.com/open-ani/animeko/refs/heads/main/.github/assets/logo.png" width="96" alt="Animeko"/>

# Animeko COUI

**给 [Animeko](https://github.com/open-ani/animeko) 换上 ColorOS 风格界面的非官方分支**

</div>

> [!NOTE]
> 这是个人维护的 fork，不是 Animeko 官方版本。主要改界面，另外去掉了广告；其余功能和数据都跟上游一致。
> 想要稳定、完整的体验，请用 [官方版本](https://animeko.org/downloads/)。

## 这是什么

Animeko 是一个集找番、追番、看番于一体的弹幕追番应用，支持 Bangumi 云同步、多数据源、离线缓存和弹幕。

这个分支把它的 Android 界面换成 [COUI](https://github.com/suqi8/coui)（ColorOS 17 风格的 Compose 组件库），让它用起来像系统自带的应用：

- 设置页对齐 ColorOS 17 系统设置
- 底部导航、列表、对话框换成 COUI 组件
- 动画和返回手势用 COUI 自带的实现
- 跟随系统深浅色

## 改了什么、没改什么

| 改 | 不改 |
|---|---|
| Android 端的界面和动画 | 播放、缓存、弹幕、同步等功能逻辑 |
| 主题、导航、设置页等页面外观 | 数据源和资源列表（不增不减） |
| 默认对所有在线源过滤插播广告 | 桌面、iOS、TV 版（不做适配，也不测试） |
| 去除服务端下发的推荐广告 | |

## 进度

- [x] 从上游 fork
- [x] 第 1 轮：主题、底部导航、设置页
- [ ] 第 2 轮：探索、搜索、追番
- [ ] 第 3 轮：番剧详情、缓存、选源
- [ ] 第 4 轮：播放页浮层、登录、通知

开发在 `muse/coui-round*` 分支进行，`main` 跟随上游。

## 安装

预览版包名带 `.coui` 后缀，可以和官方 Animeko 同时安装，互不影响。安装包会发在 [Releases](../../releases)。

## 致谢

- [open-ani/animeko](https://github.com/open-ani/animeko)：原项目，功能全部来自上游
- [suqi8/coui](https://github.com/suqi8/coui)：COUI 组件库

资源来源、弹幕来源等常见问题请看 [上游 README](https://github.com/open-ani/animeko#faq)。

## 许可

沿用上游的 [AGPL-3.0](LICENSE.txt)。本分支的全部修改同样以 AGPL-3.0 开源。
