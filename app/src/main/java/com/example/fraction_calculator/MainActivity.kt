package com.example.fraction_calculator

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.fraction_calculator.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    fun onButtonClick(view: View): String {
        return when (view.id) {
            R.id.buttonZero -> "0"
            R.id.buttonOne -> "1"
            R.id.buttonTwo -> "2"
            R.id.buttonThree -> "3"
            R.id.buttonFour -> "4"
            R.id.buttonFive -> "5"
            R.id.buttonSix -> "6"
            R.id.buttonSeven -> "7"
            R.id.buttonEight -> "8"
            R.id.buttonNine -> "9"
            R.id.buttonPlus -> "+"
            R.id.buttonMinus -> "-"
            R.id.buttonDivision -> "/"
            R.id.buttonMultiplication -> "*"
            else -> ""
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
            val display = findViewById<TextView>(R.id.display)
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
                binding.buttonErazse

            )

            buttons.forEach{ button ->
                button.setOnClickListener {
                    if (button.id == R.id.buttonErazse){
                        display.text = ""
                    }
                    else {
                        display.text = display.text.toString() + onButtonClick(button)
                    }
                }
            }

        }
}