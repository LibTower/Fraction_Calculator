import org.junit.Test
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows

import com.example.fraction_calculator.calculator.Parser.Parser
import com.example.fraction_calculator.calculator.Parser.ExpressionNode
import com.example.fraction_calculator.calculator.Lexer.Token
import com.example.fraction_calculator.calculator.Parser.BinaryOperator
import com.example.fraction_calculator.calculator.Parser.UnaryOperator

class ParserTest{
    @Test
    fun parseNumber(){
        val parser = Parser()
        val tokens = listOf(Token.Number("5"))
        val result = parser.parse(tokens)
        assertEquals(ExpressionNode.Number("5"), result)
    }

    @Test
    fun parseAddition(){
        val parser = Parser()
        val tokens = listOf(Token.Number("5"), Token.Plus, Token.Number("7"))
        val result = parser.parse(tokens)
        assertEquals(ExpressionNode.BinaryOperation(BinaryOperator.ADD, ExpressionNode.Number("5"),
            ExpressionNode.Number("7")), result)
    }

    @Test
    fun parseOperatorPrecedence(){
        val parser = Parser()
        val tokens = listOf(
            Token.Number("5"),
            Token.Plus,
            Token.Number("7"),
            Token.Multiply,
            Token.Number("6")
        )
        val result = parser.parse(tokens)
        assertEquals(
            ExpressionNode.BinaryOperation(
                BinaryOperator.ADD,
                ExpressionNode.Number("5"),
                ExpressionNode.BinaryOperation(
                    BinaryOperator.MULTIPLY,
                    ExpressionNode.Number("7"),
                    ExpressionNode.Number("6")
                )
            ), result
        )

    }

    @Test
    fun parseDivisionPrecedence() {
        val parser = Parser()
        val tokens = listOf(
            Token.Number("20"),
            Token.Minus,
            Token.Number("12"),
            Token.Divide,
            Token.Number("3")
        )
        val result = parser.parse(tokens)
        assertEquals(
            ExpressionNode.BinaryOperation(
                BinaryOperator.SUBTRACT,
                ExpressionNode.Number("20"),
                ExpressionNode.BinaryOperation(
                    BinaryOperator.DIVIDE,
                    ExpressionNode.Number("12"),
                    ExpressionNode.Number("3")
                )
            ), result
        )
    }

    @Test
    fun parseUnaryMinus(){
        val parser = Parser()
        val tokens = listOf(Token.Minus, Token.Number("5"))
        val result = parser.parse(tokens)
        assertEquals(ExpressionNode.UnaryOperation(
            UnaryOperator.NEGATE,
            ExpressionNode.Number("5")), result
        )
    }

    @Test
    fun parseLeftAssociativity() {
        val parser = Parser()
        val tokens = listOf(
            Token.Number("8"),
            Token.Minus,
            Token.Number("3"),
            Token.Minus,
            Token.Number("1"))
        val result = parser.parse(tokens)
        assertEquals(
            ExpressionNode.BinaryOperation(
                BinaryOperator.SUBTRACT,
                ExpressionNode.BinaryOperation(
                    BinaryOperator.SUBTRACT,
                    ExpressionNode.Number("8"),
                    ExpressionNode.Number("3")
                ),
                ExpressionNode.Number("1")
            ), result
        )
    }

    @Test
    fun parseBinaryAndUnaryMinus(){
        val parser = Parser()
        val tokens = listOf(
            Token.Number("8"),
            Token.Minus,
            Token.Minus,
            Token.Number("3")
        )
        val result = parser.parse(tokens)
        assertEquals(ExpressionNode.BinaryOperation(
            BinaryOperator.SUBTRACT,
            ExpressionNode.Number("8"),
            ExpressionNode.UnaryOperation(
                UnaryOperator.NEGATE,
                ExpressionNode.Number("3")
            )
        ), result)

    }

    @Test
    fun parseLongExpression() {
        val parser = Parser()
        val tokens = listOf(
            Token.Number("10"),
            Token.Plus,
            Token.Number("5"),
            Token.Minus,
            Token.Number("3"),
            Token.Plus,
            Token.Number("8"),
            Token.Minus,
            Token.Number("2"),
            Token.Plus,
            Token.Number("6"),
            Token.Minus,
            Token.Number("4")
        )
        val result = parser.parse(tokens)

        assertEquals(
            ExpressionNode.BinaryOperation(
                BinaryOperator.SUBTRACT,
                ExpressionNode.BinaryOperation(
                    BinaryOperator.ADD,
                    ExpressionNode.BinaryOperation(
                        BinaryOperator.SUBTRACT,
                        ExpressionNode.BinaryOperation(
                            BinaryOperator.ADD,
                            ExpressionNode.BinaryOperation(
                                BinaryOperator.SUBTRACT,
                                ExpressionNode.BinaryOperation(
                                    BinaryOperator.ADD,
                                    ExpressionNode.Number("10"),
                                    ExpressionNode.Number("5")
                                ),
                                ExpressionNode.Number("3")
                            ),
                            ExpressionNode.Number("8")
                        ),
                        ExpressionNode.Number("2")
                    ),
                    ExpressionNode.Number("6")
                ),
                ExpressionNode.Number("4")
            ), result
        )
    }

    @Test
    fun parseComplexExpression() {
        val parser = Parser()
        val tokens = listOf(
            Token.Number("15"),
            Token.Plus,
            Token.Number("8"),
            Token.Multiply,
            Token.Minus,
            Token.Number("3"),
            Token.Minus,
            Token.Number("24"),
            Token.Divide,
            Token.Number("6"),
            Token.Plus,
            Token.Minus,
            Token.Number("5"),
            Token.Multiply,
            Token.Number("2"),
            Token.Minus,
            Token.Minus,
            Token.Number("4")
        )

        val result = parser.parse(tokens)

        assertEquals(
            ExpressionNode.BinaryOperation(
                BinaryOperator.SUBTRACT,
                ExpressionNode.BinaryOperation(
                    BinaryOperator.ADD,
                    ExpressionNode.BinaryOperation(
                        BinaryOperator.SUBTRACT,
                        ExpressionNode.BinaryOperation(
                            BinaryOperator.ADD,
                            ExpressionNode.Number("15"),
                            ExpressionNode.BinaryOperation(
                                BinaryOperator.MULTIPLY,
                                ExpressionNode.Number("8"),
                                ExpressionNode.UnaryOperation(
                                    UnaryOperator.NEGATE,
                                    ExpressionNode.Number("3")
                                )
                            )
                        ),
                        ExpressionNode.BinaryOperation(
                            BinaryOperator.DIVIDE,
                            ExpressionNode.Number("24"),
                            ExpressionNode.Number("6")
                        )
                    ),
                    ExpressionNode.BinaryOperation(
                        BinaryOperator.MULTIPLY,
                        ExpressionNode.UnaryOperation(
                            UnaryOperator.NEGATE,
                            ExpressionNode.Number("5")
                        ),
                        ExpressionNode.Number("2")
                    )
                ),
                ExpressionNode.UnaryOperation(
                    UnaryOperator.NEGATE,
                    ExpressionNode.Number("4")
                )
            ),
            result
        )
    }

    @Test
    fun parseEmptyExpression() {
        val parser = Parser()

        assertThrows(IllegalArgumentException::class.java) {
            parser.parse(emptyList())
        }
    }

    @Test
    fun parseExpressionStartingWithOperator() {
        val parser = Parser()
        val tokens = listOf(
            Token.Plus,
            Token.Number("5")
        )

        assertThrows(IllegalArgumentException::class.java) {
            parser.parse(tokens)
        }
    }

    @Test
    fun parseExpressionEndingWithOperator() {
        val parser = Parser()
        val tokens = listOf(
            Token.Number("5"),
            Token.Plus
        )

        assertThrows(IllegalArgumentException::class.java) {
            parser.parse(tokens)
        }
    }

    @Test
    fun parseTwoOperatorsInARow() {
        val parser = Parser()
        val tokens = listOf(
            Token.Number("5"),
            Token.Plus,
            Token.Multiply,
            Token.Number("3")
        )

        assertThrows(IllegalArgumentException::class.java) {
            parser.parse(tokens)
        }
    }

    @Test
    fun parseTwoNumbersInARow() {
        val parser = Parser()
        val tokens = listOf(
            Token.Number("5"),
            Token.Number("3")
        )

        assertThrows(IllegalArgumentException::class.java) {
            parser.parse(tokens)
        }
    }

    @Test
    fun parseExpressionWithOnlyOperator() {
        val parser = Parser()

        assertThrows(IllegalArgumentException::class.java) {
            parser.parse(listOf(Token.Minus))
        }
    }
}