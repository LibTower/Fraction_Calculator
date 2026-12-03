package com.example.fraction_calculator.calculator.input

class ExpressionBuilder {
    private val restrictedSymbols = setOf('-', '+', '/', '*')
    private var expression = ""

    fun append(symbol: Char): String {
        if(symbol !in restrictedSymbols){
           expression+=symbol
        }
        else if (expression.lastOrNull() == null && symbol == '-'){
            expression+=symbol
        }
        else if(expression.lastOrNull() !in restrictedSymbols && expression.lastOrNull() != null){
                expression+=symbol
        }
        return expression

    }

    fun clear(): String{
        expression = ""
        return expression
    }

    fun getExpression():String{
        expression = "0"
        return expression
    }

}