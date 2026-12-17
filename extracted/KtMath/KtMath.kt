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

import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.acos
import kotlin.math.asin
import kotlin.math.atan
import kotlin.math.ceil
import kotlin.math.cos
import kotlin.math.exp
import kotlin.math.floor
import kotlin.math.log
import kotlin.math.log10
import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow
import kotlin.math.round
import kotlin.math.sign
import kotlin.math.sin
import kotlin.math.sqrt
import kotlin.math.tan

// 函数变量使用数学斜体 𝑥，避免与 exp()、max() 等函数名里的 x 混淆。
private const val VARIABLE_X = "𝑥"

/**
 * 把表达式编译成纯 Kotlin 求值器，供函数图像逐点采样使用。
 *
 * calc 是 JS 引擎调用，逐点采样会产生数千次跨语言边界开销，因此这里用一个
 * 递归下降解析器覆盖主计算器键盘能产生的语法。函数/常量名与主计算器保持一致，
 * 同时接受归一化前后的写法（如 ln/log、arcsin/asin、π/pi、ℯ/e）。
 * 解析失败返回 null，调用方可回退到普通结果展示。
 *
 * 不支持 math.js 的复数（i）与单位后缀；遇到它们解析失败，交给主计算器求值。
 */
class ExpressionFunction private constructor(private val root: Node) {
    operator fun invoke(x: Double): Double = root.eval(x)

    companion object {
        // 将表达式编译为语法树；任一步解析失败都返回 null，由调用方回退到其他求值器。
        fun compile(expression: String): ExpressionFunction? = try {
            val tokens = Tokenizer(expression).tokenize()
            if (tokens.isEmpty()) null else Parser(tokens).parse()?.let(::ExpressionFunction)
        } catch (_: Exception) {
            null
        }

        /**
         * 直接求值并格式化为字符串，用于小组件和悬浮计算器。
         * 解析/计算失败返回空字符串，与主计算器无结果时的展示一致。
         */
        fun getResult(expression: String, decimals: Int, halfUp: Boolean = true): String {
            val function = compile(expression) ?: return ""
            return try {
                formatResult(function(0.0), decimals, halfUp)
            } catch (_: Exception) {
                ""
            }
        }

        // 按指定小数位数与舍入模式输出定点字符串，避免科学计数法。
        private fun formatResult(value: Double, decimals: Int, halfUp: Boolean): String {
            if (value.isNaN() || value.isInfinite()) return ""

            val factor = pow10(decimals)
            val scaled = if (halfUp) {
                round(value * factor)
            } else if (value >= 0) {
                floor(value * factor)
            } else {
                ceil(value * factor)
            }

            val integerPart = (scaled / factor).toLong()
            val fractional = abs(scaled % factor).toLong()

            val fraction = StringBuilder()
            var remaining = fractional
            repeat(decimals) {
                fraction.insert(0, (remaining % 10).toInt())
                remaining /= 10
            }
            val fractionText = fraction.toString().trimEnd('0')

            return if (fractionText.isEmpty()) {
                integerPart.toString()
            } else {
                "$integerPart.$fractionText"
            }
        }

        private fun pow10(n: Int): Double {
            var result = 1.0
            repeat(n) { result *= 10.0 }
            return result
        }
    }
}

private sealed interface Token {
    class Number(val value: Double) : Token
    class Ident(val name: String) : Token
    class Op(val symbol: Char) : Token
    object LParen : Token
    object RParen : Token
    object Comma : Token
    object Factorial : Token
}

private val FUNCTION_NAMES = setOf(
    "sin", "cos", "tan",
    "asin", "acos", "atan", "arcsin", "arccos", "arctan",
    "√", "sqrt", "abs", "exp",
    "ln", "log", "log10",
    "floor", "ceil", "round", "sign",
    "pow", "max", "min", "mod"
)

/** 主计算器的上标按钮：² ³ ⁴ … 等价于 ^n。 */
private val SUPERSCRIPTS = mapOf(
    '⁰' to 0, '¹' to 1, '²' to 2, '³' to 3, '⁴' to 4,
    '⁵' to 5, '⁶' to 6, '⁷' to 7, '⁸' to 8, '⁹' to 9
)

/** 词法分析器：把输入切分为数字、标识符、运算符与括号。 */
private class Tokenizer(private val source: String) {
    fun tokenize(): List<Token> {
        val tokens = mutableListOf<Token>()
        var i = 0
        while (i < source.length) {
            if (source.startsWith(VARIABLE_X, i)) {
                tokens += Token.Ident(VARIABLE_X)
                i += VARIABLE_X.length
                continue
            }
            val c = source[i]
            when {
                c.isWhitespace() -> i++
                c.isDigit() || c == '.' -> {
                    val start = i
                    while (i < source.length && source[i].isDigit()) i++
                    if (i < source.length && source[i] == '.') {
                        i++
                        while (i < source.length && source[i].isDigit()) i++
                    }
                    if (i < source.length && (source[i] == 'e' || source[i] == 'E')) {
                        val mark = i
                        i++
                        if (i < source.length && (source[i] == '+' || source[i] == '-')) i++
                        val digitsStart = i
                        while (i < source.length && source[i].isDigit()) i++
                        if (i == digitsStart) i = mark
                    }
                    val text = source.substring(start, i)
                    tokens += Token.Number(text.toDoubleOrNull() ?: return emptyList())
                }

                c.isLetter() || c == '_' || c == '√' -> {
                    val start = i
                    while (i < source.length && (source[i].isLetterOrDigit() || source[i] == '_' || source[i] == '√')) i++
                    tokens += Token.Ident(source.substring(start, i))
                }

                c == '(' -> {
                    tokens += Token.LParen; i++
                }

                c == ')' -> {
                    tokens += Token.RParen; i++
                }

                c == ',' -> {
                    tokens += Token.Comma; i++
                }

                c in "+-*/^%" -> {
                    tokens += Token.Op(c); i++
                }

                // 主计算器键盘写法：× ÷ • · −
                c in "×•·" -> {
                    tokens += Token.Op('*'); i++
                }

                c == '÷' -> {
                    tokens += Token.Op('/'); i++
                }

                c == '−' -> {
                    tokens += Token.Op('-'); i++
                }

                c == '!' -> {
                    tokens += Token.Factorial; i++
                }

                c in SUPERSCRIPTS -> {
                    tokens += Token.Op('^')
                    tokens += Token.Number(SUPERSCRIPTS.getValue(c).toDouble())
                    i++
                }

                else -> return emptyList()
            }
        }
        return tokens
    }
}

private sealed interface Node {
    fun eval(x: Double): Double

    class Const(val value: Double) : Node {
        override fun eval(x: Double) = value
    }

    object Variable : Node {
        override fun eval(x: Double) = x
    }

    class Unary(val apply: (Double) -> Double, val child: Node) : Node {
        override fun eval(x: Double) = apply(child.eval(x))
    }

    class Binary(
        val apply: (Double, Double) -> Double,
        val left: Node,
        val right: Node
    ) : Node {
        override fun eval(x: Double) = apply(left.eval(x), right.eval(x))
    }
}

/** 递归下降解析器：按优先级从低到高构造表达式语法树。 */
private class Parser(private val tokens: List<Token>) {
    private var pos = 0

    private fun peek(): Token? = tokens.getOrNull(pos)
    private fun take(): Token? = tokens.getOrNull(pos++)

    // 解析完成后必须刚好消耗完所有 token，否则视为语法错误。
    fun parse(): Node? {
        val node = parseExpression()
        return if (peek() == null) node else null
    }

    // 加减法优先级最低，采用左结合方式构造节点。
    private fun parseExpression(): Node {
        var left = parseTerm()
        while (true) {
            val symbol = (peek() as? Token.Op)?.symbol ?: break
            if (symbol != '+' && symbol != '-') break
            take()
            val right = parseTerm()
            left = if (symbol == '+') {
                Node.Binary({ a, b -> a + b }, left, right)
            } else {
                Node.Binary({ a, b -> a - b }, left, right)
            }
        }
        return left
    }

    // 乘除取模优先级高于加减；数字、标识符或左括号相邻时视为隐式乘法。
    private fun parseTerm(): Node {
        var left = parseUnary()
        while (true) {
            when (val token = peek()) {
                is Token.Op -> {
                    if (token.symbol !in "*/%") return left
                    take()
                    val right = parseUnary()
                    left = when (token.symbol) {
                        '*' -> Node.Binary({ a, b -> a * b }, left, right)
                        '/' -> Node.Binary({ a, b -> a / b }, left, right)
                        else -> Node.Binary({ a, b -> a % b }, left, right)
                    }
                }

                // 隐式乘法：2x、x(x+1)、(x+1)(x-1)
                is Token.Number, is Token.Ident, is Token.LParen -> {
                    val right = parseUnary()
                    left = Node.Binary({ a, b -> a * b }, left, right)
                }

                else -> return left
            }
        }
    }

    // 处理一元正负号，符号可以连续出现（如 --2）。
    private fun parseUnary(): Node {
        val symbol = (peek() as? Token.Op)?.symbol
        if (symbol == '+' || symbol == '-') {
            take()
            val child = parseUnary()
            return if (symbol == '-') Node.Unary({ -it }, child) else child
        }
        return parsePower()
    }

    // 幂、百分号与阶乘优先级最高，按从左到右依次折叠到右结合的一元/二元节点上。
    private fun parsePower(): Node {
        var base = parsePrimary()
        while ((peek() as? Token.Op)?.symbol == '^') {
            take()
            val exponent = parseUnary()
            base = Node.Binary({ a, b -> a.pow(b) }, base, exponent)
        }
        while ((peek() as? Token.Op)?.symbol == '%') {
            take()
            base = Node.Binary({ a, _ -> a / 100.0 }, base, Node.Const(1.0))
        }
        while (peek() is Token.Factorial) {
            take()
            base = Node.Unary({ factorial(it) }, base)
        }
        return base
    }

    /** 整数阶乘；非整数或过大时返回 NaN，由采样器跳过。 */
    private fun factorial(value: Double): Double {
        if (value < 0 || value != floor(value) || value > 170) return Double.NaN
        var result = 1.0
        var i = 2.0
        while (i <= value) {
            result *= i
            i += 1.0
        }
        return result
    }

    private fun parsePrimary(): Node = when (val token = take()) {
        is Token.Number -> Node.Const(token.value)
        is Token.LParen -> {
            val node = parseExpression()
            if (take() !is Token.RParen) throw IllegalArgumentException("missing )")
            node
        }

        is Token.Ident -> {
            // 只有已知函数名才解释为调用；x(x+1) 应走隐式乘法
            if (peek() is Token.LParen && token.name in FUNCTION_NAMES) {
                take()
                val args = mutableListOf<Node>()
                if (peek() !is Token.RParen) {
                    args += parseExpression()
                    while (peek() is Token.Comma) {
                        take()
                        args += parseExpression()
                    }
                }
                if (take() !is Token.RParen) throw IllegalArgumentException("missing )")
                functionNode(token.name, args)
            } else {
                constantNode(token.name)
            }
        }

        else -> throw IllegalArgumentException("unexpected token")
    }

    private fun constantNode(name: String): Node = when (name) {
        VARIABLE_X -> Node.Variable
        "pi", "PI", "π" -> Node.Const(PI)
        "e", "E", "ℯ" -> Node.Const(kotlin.math.E)
        else -> throw IllegalArgumentException("unknown symbol $name")
    }

    // 将已知函数名映射到对应运算，并在此统一校验参数个数。
    private fun functionNode(name: String, args: List<Node>): Node {
        fun unary(f: (Double) -> Double): Node {
            require(args.size == 1) { "$name expects 1 argument" }
            return Node.Unary(f, args[0])
        }

        fun binary(f: (Double, Double) -> Double): Node {
            require(args.size == 2) { "$name expects 2 arguments" }
            return Node.Binary(f, args[0], args[1])
        }

        return when (name) {
            "sin" -> unary { sin(it) }
            "cos" -> unary { cos(it) }
            "tan" -> unary { tan(it) }
            // 主计算器键盘写 arcsin/arccos/arctan，toExpression 会归一化成 asin/acos/atan
            "asin", "arcsin" -> unary { asin(it) }
            "acos", "arccos" -> unary { acos(it) }
            "atan", "arctan" -> unary { atan(it) }
            "√", "sqrt" -> unary { sqrt(it) }
            "abs" -> unary { abs(it) }
            "exp" -> unary { exp(it) }
            // 主计算器键盘写 ln，toExpression 会归一化成 log（math.js 的 log 即自然对数）
            "ln", "log" -> unary { log(it, kotlin.math.E) }
            "log10" -> unary { log10(it) }
            "floor" -> unary { floor(it) }
            "ceil" -> unary { ceil(it) }
            "round" -> unary { round(it) }
            "sign" -> unary { sign(it) }
            "pow" -> binary { a, b -> a.pow(b) }
            "max" -> binary { a, b -> max(a, b) }
            "min" -> binary { a, b -> min(a, b) }
            "mod" -> binary { a, b -> a % b }
            else -> throw IllegalArgumentException("unknown function $name")
        }
    }
}
