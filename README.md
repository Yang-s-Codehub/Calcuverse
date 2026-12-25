# Calcuverse · 数界

**Every calculation, one place — science, utilities and on-device AI.**

[![Platform](https://img.shields.io/badge/platform-Android%20%7C%20iOS%20%7C%20Desktop-brightgreen)](#)
[![Kotlin](https://img.shields.io/badge/Kotlin-Multiplatform-blue)](#)
[![Compose](https://img.shields.io/badge/Compose-Multiplatform-4285F4)](#)
[![License](https://img.shields.io/badge/app-Proprietary-lightgrey)](#)

Calcuverse is an all-in-one calculation toolkit for Android, iOS and Desktop. A scientific calculator, a natural-language AI assistant, 44 practical tools, a floating overlay and a home-screen widget make every calculation faster, clearer and easier.

---

## ✨ Key features

- **🧮 Full scientific calculator**
  Trig functions, logarithms, roots, factorials, percentages and more — with live results and automatically saved history. Division results can be shown as both decimals and exact fractions.

- **💬 Type it like you say it**
  "15% of 240 plus 9 squared", "200 km in miles", "simplify 2x + 3x", "find the derivative of x³" — get an answer, step-by-step working or a concept explanation, with context carried across the conversation. Powered by on-device AI (Gemini Nano on Android, Apple Foundation Models on iOS).
  Availability: Android requires an AICore-capable device with the local model downloaded; iOS requires a system version that supports Apple Intelligence with it enabled. The option is hidden on unsupported devices.

- **🧰 44 tools across 7 categories**
  Algebra, geometry, unit conversion, finance, health, date & time and everyday utilities in a single app. Availability varies slightly by platform hardware. The equation tool includes an interactive coordinate system with pan, zoom and clear function curves; the compass includes a level with motion-sensor input and animated water motion for reading tilt at a glance.

- **🪟 Floating calculator**
  A draggable, resizable, translucent overlay that floats above any app. Android requires overlay permission; on desktop it is a resizable, always-on-top window. (Android / Desktop)

- **🧩 Home-screen widget**
  Run quick calculations right from your home screen, with light, dark and transparency options. (Android)

- **💱 Offline currency conversion**
  166 currencies with daily reference rates. Rates refresh automatically when online and cached rates remain available offline.

- **🎨 Adaptive and personal**
  A modern M3E interface with light, dark and AMOLED black themes, 11 color palettes and system dynamic color. Unified math typography, a history list with a scrollbar, frosted-glass search and top bars, crossfade transitions and haptic feedback make navigation feel natural. Multiple languages are supported.

---

## 📦 What's inside (44 tools)

| Category           | Tools                                                                                                                                                 |
|--------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------|
| **Algebra**        | Percentage, Average, Proportion, Equation solver, Fractions, GCD / LCM, Combinations & Permutations, Factorization, Random number generator           |
| **Geometry**       | 2D shapes, 3D solids                                                                                                                                  |
| **Unit Converter** | Angle, Length, Area, Volume, Time, Mass, Temperature, Energy, Force, Power, Pressure, Speed, Acceleration, Storage, Torque, Fuel economy, Number base |
| **Finance**        | Currency exchange, Unit price, Tax, Interest, Loan, Tip                                                                                               |
| **Health**         | BMI, Calorie expenditure, Heart rate                                                                                                                  |
| **Date & Time**    | Age, Date calculator, Time zone                                                                                                                       |
| **Other**          | Roman numerals, Chinese numerals, Ruler, Compass                                                                                                      |

---

## 📸 Screenshots

<p align="center">
<img src="/screenshots/01_calculator.en.png" alt="calculator" width="200">
<img src="/screenshots/02_calculator_style.en.png" alt="calculator styles" width="200">
<img src="/screenshots/03_toolbox.en.png" alt="toolbox" width="200">
<img src="/screenshots/04_geometry.en.png" alt="geometry" width="200">
<img src="/screenshots/05_currency.en.png" alt="currency" width="200">
<img src="/screenshots/06_command.en.png" alt="natural-language commands" width="200">
<img src="/screenshots/07_widget.en.png" alt="widget" width="200">
<img src="/screenshots/08_settings.en.png" alt="settings" width="200">
</p>

---

## 📥 Download

| Platform          | Get it from                                                                      |
|-------------------|----------------------------------------------------------------------------------|
| **Android**       | [Google Play](https://play.google.com/store/apps/details?id=com.yangdai.calcpro) |
| **iOS**           | App Store                                                                        |
| **Windows**       | [Microsoft Store](https://apps.microsoft.com/detail/9pn9dgk11fd7)                |
| **macOS / Linux** | [GitHub Releases](https://github.com/Yang-s-Codehub/Calcuverse/releases)         |

---

## 🛠️ About this project & open source

This repository is the official home and issue tracker for the **Calcuverse** app.

- The app **as a whole is not open source**. Its complete source code is proprietary and all rights are reserved by the developer.
- The developer **open-sources a selection of UI components** in a **separate** repository under the **Apache-2.0** license. That repository contains reusable UI components only — not the app's core business code.

If you'd like to reuse some of the UI components, please check the license and usage notes in the corresponding components repository.

---

## 📄 Privacy Policy & Terms of Service

- [Privacy Policy](./PRIVACY_POLICY.md) · [中文](./legal/privacy-policy.zh-CN.md)
- [Terms of Service](./TERMS_OF_SERVICE.md) · [中文](./legal/terms-of-service.zh-CN.md)

---

## 🧩 Tech stack

- **Kotlin Multiplatform** — one codebase, every platform
- **Compose Multiplatform** — shared declarative UI
- **Room** — local calculation history
- **DataStore** — preference persistence
- **Koin** — dependency injection
- **Ktor** — exchange-rate fetching
- **Firebase** — crash reporting, performance monitoring & analytics (Android)

---

## 🐞 Feedback & support

- Found a bug or have a feature request? Open an [issue](../../issues).
- Please include the **app version, device model, OS version**, and steps to reproduce.

---

## 📄 License

This application is proprietary. Copyright © 2026 Yang's Codehub. All rights reserved.
The separate open-source UI components repository is licensed under **Apache-2.0**.
