package com.example.fraction_calculator.calculator.Parser

import com.example.fraction_calculator.calculator.Lexer.Token

class Parser {

    private lateinit var tokens: List<Token>
    private var position = 0
    private fun currentToken(): Token? {
        return tokens.getOrNull(position)
    }
    private fun advance(){
        position++
    }
    private fun parseExpression(): ExpressionNode {
        var left = parseTerm()
        while (currentToken() is Token.Minus || currentToken() is Token.Plus){
            val token = currentToken()
            advance()
            val right = parseTerm()
            if (token is Token.Minus){
                left = ExpressionNode.BinaryOperation(BinaryOperator.SUBTRACT, left, right)
            }
            else{
                left = ExpressionNode.BinaryOperation(BinaryOperator.ADD, left, right)
            }
        }
        return left
    }
    private fun parseTerm(): ExpressionNode{
        var left = parseUnary()
        while(currentToken() is Token.Multiply|| currentToken() is Token.Divide){
            val token = currentToken()
            advance()
            val right = parseUnary()
            if (token is Token.Multiply){
                left = ExpressionNode.BinaryOperation(BinaryOperator.MULTIPLY, left, right)
            }
            else{
                left = ExpressionNode.BinaryOperation(BinaryOperator.DIVIDE, left, right)

            }
        }
        return left
    }
    private fun parseUnary(): ExpressionNode{
        val token = currentToken()
        if(token is Token.Minus){
            advance()
            val operand: ExpressionNode = parseUnary()
            return ExpressionNode.UnaryOperation(UnaryOperator.NEGATE, operand)
        }
        else{
            return parsePrimary()
        }
    }
    private fun parsePrimary(): ExpressionNode {
        val token = currentToken()
        if (token is Token.Number){
            advance()
            return ExpressionNode.Number(token.value)
        }
        throw IllegalArgumentException("Expected a number")
    }

    fun parse(inputTokens: List<Token>): ExpressionNode {
        tokens = inputTokens
        position = 0
        val result = parseExpression()
        if(position != tokens.size){
            throw IllegalArgumentException("Unexpected token after expression")
        }
        return result
    }
}