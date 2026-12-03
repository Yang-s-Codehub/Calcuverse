# BaseConverter

Convert numbers between arbitrary bases (2–36), including fractional values.

- Pure Kotlin, no dependencies.
- File: [`BaseConverter.kt`](BaseConverter.kt) · Tests: [
  `BaseConverterTest.kt`](BaseConverterTest.kt)

## API

| Function                                                                   | Description                                                                               |
|----------------------------------------------------------------------------|-------------------------------------------------------------------------------------------|
| `convertToDecimal(input, fromBase): Double`                                | Parse a number in `fromBase` to decimal. Throws `NumberFormatException` on invalid input. |
| `convertFromDecimal(decimal, toBase, precision = 6): String`               | Format a decimal into `toBase`. `precision` is capped at 16 fractional digits.            |
| `convert(input, fromBase, toBase, precision = 6): String`                  | Convert directly between two bases.                                                       |
| `convertToAllBases(input, fromBase, precision = 16): BaseConversionResult` | Convert to binary / octal / decimal / hexadecimal at once.                                |
| `isValidInput(input, base): Boolean`                                       | Validate a string against a base (supports `-` sign and one `.`).                         |

## Example

```kotlin
BaseConverter.convert("1010", fromBase = 2, toBase = 16)         // "A"
BaseConverter.convertToDecimal("0.1", 2)                         // 0.5
BaseConverter.convertFromDecimal(255.0, 16)                      // "FF"
BaseConverter.convertToAllBases("FF", 16).binary                 // "11111111"
BaseConverter.isValidInput("102", 2)                             // false
```
