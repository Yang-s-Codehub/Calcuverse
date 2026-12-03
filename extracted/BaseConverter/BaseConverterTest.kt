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

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class BaseConverterTest {

    @Test
    fun testBinaryToDecimal() {
        assertEquals(5.0, BaseConverter.convertToDecimal("101", 2), 1e-10)
        assertEquals(-5.0, BaseConverter.convertToDecimal("-101", 2), 1e-10)
        assertEquals(0.0, BaseConverter.convertToDecimal("0", 2), 1e-10)
    }

    @Test
    fun testDecimalToBinary() {
        assertEquals("101", BaseConverter.convertFromDecimal(5.0, 2))
        assertEquals("-101", BaseConverter.convertFromDecimal(-5.0, 2))
        assertEquals("0", BaseConverter.convertFromDecimal(0.0, 2))
    }

    @Test
    fun testOctalToDecimal() {
        assertEquals(64.0, BaseConverter.convertToDecimal("100", 8), 1e-10)
        assertEquals(7.0, BaseConverter.convertToDecimal("7", 8), 1e-10)
    }

    @Test
    fun testHexadecimalRoundTrip() {
        assertEquals(255.0, BaseConverter.convertToDecimal("FF", 16), 1e-10)
        assertEquals("FF", BaseConverter.convertFromDecimal(255.0, 16))
        assertEquals("-FF", BaseConverter.convertFromDecimal(-255.0, 16))
    }

    @Test
    fun testCrossBaseConversion() {
        assertEquals("A", BaseConverter.convert("1010", 2, 16))
        assertEquals("1000000", BaseConverter.convert("100", 8, 2))
        assertEquals("377", BaseConverter.convert("FF", 16, 8))
    }

    @Test
    fun testBatchConversion() {
        val result = BaseConverter.convertToAllBases("1010", 2)
        assertEquals("1010", result.binary)
        assertEquals("12", result.octal)
        assertEquals("10", result.decimal)
        assertEquals("A", result.hexadecimal)
    }

    @Test
    fun testInvalidInput() {
        assertFailsWith<NumberFormatException> { BaseConverter.convertToDecimal("", 2) }
        assertFailsWith<NumberFormatException> { BaseConverter.convertToDecimal("-", 2) }
        assertFailsWith<NumberFormatException> { BaseConverter.convertToDecimal("102", 2) }
        assertFailsWith<NumberFormatException> { BaseConverter.convertToDecimal("8", 8) }
        assertFailsWith<NumberFormatException> { BaseConverter.convertToDecimal("G", 16) }
    }

    @Test
    fun testInputValidation() {
        assertEquals(true, BaseConverter.isValidInput("101", 2))
        assertEquals(true, BaseConverter.isValidInput("-101", 2))
        assertEquals(false, BaseConverter.isValidInput("", 2))
        assertEquals(false, BaseConverter.isValidInput("-", 2))
        assertEquals(false, BaseConverter.isValidInput("102", 2))
        assertEquals(false, BaseConverter.isValidInput("G", 16))
    }

    @Test
    fun testFractionalBinaryToDecimal() {
        assertEquals(0.5, BaseConverter.convertToDecimal("0.1", 2), 1e-10)
        assertEquals(0.75, BaseConverter.convertToDecimal("0.11", 2), 1e-10)
        assertEquals(-0.5, BaseConverter.convertToDecimal("-0.1", 2), 1e-10)
        assertEquals("0.1", BaseConverter.convertFromDecimal(0.5, 2))
    }

    @Test
    fun testFractionalHexadecimal() {
        assertEquals(0.0625, BaseConverter.convertToDecimal("0.1", 16), 1e-10)
        assertEquals("0.1", BaseConverter.convertFromDecimal(0.125, 8))
    }

    @Test
    fun testFractionalInputValidation() {
        assertEquals(true, BaseConverter.isValidInput("101.101", 2))
        assertEquals(false, BaseConverter.isValidInput("0.2", 2))
        assertEquals(false, BaseConverter.isValidInput("0..1", 2))
    }

    @Test
    fun testPrecisionControl() {
        assertEquals(
            "3.243F6A8885A3",
            BaseConverter.convertFromDecimal(3.141592653589793, 16, 16)
        )
        // 1/3 is exactly 0.1 in ternary
        assertEquals("0.1", BaseConverter.convertFromDecimal(1.0 / 3.0, 3, 20))
    }
}
