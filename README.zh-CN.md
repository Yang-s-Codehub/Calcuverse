# Calcuverse · 数界

**万物皆可算 —— 科学计算、实用工具与端侧 AI，一手掌握**

[![Platform](https://img.shields.io/badge/platform-Android%20%7C%20iOS%20%7C%20Desktop-brightgreen)](#)
[![Kotlin](https://img.shields.io/badge/Kotlin-Multiplatform-blue)](#)
[![Compose](https://img.shields.io/badge/Compose-Multiplatform-4285F4)](#)
[![License](https://img.shields.io/badge/app-Proprietary-lightgrey)](#)

Calcuverse（数界）是一款覆盖 Android、iOS 与桌面的全能计算工具。科学计算器、自然语言 AI 助手、44 款实用工具、悬浮计算器与桌面小组件，让每一次计算都更快、更清楚、更顺手。

---

## ✨ 核心功能

- **🧮 科学计算器**
  支持三角函数、对数、开方、阶乘、百分比等运算，实时显示结果并自动保存历史。除法结果可同时显示小数与精确分数。

- **💬 像说话一样计算**
  「240 的 15% 再加上 9 的平方」「200 公里等于多少英里」「化简 2x + 3x」「求 x³ 的导数」——一句话即可得到答案、分步过程或概念解释，并支持上下文连续对话。由端侧 AI 驱动（Android：Gemini Nano；iOS：Apple Foundation Models）。
  可用条件：Android 需支持 AICore 并已下载本地模型；iOS 需使用支持 Apple Intelligence 的系统版本并开启 Apple 智能。设备不支持时入口自动隐藏。

- **🧰 44 款工具，7 大分类**
  代数、几何、单位换算、财务、健康、日期时间和生活小工具一站集成，具体可用项因平台硬件能力略有差异。方程工具提供可交互坐标系，支持拖动、缩放与清晰的函数曲线；指南针内置水平仪，结合运动传感器与水波动画，测量状态一目了然。

- **🪟 悬浮计算器**
  可拖动、可调整大小与透明度的悬浮窗口，悬浮于任意应用之上，无需切换应用即可随时计算。Android 需授予悬浮窗权限；桌面端为可置顶独立窗口。（Android / 桌面）

- **🧩 桌面小组件**
  无需打开应用，在桌面直接完成快速计算，支持深浅色与透明度设置。（Android）

- **💱 离线汇率换算**
  支持 166 种币种，采用每日更新的参考汇率；联网时自动刷新，断网后使用缓存继续查看。

- **🎨 自适应与个性化**
  基于 M3E 的现代界面，支持浅色、深色与 AMOLED 纯黑主题，内置 11 套配色并支持系统动态取色。统一的数学字体排版、带滚动条的历史记录，搭配毛玻璃搜索栏与顶栏、淡入淡出转场和触感反馈，操作更自然；支持多语言界面。

---

## 📦 包含的工具（共 44 款）

| 分类           | 工具                                                                                                     |
|----------------|----------------------------------------------------------------------------------------------------------|
| **代数**       | 百分比、平均值、比例、方程求解、分数、最大公约数/最小公倍数、排列组合、因数分解、随机数生成              |
| **几何**       | 平面图形、立体图形                                                                                       |
| **单位换算**   | 角度、长度、面积、体积、时间、质量、温度、能量、力、功率、压强、速度、加速度、存储、力矩、油耗、进制转换 |
| **财务**       | 汇率换算、单价、税费、利息、贷款、小费                                                                   |
| **健康**       | BMI、卡路里消耗、心率                                                                                    |
| **日期与时间** | 年龄、日期计算、时区                                                                                     |
| **其他**       | 罗马数字、中文数字、尺子、指南针                                                                         |

---

## 📸 截图

<p align="center">
<img src="/screenshots/01_calculator.zh-CN.png" alt="计算器" width="200">
<img src="/screenshots/02_calculator_style.zh-CN.png" alt="计算器样式" width="200">
<img src="/screenshots/03_toolbox.zh-CN.png" alt="工具箱" width="200">
<img src="/screenshots/04_geometry.zh-CN.png" alt="几何" width="200">
<img src="/screenshots/05_currency.zh-CN.png" alt="汇率" width="200">
<img src="/screenshots/06_command.zh-CN.png" alt="自然语言计算" width="200">
<img src="/screenshots/07_widget.zh-CN.png" alt="小组件" width="200">
<img src="/screenshots/08_settings.zh-CN.png" alt="设置" width="200">
</p>

---

## 📥 下载

| 平台              | 获取方式                                                                         |
|-------------------|----------------------------------------------------------------------------------|
| **Android**       | [Google Play](https://play.google.com/store/apps/details?id=com.yangdai.calcpro) |
| **iOS**           | App Store                                                                        |
| **Windows**       | [微软商店](https://apps.microsoft.com/detail/9pn9dgk11fd7)                       |
| **macOS / Linux** | [GitHub Releases](https://github.com/Yang-s-Codehub/Calcuverse/releases)         |

---

## 🛠️ 关于本项目与开源说明

本仓库为 **数界（Calcuverse）** 应用的官方项目主页与问题追踪仓库。

- 应用**整体并非开源项目**，其完整源代码为开发者保留所有权利（Proprietary）。
- 开发者会**单独开源部分 UI 组件**，托管在独立的开源仓库中，并以 **Apache-2.0** 许可证发布。该开源仓库仅包含可复用的 UI 组件，不包含应用的核心业务代码。

如你希望复用部分 UI 组件，请前往相应的开源组件仓库查看许可证与使用说明。

---

## 📄 隐私权政策与使用条款

- [隐私权政策 (Privacy Policy)](./legal/privacy-policy.zh-CN.md) · [English](./PRIVACY_POLICY.md)
- [服务条款 (Terms of Service)](./legal/terms-of-service.zh-CN.md) · [English](./TERMS_OF_SERVICE.md)

---

## 🧩 技术栈

- **Kotlin Multiplatform** —— 一套逻辑，多端复用
- **Compose Multiplatform** —— 统一声明式 UI
- **Room** —— 本地计算历史存储
- **DataStore** —— 偏好设置持久化
- **Koin** —— 依赖注入
- **Ktor** —— 汇率数据获取
- **Firebase** —— 崩溃报告、性能监控与分析（Android）

---

## 🐞 反馈与支持

- 发现 Bug 或有功能建议？请提交 [Issue](../../issues)。
- 反馈时请附上**应用版本、设备型号、系统版本**及复现步骤，便于快速定位。

---

## 📄 许可

本应用为专有软件，版权所有 © 2026 Yang's Codehub，保留所有权利。
独立的 UI 组件开源仓库遵循 **Apache-2.0** 许可证。
