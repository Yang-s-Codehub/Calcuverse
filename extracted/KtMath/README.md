# KtMath

A dependency-free, pure-Kotlin expression compiler extracted from the Calcuverse calculator app.

- Pure Kotlin, no dependencies.
- File: [`KtMath.kt`](KtMath.kt) · Tests: [`KtMathTest.kt`](KtMathTest.kt)

An expression is compiled once into an `ExpressionFunction` (a small syntax tree), then evaluated
repeatedly with different `x` values. This avoids thousands of JS-engine boundary crossings when
sampling points for a function graph. Functions and constants match the main calculator's keypad,
and both normalized and raw spellings are accepted (`ln`/`log`, `arcsin`/`asin`, `π`/`pi`, `ℯ`/`e`).
Complex numbers and unit suffixes are not supported; `compile` returns `null` for those.

## Syntax

- Operators: `+ - * / % ^ !`, unary `+`/`-`, parentheses.
- Keyboard aliases: `× ÷ • · −`, superscripts (`²`, `³`, …).
- Implicit multiplication: `2𝑥`, `𝑥(𝑥+1)`, `(𝑥+1)(𝑥-1)`.
- The variable is the mathematical italic `𝑥` (not ASCII `x`), so it never clashes with
  function names such as `exp` or `max`.
- Functions: `sin cos tan asin/arcsin acos/arccos atan/arctan √/sqrt abs exp ln/log log10
  floor ceil round sign pow max min mod`. Calls require parentheses, e.g. `√(9)`.
- Constants: `pi/PI/π`, `e/E/ℯ`.

## API

```kotlin
ExpressionFunction.compile(expression: String): ExpressionFunction?
operator fun ExpressionFunction.invoke(x: Double): Double
ExpressionFunction.getResult(expression: String, decimals: Int, halfUp: Boolean = true): String
```

- `compile` returns `null` if any token or grammar rule is invalid.
- `invoke` evaluates the compiled tree at `x`; invalid math (e.g. `√(-1)`) yields `NaN`.
- `getResult` evaluates at `x = 0` and formats to fixed decimals (no scientific notation);
  `halfUp = false` truncates toward zero. Parse or calculation failures return `""`.

## Example

```kotlin
val f = ExpressionFunction.compile("2𝑥+1")!!
f(3.0)                                  // 7.0

ExpressionFunction.getResult("2+3*4", 6)         // "14"
ExpressionFunction.getResult("1/3", 4)          // "0.3333"
ExpressionFunction.getResult("1.9", 0, false)   // "1"
ExpressionFunction.getResult("1/0", 2)          // ""
```
