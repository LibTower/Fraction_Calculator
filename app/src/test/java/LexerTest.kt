import org.junit.Test
import org.junit.Assert.assertEquals

import com.example.fraction_calculator.calculator.Lexer.Lexer
import com.example.fraction_calculator.calculator.Lexer.Token

class LexerTest{
    @Test
    fun tokenizeNumber(){
        val lexer = Lexer()
        val expression = "123"
        val result = lexer.tokenize(expression)

        assertEquals(
            listOf(Token.Number("123")),
            result
        )
    }

    @Test
    fun tokenizeLongNumber(){
        val lexer = Lexer()
        val expression = "123456789"
        val result = lexer.tokenize(expression)

        assertEquals(
            listOf(Token.Number("123456789")),
            result
        )
    }

    @Test
    fun tokenizePlus(){
        val lexer = Lexer()
        val expression = "5+3"
        val result = lexer.tokenize(expression)

        assertEquals(
            listOf(Token.Number("5"), Token.Plus, Token.Number("3"),),
            result
        )
    }

    @Test
    fun tokenizeMinus(){
        val lexer = Lexer()
        val expression = "5-3"
        val result = lexer.tokenize(expression)

        assertEquals(
            listOf(Token.Number("5"), Token.Minus, Token.Number("3"),),
            result
        )
    }

    @Test
    fun tokenizeMultiple(){
        val lexer = Lexer()
        val expression = "5*3"
        val result = lexer.tokenize(expression)

        assertEquals(
            listOf(Token.Number("5"), Token.Multiply, Token.Number("3"),),
            result
        )
    }

    @Test
    fun tokenizeDivision(){
        val lexer = Lexer()
        val expression = "5/3"
        val result = lexer.tokenize(expression)

        assertEquals(
            listOf(Token.Number("5"), Token.Divide, Token.Number("3"),),
            result
        )
    }

    @Test
    fun tokenizeLongExpression() {
        val lexer = Lexer()
        val expression = "123+45-6*7/8"
        val result = lexer.tokenize(expression)

        assertEquals(
            listOf(
                Token.Number("123"),
                Token.Plus,
                Token.Number("45"),
                Token.Minus,
                Token.Number("6"),
                Token.Multiply,
                Token.Number("7"),
                Token.Divide,
                Token.Number("8")
            ),
            result
        )
    }

    @Test
    fun tokenizeMultipleNumbers() {
        val lexer = Lexer()
        val expression = "123+456+789"
        val result = lexer.tokenize(expression)

        assertEquals(
            listOf(
                Token.Number("123"),
                Token.Plus,
                Token.Number("456"),
                Token.Plus,
                Token.Number("789")
            ),
            result
        )
    }

    @Test
    fun tokenizeOperatorOrder() {
        val lexer = Lexer()
        val expression = "5/3*2-1+4"
        val result = lexer.tokenize(expression)

        assertEquals(
            listOf(
                Token.Number("5"),
                Token.Divide,
                Token.Number("3"),
                Token.Multiply,
                Token.Number("2"),
                Token.Minus,
                Token.Number("1"),
                Token.Plus,
                Token.Number("4")
            ),
            result
        )
    }

    @Test
    fun tokenizeUnaryMinus() {
        val lexer = Lexer()
        val expression = "-5"
        val result = lexer.tokenize(expression)

        assertEquals(
            listOf(
                Token.Minus,
                Token.Number("5")
            ),
            result
        )
    }

    @Test
    fun tokenizeEmptyExpression() {
        val lexer = Lexer()
        val expression = ""
        val result = lexer.tokenize(expression)

        assertEquals(
            emptyList<Token>(),
            result
        )
    }

    @Test
    fun tokenizeExpressionEndingWithOperator() {
        val lexer = Lexer()
        val expression = "5+"
        val result = lexer.tokenize(expression)

        assertEquals(
            listOf(
                Token.Number("5"),
                Token.Plus
            ),
            result
        )
    }
}