# CalcPro Open-Source Components

A small collection of **dependency-free, pure-Kotlin** utilities extracted from the CalcPro
calculator app. Every component here has zero Android / Compose coupling, so you can copy a
single `.kt` file straight into any Kotlin project (JVM, Android, or Kotlin Multiplatform).

Each folder is self-contained and contains:

- the implementation file (s),
- a ready-to-run unit test file,
- its own `README.md`.

## Components

| Component            | Folder                                   | What it does                                                                           |
|----------------------|------------------------------------------|----------------------------------------------------------------------------------------|
| **BaseConverter**    | [`BaseConverter/`](BaseConverter/)       | Convert numbers between bases 2–36, including fractional values.                       |
| **ExpressionParser** | [`ExpressionParser/`](ExpressionParser/) | Tiny recursive-descent arithmetic evaluator (`+ - * / %`, parentheses, unary signs).   |
| **Formatter**        | [`Formatter/`](Formatter/)               | Locale-aware number/expression formatting (US, German, Indian, no-separator variants). |
| **ChineseCurrency**  | [`ChineseCurrency/`](ChineseCurrency/)   | Arabic numerals → uppercase Chinese financial amount (壹佰贰拾叁元伍角).               |
| **RomanNumerals**    | [`RomanNumerals/`](RomanNumerals/)       | `Int` (1–3999) → Roman numeral string.                                                 |

## Usage

There is no Gradle module to depend on — just copy the file (s) you need into your source set.
Tests only require `kotlin.test`.

```kotlin
// BaseConverter
BaseConverter.convert("1010", fromBase = 2, toBase = 16)      // "A"
BaseConverter.convertToDecimal("FF", 16)                       // 255.0

// ExpressionParser
ExpressionParser("(2+3)*4").getResult(decimals = 2)           // "20"

// Formatter
Formatter(FormatType.COMMA_PERIOD).formatNumber("1000000.5")  // "1,000,000.5"

// ChineseCurrency
ChineseCurrency.convert("1234.56")                            // "壹仟贰佰叁拾肆元伍角陆分"

// RomanNumerals
1990.toRomanNumeral()                                          // "MCMXC"
```
