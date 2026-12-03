package com.example.fraction_calculator

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.fraction_calculator.databinding.ActivityMainBinding
import com.example.fraction_calculator.calculator.input.ExpressionBuilder

class MainActivity : AppCompatActivity() {
    private val expressionBuilder = ExpressionBuilder()
    private lateinit var binding: ActivityMainBinding
    fun getButtonSymbol(view: View): Char {
        return when (view.id) {
            R.id.buttonZero -> '0'
            R.id.buttonOne -> '1'
            R.id.buttonTwo -> '2'
            R.id.buttonThree -> '3'
            R.id.buttonFour -> '4'
            R.id.buttonFive -> '5'
            R.id.buttonSix -> '6'
            R.id.buttonSeven -> '7'
            R.id.buttonEight -> '8'
            R.id.buttonNine -> '9'
            R.id.buttonPlus -> '+'
            R.id.buttonMinus -> '-'
            R.id.buttonDivision -> '/'
            R.id.buttonMultiplication -> '*'
            else -> ' '
        }
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
            }
            val buttons = listOf(
                binding.buttonZero,
                binding.buttonOne,
                binding.buttonTwo,
                binding.buttonThree,
                binding.buttonFour,
                binding.buttonFive,
                binding.buttonSix,
                binding.buttonSeven,
                binding.buttonEight,
                binding.buttonNine,
                binding.buttonPlus,
                binding.buttonMinus,
                binding.buttonDivision,
                binding.buttonMultiplication,
                binding.buttonErazse,
                binding.buttonEqual

            )

            buttons.forEach{ button ->
                button.setOnClickListener {
                    if (button.id == R.id.buttonErazse){
                        binding.display.text = expressionBuilder.clear()
                    }
                    else if (button.id == R.id.buttonEqual){
                        binding.display.text = expressionBuilder.getExpression()
                    }
                    else {
                        binding.display.text = expressionBuilder.append(getButtonSymbol(button))
                    }
                }
            }

        }
}