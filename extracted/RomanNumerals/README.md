# RomanNumerals

Convert integers in the range 1–3999 to Roman numerals.

- Pure Kotlin, no dependencies.
- File: [`RomanNumerals.kt`](RomanNumerals.kt) · Tests: [
  `RomanNumeralsTest.kt`](RomanNumeralsTest.kt)

## API

```kotlin
fun Int.toRomanNumeral(): String
```

Throws `IllegalArgumentException` if the value is outside `1..3999`.

## Example

```kotlin
1.toRomanNumeral()      // "I"
1990.toRomanNumeral()   // "MCMXC"
3999.toRomanNumeral()   // "MMMCMXCIX"
```

