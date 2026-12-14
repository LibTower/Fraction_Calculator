package com.example.fraction_calculator.calculator.Parser

sealed class ExpressionNode {
    data class Number(val value: String): ExpressionNode()
    data class BinaryOperation(
        val operator: BinaryOperator,
        val left: ExpressionNode,
        val right: ExpressionNode
    ): ExpressionNode()
    data class UnaryOperation(
        val operator: UnaryOperator,
        val node: ExpressionNode
    ): ExpressionNode()
}