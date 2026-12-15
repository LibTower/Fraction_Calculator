package com.example.fraction_calculator.calculator.numbers
@ConsistentCopyVisibility
data class Fraction private constructor(
    val numerator: Long,
    val denominator: Long
) {
    init {
        require(denominator != 0L){
            "the denominator must not be equal to zero"
        }
    }
    companion object {
        fun create(numerator: Long, denominator: Long): Fraction {
            if (denominator < 0L) {
                return Fraction(-numerator, -denominator)
            }

            return Fraction(numerator, denominator)
        }
    }
}