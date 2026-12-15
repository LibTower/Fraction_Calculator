import org.junit.Test
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows

import com.example.fraction_calculator.calculator.numbers.Fraction

class FractionTest {

    @Test
    fun createFractionWithNegativeDenominator() {
        val fraction = Fraction.create(2L, -4L)

        assertEquals(-2L, fraction.numerator)
        assertEquals(4L, fraction.denominator)
    }

    @Test
    fun createFractionWithTwoNegativeNumbers() {
        val fraction = Fraction.create(-2L, -4L)

        assertEquals(2L, fraction.numerator)
        assertEquals(4L, fraction.denominator)
    }

    @Test
    fun createFractionWithPositiveDenominator() {
        val fraction = Fraction.create(2L, 4L)

        assertEquals(2L, fraction.numerator)
        assertEquals(4L, fraction.denominator)
    }

    @Test
    fun createFractionWithZeroDenominator() {
        assertThrows(IllegalArgumentException::class.java) {
            Fraction.create(2L, 0L)
        }
    }
}