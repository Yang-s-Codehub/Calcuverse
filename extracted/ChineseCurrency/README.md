# ChineseCurrency

Convert Arabic numerals to uppercase Chinese financial amounts (人民币大写).

- Pure Kotlin, no dependencies.
- File: [`ChineseCurrency.kt`](ChineseCurrency.kt) · Tests: [
  `ChineseCurrencyTest.kt`](ChineseCurrencyTest.kt)

## API

```kotlin
ChineseCurrency.convert(
    input: String,
    numbers: List< String > = UPPER_NUMBERS,   // 零 壹 贰 …
units: List<String> = UPPER_UNITS,        // 个 拾 佰 仟
bigUnits: List<String> = BIG_UNITS,       // 万 亿 兆
fracUnits: List<String> = FRAC_UNITS,     // 角 分
monetaryUnit: String = "元",
fullWord: String = "整",
negativeWord: String = "负"
): String
```

The character tables are parameters, so you can produce Simplified or Traditional output (or reuse
the algorithm for other financial numeral systems) without touching the logic.
The fractional part is truncated to two digits (角 / 分).

## Example

```kotlin
ChineseCurrency.convert("1234.56")   // "壹仟贰佰叁拾肆元伍角陆分"
ChineseCurrency.convert("10001")     // "壹万零壹元整"
ChineseCurrency.convert("-1.1")      // "负壹元壹角"
ChineseCurrency.convert("0")         // "零元整"

// Traditional-Chinese tables:
val trad = listOf("零", "壹", "貳", "參", "肆", "伍", "陸", "柒", "捌", "玖")
ChineseCurrency.convert("2000", numbers = trad)   // "貳仟元整"
```

