# ExpressionParser

A tiny recursive-descent arithmetic expression evaluator.

- Pure Kotlin, no dependencies.
- File: [`ExpressionParser.kt`](ExpressionParser.kt) · Tests: [
  `ExpressionParserTest.kt`](ExpressionParserTest.kt)

## Grammar

```
expression := term (('+' | '-') term)*
term       := factor (('*' | '/') factor)*
factor     := ('+' | '-')? (number | '(' expression ')') '%'?
```

Supports `+ - * / %`, parentheses, unary signs and a postfix percent operator (`x%` → `x/100`).
Results never use scientific notation.

## API

```kotlin
ExpressionParser(input).getResult(decimals: Int, halfUp: Boolean = true): String
```

- `decimals` — number of decimal places to keep.
- `halfUp` — `true` (default) rounds half away from zero; `false` truncates toward zero.
- Returns `"Error"` if the expression cannot be evaluated (e.g. `"1/0"`).

## Example

```kotlin
ExpressionParser("2 + 3 * 4").getResult(6)      // "14"
ExpressionParser("(2+3)*4").getResult(6)         // "20"
ExpressionParser("50%").getResult(6)             // "0.5"
ExpressionParser("1.415").getResult(2)           // "1.42"
ExpressionParser("1/0").getResult(2)             // "Error"
```
