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
import kotlin.test.assertNull
import kotlin.test.assertTrue

class KtMathTest {

    private fun eval(expression: String, x: Double = 0.0): Double =
        ExpressionFunction.compile(expression)?.invoke(x) ?: Double.NaN

    private fun get(expression: String, decimals: Int = 6, halfUp: Boolean = true): String =
        ExpressionFunction.getResult(expression, decimals, halfUp)

    @Test
    fun testArithmeticAndPrecedence() {
        assertEquals(14.0, eval("2+3*4"), 1e-10)
        assertEquals(20.0, eval("(2+3)*4"), 1e-10)
        assertEquals(1.0, eval("10-6-3"), 1e-10)
        assertEquals(2.5, eval("5/2"), 1e-10)
        assertEquals(1.0, eval("7%3"), 1e-10)
    }

    @Test
    fun testUnaryAndPower() {
        assertEquals(5.0, eval("--5"), 1e-10)
        assertEquals(-5.0, eval("-(2+3)"), 1e-10)
        assertEquals(8.0, eval("2^3"), 1e-10)
        assertEquals(512.0, eval("2^3^2"), 1e-10)
        assertEquals(4.0, eval("2²"), 1e-10)
    }

    @Test
    fun testPercentAndFactorial() {
        assertEquals(0.5, eval("50%"), 1e-10)
        assertEquals(100.0, eval("10000*1%"), 1e-10)
        assertEquals(120.0, eval("5!"), 1e-10)
        assertTrue(eval("2.5!").isNaN())
    }

    @Test
    fun testFunctionsAndConstants() {
        assertEquals(0.0, eval("sin(0)"), 1e-10)
        assertEquals(3.0, eval("√(9)"), 1e-10)
        assertEquals(3.0, eval("sqrt(9)"), 1e-10)
        assertEquals(1.0, eval("ln(ℯ)"), 1e-10)
        assertEquals(1.0, eval("log10(1000)"), 1e-10)
        assertEquals(0.5, eval("arcsin(1)/π"), 1e-10)
        assertEquals(2.0, eval("max(1,2)"), 1e-10)
        assertEquals(1.0, eval("abs(-1)"), 1e-10)
    }

    @Test
    fun testVariableAndImplicitMultiplication() {
        assertEquals(3.0, eval("𝑥", x = 3.0), 1e-10)
        assertEquals(6.0, eval("2𝑥", x = 3.0), 1e-10)
        assertEquals(12.0, eval("𝑥(𝑥+1)", x = 3.0), 1e-10)
    }

    @Test
    fun testKeyboardAliases() {
        assertEquals(6.0, eval("2×3"), 1e-10)
        assertEquals(2.5, eval("5÷2"), 1e-10)
        assertEquals(1.0, eval("3−2"), 1e-10)
        assertEquals(6.0, eval("2•3"), 1e-10)
    }

    @Test
    fun testCompileFailure() {
        assertNull(ExpressionFunction.compile("2+"))
        assertNull(ExpressionFunction.compile("abc"))
        assertNull(ExpressionFunction.compile("(2+3"))
        assertNull(ExpressionFunction.compile(""))
        assertNull(ExpressionFunction.compile("1i"))
    }

    @Test
    fun testGetResultFormatting() {
        assertEquals("14", get("2+3*4"))
        assertEquals("0.3333", get("1/3", 4))
        assertEquals("2", get("1.5", 0))
        assertEquals("1", get("1.9", 0, halfUp = false))
        assertEquals("", get("1/0", 2))
        assertEquals("", get("2+", 2))
    }
}
