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

class ExpressionParserTest {

    private fun calc(expr: String, decimals: Int = 6, halfUp: Boolean = true) =
        ExpressionParser(expr).getResult(decimals, halfUp)

    @Test
    fun testBasicArithmetic() {
        assertEquals("4", calc("2+2"))
        assertEquals("6", calc("2*3"))
        assertEquals("1", calc("3-2"))
        assertEquals("2.5", calc("5/2"))
    }

    @Test
    fun testOperatorPrecedence() {
        assertEquals("14", calc("2+3*4"))
        assertEquals("20", calc("(2+3)*4"))
        assertEquals("1", calc("10-6-3"))
    }

    @Test
    fun testUnaryAndParentheses() {
        assertEquals("-5", calc("-5"))
        assertEquals("5", calc("--5"))
        assertEquals("3", calc("-(2-5)"))
    }

    @Test
    fun testPercent() {
        assertEquals("0.5", calc("50%"))
        assertEquals("100", calc("10000*1%"))
    }

    @Test
    fun testDivisionByZero() {
        assertEquals("Error", calc("1/0"))
    }

    @Test
    fun testInvalidExpression() {
        assertEquals("Error", calc("2+"))
        assertEquals("Error", calc("abc"))
        assertEquals("Error", calc("2&&3"))
    }

    @Test
    fun testRoundingAndTrailingZeros() {
        assertEquals("1.41", calc("1.41421356", 2))
        assertEquals("1.42", calc("1.415", 2, halfUp = true))
        assertEquals("1.41", calc("1.419", 2, halfUp = false))
        assertEquals("1000", calc("999.999", 2, halfUp = true))
    }
}
