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
 * 在 2～36 进制之间转换数字，支持小数。
 *
 * 所有函数均为纯函数，且不依赖 Android 或 Compose，
 * 可直接放入任意 Kotlin（JVM / Android / 多平台）项目。
 */
object BaseConverter {

    /**
     * 将 [fromBase] 进制的字符串 [input] 解析为十进制数值。
     *
     * @throws NumberFormatException 输入为空或包含非法数字时抛出。
     */
    fun convertToDecimal(input: String, fromBase: Int): Double {
        if (input.isEmpty()) throw NumberFormatException("Input must not be empty")

        val isNegative = input.startsWith("-")
        val cleanInput = if (isNegative) input.drop(1) else input

        if (cleanInput.isEmpty()) throw NumberFormatException("Invalid input")

        val parts = cleanInput.split(".")
        val integerPart = parts[0]
        val fractionalPart = if (parts.size > 1) parts[1] else ""

        val integerValue =
            if (integerPart.isNotEmpty()) integerPart.toLong(fromBase).toDouble() else 0.0

        val fractionalValue =
            if (fractionalPart.isNotEmpty()) convertFractionalPartToDecimal(
                fractionalPart,
                fromBase
            ) else 0.0

        val decimalValue = integerValue + fractionalValue
        return if (isNegative) -decimalValue else decimalValue
    }

    private fun convertFractionalPartToDecimal(fractionalPart: String, base: Int): Double {
        var result = 0.0
        val baseDouble = base.toDouble()
        for (i in fractionalPart.indices) {
            val digitValue = fractionalPart[i].digitToInt(base)
            result += digitValue / calculatePower(baseDouble, (i + 1).toDouble())
        }
        return result
    }

    private fun calculatePower(base: Double, exponent: Double): Double {
        var result = 1.0
        repeat(exponent.toInt()) {
            result *= base
        }
        return result
    }

    /**
     * 将十进制数值 [decimal] 格式化为 [toBase] 进制字符串。
     *
     * @param precision 最多保留的小数位数，最大为 16。
     */
    fun convertFromDecimal(decimal: Double, toBase: Int, precision: Int = 6): String {
        if (decimal == 0.0) return "0"

        val isNegative = decimal < 0
        val absValue = if (isNegative) -decimal else decimal

        val integerValue = absValue.toLong()
        val fractionalValue = absValue - integerValue

        val integerPart =
            if (integerValue == 0L) "0" else integerValue.toString(toBase).uppercase()

        val fractionalPart = if (fractionalValue > 0.0) {
            val frac = convertFractionalPartFromDecimal(fractionalValue, toBase, precision)
            if (frac.isEmpty()) "" else ".$frac"
        } else ""

        val result = "$integerPart$fractionalPart"
        return if (isNegative) "-$result" else result
    }

    private fun convertFractionalPartFromDecimal(
        fractionalValue: Double,
        toBase: Int,
        precision: Int
    ): String {
        val result = StringBuilder()
        var value = fractionalValue
        val baseDouble = toBase.toDouble()
        for (i in 0 until precision.coerceAtMost(16)) {
            if (value == 0.0) break
            value *= baseDouble
            val digit = value.toInt()
            result.append(digit.toString(toBase).uppercase())
            value -= digit
        }
        return result.toString().trimEnd('0')
    }

    /**
     * 将 [input] 从 [fromBase] 进制直接转换为 [toBase] 进制。
     */
    fun convert(input: String, fromBase: Int, toBase: Int, precision: Int = 6): String {
        val decimalValue = convertToDecimal(input, fromBase)
        return convertFromDecimal(decimalValue, toBase, precision).uppercase()
    }

    /**
     * 将 [input] 从 [fromBase] 进制一次性转换为二进制、八进制、十进制和十六进制。
     */
    fun convertToAllBases(
        input: String,
        fromBase: Int,
        precision: Int = 16
    ): BaseConversionResult {
        val decimalValue = convertToDecimal(input, fromBase)
        return BaseConversionResult(
            binary = convertFromDecimal(decimalValue, 2, precision),
            octal = convertFromDecimal(decimalValue, 8, precision),
            decimal = convertFromDecimal(decimalValue, 10, precision),
            hexadecimal = convertFromDecimal(decimalValue, 16, precision).uppercase()
        )
    }

    /**
     * 判断 [input] 是否为合法的 [base] 进制数字字符串。
     */
    fun isValidInput(input: String, base: Int): Boolean {
        if (input.isEmpty()) return false

        val cleanInput = if (input.startsWith("-")) input.drop(1) else input
        if (cleanInput.isEmpty() || cleanInput.startsWith(".") || cleanInput.endsWith(".")) {
            return false
        }

        val parts = cleanInput.split(".")
        if (parts.size > 2) return false

        val integerPart = parts[0]
        val fractionalPart = if (parts.size > 1) parts[1] else ""

        return try {
            if (integerPart.isNotEmpty()) integerPart.toLong(base)
            if (fractionalPart.isNotEmpty()) {
                fractionalPart.forEach { char ->
                    if (char.digitToIntOrNull(base) == null) return false
                }
            }
            true
        } catch (_: NumberFormatException) {
            false
        }
    }
}

/** [BaseConverter.convertToAllBases] 的转换结果。 */
data class BaseConversionResult(
    val binary: String = "",
    val octal: String = "",
    val decimal: String = "",
    val hexadecimal: String = ""
)
