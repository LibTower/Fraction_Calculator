package com.example.fraction_calculator.calculator.Lexer

class Lexer() {
    private val operators = setOf('-', '+', '/', '*')
    fun tokenize(expression: String): List<Token> {
        val result = mutableListOf<Token>()
        var number = ""
        for (char in expression){
            if(char in operators) {
                if (number.isNotEmpty()) {
                    result += Token.Number(number)
                    number = ""
                }
                when (char) {
                    '+' -> result += Token.Plus
                    '-' -> result += Token.Minus
                    '/' -> result += Token.Divide
                    '*' -> result += Token.Multiply
                }
            }
            else {number+=char}
        }
        if (number.isNotEmpty()) {
            result += Token.Number(number)
        }
        return result
    }
}