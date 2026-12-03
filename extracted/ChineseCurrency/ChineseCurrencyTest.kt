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

class ChineseCurrencyTest {

    private fun conv(s: String) = ChineseCurrency.convert(s)

    @Test
    fun testBasicNumbers() {
        assertEquals("壹元整", conv("1"))
        assertEquals("贰元整", conv("2"))
        assertEquals("壹拾元整", conv("10"))
        assertEquals("壹拾壹元整", conv("11"))
        assertEquals("壹佰零壹元整", conv("101"))
        assertEquals("壹仟元整", conv("1000"))
        assertEquals("壹万零壹元整", conv("10001"))
    }

    @Test
    fun testLargeNumbers() {
        assertEquals("壹拾万元整", conv("100000"))
        assertEquals("壹佰万元整", conv("1000000"))
        assertEquals("壹亿元整", conv("100000000"))
    }

    @Test
    fun testDecimalNumbers() {
        assertEquals("壹元壹角", conv("1.1"))
        assertEquals("壹元壹角贰分", conv("1.12"))
        assertEquals("零元壹角", conv("0.1"))
        assertEquals("壹元零叁分", conv("1.03"))
        assertEquals("贰佰柒拾万零贰仟叁佰玖拾陆元零叁分", conv("2702396.03"))
    }

    @Test
    fun testNegativeNumbers() {
        assertEquals("负壹元整", conv("-1"))
        assertEquals("负壹元壹角", conv("-1.1"))
    }

    @Test
    fun testSpecialCases() {
        assertEquals("零元整", conv("0"))
        assertEquals("", conv(""))
    }

    @Test
    fun testCustomTables() {
        // Traditional-Chinese tables can be supplied per call.
        val traditional = listOf("零", "壹", "貳", "參", "肆", "伍", "陸", "柒", "捌", "玖")
        assertEquals("貳仟元整", ChineseCurrency.convert("2000", numbers = traditional))
    }
}
