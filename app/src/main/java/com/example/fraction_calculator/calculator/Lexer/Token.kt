package com.example.fraction_calculator.calculator.Lexer

sealed class Token {
    data class Number(val value: String): Token()

    data object Plus: Token()
    data object Minus: Token()
    data object Divide: Token()
    data object Multiply: Token()
}