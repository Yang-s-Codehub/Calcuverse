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
 * Converts numbers between arbitrary bases (2-36), including fractional values.
 *
 * All functions are pure and free of any Android or Compose dependency, so this
 * file can be dropped into any Kotlin (JVM / Android / Multiplatform) project.
 */
object BaseConverter {

    /**
     * Parses [input] in base [fromBase] and returns its decimal value.
     *
     * @throws NumberFormatException if the input is empty or contains invalid digits.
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
     * Formats [decimal] in base [toBase].
     *
     * @param precision maximum number of fractional digits (capped at 16).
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
     * Converts [input] from [fromBase] directly to [toBase].
     */
    fun convert(input: String, fromBase: Int, toBase: Int, precision: Int = 6): String {
        val decimalValue = convertToDecimal(input, fromBase)
        return convertFromDecimal(decimalValue, toBase, precision).uppercase()
    }

    /**
     * Converts [input] from [fromBase] into binary / octal / decimal / hexadecimal at once.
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
     * Returns true if [input] is a well-formed number in base [base].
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

/** Result of [BaseConverter.convertToAllBases]. */
data class BaseConversionResult(
    val binary: String = "",
    val octal: String = "",
    val decimal: String = "",
    val hexadecimal: String = ""
)
