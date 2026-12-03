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

/**
 * Converts an Arabic numeral string into its Chinese uppercase (financial) form,
 * e.g. `"1234.56"` -> `"壹仟贰佰叁拾肆元伍角陆分"`.
 *
 * The character tables are supplied as parameters so callers can localise the
 * output (Simplified / Traditional) or reuse the same algorithm for other
 * financial numeral systems.
 *
 * Pure Kotlin, no Android or Compose dependencies.
 */
object ChineseCurrency {

    /** Default Simplified-Chinese digit table, index 0..9. */
    val UPPER_NUMBERS = listOf("零", "壹", "贰", "叁", "肆", "伍", "陆", "柒", "捌", "玖")

    /** Units for the lowest four digits: 个, 拾, 佰, 仟. */
    val UPPER_UNITS = listOf("", "拾", "佰", "仟")

    /** Large group units: 万, 亿, 兆. */
    val BIG_UNITS = listOf("", "万", "亿", "兆")

    /** Fractional (jiao / fen) units. */
    val FRAC_UNITS = listOf("角", "分")

    const val MONETARY_UNIT = "元"
    const val FULL_WORD = "整"
    const val NEGATIVE_WORD = "负"
    const val ZERO_INITIAL = "零元整"

    /**
     * Converts a numeric [input] string to uppercase Chinese currency text.
     * Negative numbers are prefixed with [NEGATIVE_WORD]; the fractional part is
     * truncated to two digits (jiao/fen).
     */
    fun convert(
        input: String,
        numbers: List<String> = UPPER_NUMBERS,
        units: List<String> = UPPER_UNITS,
        bigUnits: List<String> = BIG_UNITS,
        fracUnits: List<String> = FRAC_UNITS,
        monetaryUnit: String = MONETARY_UNIT,
        fullWord: String = FULL_WORD,
        negativeWord: String = NEGATIVE_WORD
    ): String {
        if (input.isEmpty()) return ""
        if (input == "0" || input == "0.0" || input == "0.00") return ZERO_INITIAL

        val isNegative = input.startsWith("-")
        val numStr = if (isNegative) input.substring(1) else input

        val parts = numStr.split(".")
        val integerPart = parts[0].trimStart('0')
        val decimalPart = (if (parts.size > 1) parts[1].take(2) else "")
            .let { if (it.length < 2) it + "0".repeat(2 - it.length) else it }

        if (integerPart.isEmpty() && decimalPart.isEmpty()) return ""
        val hasIntegerPart = integerPart.isNotEmpty() && !integerPart.all { it == '0' }
        val hasDecimalPart = decimalPart.isNotEmpty() && !decimalPart.all { it == '0' }

        val result = StringBuilder(if (isNegative) negativeWord else "")

        if (!hasIntegerPart) {
            result.append(numbers[0]).append(monetaryUnit)
        } else {
            result.append(convertIntegerPart(integerPart, numbers, units, bigUnits))
                .append(monetaryUnit)
        }

        if (hasDecimalPart) {
            result.append(convertDecimalPart(hasIntegerPart, decimalPart, numbers, fracUnits))
        } else if (hasIntegerPart) {
            result.append(fullWord)
        }

        return result.toString()
    }

    private fun convertIntegerPart(
        integerPart: String,
        numbers: List<String>,
        units: List<String>,
        bigUnits: List<String>
    ): String {
        val result = StringBuilder()
        var zeroCount = 0
        val integerLength = integerPart.length
        for (i in 0 until integerLength) {
            val digit = integerPart[i].digitToIntOrNull() ?: 0
            val p = integerLength - i - 1   // position from the right (0-based)
            val q = p / 4                    // group index (万 / 亿 / 兆)
            val r = p % 4                    // 个 / 拾 / 佰 / 仟

            if (digit == 0) {
                zeroCount++
            } else {
                if (zeroCount > 0) result.append(numbers[0])
                zeroCount = 0
                result.append(numbers[digit]).append(units[r])
            }

            if (r == 0 && zeroCount < 4) {
                result.trimEnd { it == numbers[0].single() }
                result.append(bigUnits[q])
            }
        }
        return result.toString().trimEnd { it == numbers[0].single() }
    }

    private fun convertDecimalPart(
        hasIntegerPart: Boolean,
        decimalPart: String,
        numbers: List<String>,
        fracUnits: List<String>
    ): String {
        val jiao = decimalPart[0].digitToIntOrNull() ?: 0
        val fen = decimalPart[1].digitToIntOrNull() ?: 0
        if (jiao == 0 && fen == 0) return ""

        val result = StringBuilder()
        // e.g. 1.05 -> "壹元零伍分"
        if (hasIntegerPart && jiao == 0 && fen != 0) result.append(numbers[0])
        if (jiao > 0) result.append(numbers[jiao]).append(fracUnits[0])
        if (fen > 0) result.append(numbers[fen]).append(fracUnits[1])
        return result.toString()
    }
}
