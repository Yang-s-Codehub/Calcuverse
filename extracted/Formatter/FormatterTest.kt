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

class FormatterTest {

    @Test
    fun testUSStyleFormatting() {
        val formatter = Formatter(FormatType.COMMA_PERIOD)
        assertEquals("1,000", formatter.formatNumber("1000"))
        assertEquals("1,000.5", formatter.formatNumber("1000.5"))
        assertEquals("1,000,000.123", formatter.formatNumber("1000000.123"))
        assertEquals("-1,000", formatter.formatNumber("-1000"))
    }

    @Test
    fun testGermanStyleFormatting() {
        val formatter = Formatter(FormatType.DOT_COMMA)
        assertEquals("1.000", formatter.formatNumber("1000"))
        assertEquals("1.000,5", formatter.formatNumber("1000.5"))
        assertEquals("1.000.000,123", formatter.formatNumber("1000000.123"))
    }

    @Test
    fun testIndianStyleFormatting() {
        val formatter = Formatter(FormatType.INDIAN_COMMA_PERIOD)
        assertEquals("10,00,000", formatter.formatNumber("1000000"))
        assertEquals("1,00,00,000", formatter.formatNumber("10000000"))
        assertEquals("-10,00,000", formatter.formatNumber("-1000000"))
    }

    @Test
    fun testNoSeparatorFormats() {
        assertEquals("1000.5", Formatter(FormatType.NO_SEPARATOR_PERIOD).formatNumber("1000.5"))
        assertEquals("1000,5", Formatter(FormatType.NO_SEPARATOR_COMMA).formatNumber("1000.5"))
    }

    @Test
    fun testEdgeCases() {
        val formatter = Formatter(FormatType.COMMA_PERIOD)
        assertEquals("", formatter.formatNumber(""))
        assertEquals("5", formatter.formatNumber("5"))
        assertEquals("0", formatter.formatNumber("0.0", removeTrailingZero = true))
        assertEquals("-0", formatter.formatNumber("-0.0000", removeTrailingZero = true))
    }

    @Test
    fun testTrailingZeroStripping() {
        val formatter = Formatter(FormatType.COMMA_PERIOD)
        assertEquals("9", formatter.formatNumber("9.00", removeTrailingZero = true))
        assertEquals("123,456.789", formatter.formatNumber("123456.789", 8, true))
        assertEquals("123,456.79", formatter.formatNumber("123456.789", 2, true))
        assertEquals("100", formatter.formatNumber("99.999", 2, true))
    }

    @Test
    fun testFormatExpression() {
        val formatter = Formatter(FormatType.COMMA_PERIOD)
        assertEquals("1,000+2,000", formatter.formatExpression("1000+2000"))
    }
}
