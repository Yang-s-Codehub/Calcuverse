/*
 * Copyright (C) 2026 Yang's Codehub
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.floor
import kotlin.math.round

/**
 * A tiny recursive-descent arithmetic expression evaluator.
 *
 * Grammar (precedence low -> high):
 * ```
 * expression := term (('+' | '-') term)*
 * term       := factor (('*' | '/') factor)*
 * factor     := ('+' | '-')? (number | '(' expression ')') '%'?
 * ```
 * Supports `+ - * / %`, parentheses and unary signs. Results are formatted with a
 * fixed number of decimals and never use scientific notation.
 *
 * Pure Kotlin, no Android or Compose dependencies.
 */
class ExpressionParser(private val input: String) {
    private var pos = -1
    private var ch = 0

    private fun nextChar() {
        ch = if (++pos < input.length) input[pos].code else -1
    }

    private fun eat(charToEat: Int): Boolean {
        while (ch == ' '.code) nextChar()
        if (ch == charToEat) {
            nextChar()
            return true
        }
        return false
    }

    /**
     * Evaluates the input.
     *
     * @param decimals number of decimal places to keep.
     * @param halfUp one of round-half-up (default) or truncate-toward-zero.
     * @return the formatted result, or `"Error"` if the input cannot be evaluated.
     */
    fun getResult(decimals: Int, halfUp: Boolean = true): String {
        return try {
            nextChar()
            val result = parseExpression()
            if (pos < input.length) throw RuntimeException("Unexpected character: ${ch.toChar()}")
            formatResult(result, decimals, halfUp)
        } catch (_: Exception) {
            "Error"
        }
    }

    private fun parseExpression(): Double {
        var x = parseTerm()
        while (true) {
            when {
                eat('+'.code) -> x += parseTerm()
                eat('-'.code) -> x -= parseTerm()
                else -> return x
            }
        }
    }

    private fun parseTerm(): Double {
        var x = parseFactor()
        while (true) {
            when {
                eat('*'.code) -> x *= parseFactor()
                eat('/'.code) -> {
                    val divisor = parseFactor()
                    if (divisor == 0.0) throw ArithmeticException("Division by zero")
                    x /= divisor
                }

                else -> return x
            }
        }
    }

    private fun parseFactor(): Double {
        if (eat('+'.code)) return parseFactor()
        if (eat('-'.code)) return -parseFactor()

        var x: Double
        val startPos = this.pos

        if (eat('('.code)) {
            x = parseExpression()
            eat(')'.code)
        } else if ((ch >= '0'.code && ch <= '9'.code) || ch == '.'.code) {
            while ((ch >= '0'.code && ch <= '9'.code) || ch == '.'.code) nextChar()
            x = input.substring(startPos, this.pos).toDouble()
        } else {
            throw RuntimeException("Parse error: ${ch.toChar()}")
        }

        // percent: x / 100
        if (eat('%'.code)) x /= 100.0
        return x
    }

    /**
     * Rounds [value] to [decimals] places, strips trailing zeros and avoids
     * scientific notation by performing scaled fixed-point arithmetic.
     */
    private fun formatResult(value: Double, decimals: Int, halfUp: Boolean): String {
        if (value.isNaN() || value.isInfinite()) return "Error"

        val factor = pow10(decimals)
        val scaled = if (halfUp) {
            round(value * factor)
        } else {
            if (value >= 0) floor(value * factor) else ceil(value * factor)
        }

        val integerPart = (scaled / factor).toLong()
        val fractional = abs(scaled % factor).toLong()

        val fracStrBuilder = StringBuilder()
        var temp = fractional
        repeat(decimals) {
            fracStrBuilder.insert(0, (temp % 10).toInt())
            temp /= 10
        }
        val fracStr = fracStrBuilder.toString().trimEnd('0')

        return if (fracStr.isEmpty()) {
            integerPart.toString()
        } else {
            "$integerPart.$fracStr"
        }
    }

    private fun pow10(n: Int): Double {
        var result = 1.0
        repeat(n) { result *= 10.0 }
        return result
    }
}
