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

/** 支持的千分位与小数分隔符组合。 */
enum class FormatType(val example: String) {
    COMMA_PERIOD("1,000,000.0"),
    INDIAN_COMMA_PERIOD("10,00,000.0"),
    NO_SEPARATOR_PERIOD("1000000.0"),
    DOT_COMMA("1.000.000,0"),
    NO_SEPARATOR_COMMA("1000000,0");
}

/**
 * 按地区习惯格式化数字与数学表达式的工具。
 *
 * 纯 Kotlin 实现，不依赖 Android 或 Compose。
 */
class Formatter(val formatType: FormatType = FormatType.COMMA_PERIOD) {

    /**
     * 按 [formatType] 格式化数字字符串 [number]。
     *
     * @param decimalLength 保留的小数位数；负数表示保留全部位数。
     * @param removeTrailingZero 是否去除小数部分末尾无意义的零。
     */
    fun formatNumber(
        number: String,
        decimalLength: Int = -1,
        removeTrailingZero: Boolean = false
    ): String {
        if (number.isEmpty()) return ""
        try {
            val parts = number.split(".", limit = 2)
            var integerPart = parts[0]

            val isNegative = integerPart.startsWith("-")
            val intPartToCheck = if (isNegative) integerPart.drop(1) else integerPart
            if (intPartToCheck.any { !it.isDigit() }) return number

            var decimalPart = if (parts.size > 1) parts[1] else ""
            if (decimalPart.isNotEmpty() && decimalPart.any { !it.isDigit() }) return number

            // 四舍五入（HALF_UP），并向高位逐级进位。
            if (decimalLength >= 0 && decimalPart.length > decimalLength) {
                val roundUp = decimalPart[decimalLength].digitToInt() >= 5
                decimalPart = decimalPart.take(decimalLength)

                if (roundUp) {
                    var carry = 1
                    val newDecimal = StringBuilder()
                    for (i in decimalPart.length - 1 downTo 0) {
                        val sum = decimalPart[i].digitToInt() + carry
                        newDecimal.append(sum % 10)
                        carry = sum / 10
                    }
                    decimalPart = newDecimal.reverse().toString()

                    if (carry > 0) {
                        val newInteger = StringBuilder()
                        for (i in intPartToCheck.length - 1 downTo 0) {
                            val sum = intPartToCheck[i].digitToInt() + carry
                            newInteger.append(sum % 10)
                            carry = sum / 10
                        }
                        if (carry > 0) newInteger.append(carry)
                        integerPart = (if (isNegative) "-" else "") + newInteger.reverse()
                    }
                }
            }

            val significantDecimals =
                if (removeTrailingZero) decimalPart.trimEnd('0') else decimalPart

            val formattedIntegerPart = when (formatType) {
                FormatType.COMMA_PERIOD -> integerPart.formatWithPattern(',')
                FormatType.INDIAN_COMMA_PERIOD -> integerPart.formatIndianStyle()
                FormatType.DOT_COMMA -> integerPart.formatWithPattern('.')
                else -> integerPart
            }

            return if (significantDecimals.isNotEmpty()) {
                formattedIntegerPart + when (formatType) {
                    FormatType.COMMA_PERIOD,
                    FormatType.INDIAN_COMMA_PERIOD,
                    FormatType.NO_SEPARATOR_PERIOD -> "."

                    FormatType.DOT_COMMA, FormatType.NO_SEPARATOR_COMMA -> ","
                } + significantDecimals
            } else {
                formattedIntegerPart
            }
        } catch (_: Exception) {
            return number
        }
    }

    /** 格式化数学表达式 [expression] 中出现的每个数字。 */
    fun formatExpression(
        expression: String,
        decimalLength: Int = -1,
        removeTrailingZero: Boolean = false
    ): String {
        if (expression.isEmpty()) return ""
        return numberRegex.replace(expression) { matchResult ->
            formatNumber(matchResult.value, decimalLength, removeTrailingZero)
        }
    }

    companion object {
        val numberRegex = Regex("""\d+(?:\.\d*)?""")
    }
}

private fun String.formatWithPattern(separator: Char, groupSize: Int = 3): String {
    val isNegative = startsWith("-")
    val absIntegerPart = if (isNegative) substring(1) else this

    val reversed = absIntegerPart.reversed()
    val grouped = mutableListOf<String>()
    for (i in reversed.indices step groupSize) {
        val end = minOf(i + groupSize, reversed.length)
        grouped.add(reversed.substring(i, end))
    }

    val formattedInteger = grouped.joinToString(separator.toString()).reversed()
    val sign = if (isNegative) "-" else ""
    return "$sign$formattedInteger"
}

/** 印度计数法（lakh / crore）：从右往左先取 3 位，之后每 2 位一组。 */
private fun String.formatIndianStyle(): String {
    val isNegative = startsWith("-")
    val absIntegerPart = if (isNegative) substring(1) else this

    val reversed = absIntegerPart.reversed()
    val grouped = mutableListOf<String>()
    if (reversed.length >= 3) grouped.add(reversed.take(3))
    for (i in 3 until reversed.length step 2) {
        val end = minOf(i + 2, reversed.length)
        grouped.add(reversed.substring(i, end))
    }

    val formattedInteger = grouped.joinToString(",").reversed()
    val sign = if (isNegative) "-" else ""
    return "$sign$formattedInteger"
}
