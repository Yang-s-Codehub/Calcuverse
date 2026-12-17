# Formatter

Locale-aware formatting for numbers and expressions.

- Pure Kotlin, no dependencies.
- File: [`Formatter.kt`](Formatter.kt) · Tests: [`FormatterTest.kt`](FormatterTest.kt)

## Format types

| `FormatType`          | Example       |
|-----------------------|---------------|
| `COMMA_PERIOD`        | `1,000,000.0` |
| `INDIAN_COMMA_PERIOD` | `10,00,000.0` |
| `NO_SEPARATOR_PERIOD` | `1000000.0`   |
| `DOT_COMMA`           | `1.000.000,0` |
| `NO_SEPARATOR_COMMA`  | `1000000,0`   |

## API

| Function                                                                               | Description                                                                                      |
|----------------------------------------------------------------------------------------|--------------------------------------------------------------------------------------------------|
| `formatNumber(number, decimalLength = -1, removeTrailingZero = false): String`         | Format a numeric string. `decimalLength < 0` keeps all decimals; rounding is half-up with carry. |
| `formatExpression(expression, decimalLength = -1, removeTrailingZero = false): String` | Format every number inside an expression.                                                        |

## Example

```kotlin
Formatter(FormatType.COMMA_PERIOD).formatNumber("1000000.5")          // "1,000,000.5"
Formatter(FormatType.INDIAN_COMMA_PERIOD).formatNumber("10000000")     // "1,00,00,000"
Formatter(FormatType.COMMA_PERIOD).formatNumber("123456.789", 2, true) // "123,456.79"
Formatter(FormatType.COMMA_PERIOD).formatExpression("1000+2000")       // "1,000+2,000"
```

