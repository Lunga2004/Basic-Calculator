package com.example.basic_calculator

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var number1: EditText
    lateinit var number2: EditText
    lateinit var result: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        number1 = findViewById(R.id.number1)
        number2 = findViewById(R.id.number2)
        result = findViewById(R.id.result)

        val add: Button = findViewById(R.id.btnAdd)
        val subtract: Button = findViewById(R.id.btnSubtract)
        val multiply: Button = findViewById(R.id.btnMultiply)
        val divide: Button = findViewById(R.id.btnDivide)

        add.setOnClickListener { calculate("+") }
        subtract.setOnClickListener { calculate("-") }
        multiply.setOnClickListener { calculate("*") }
        divide.setOnClickListener { calculate("/") }
    }

    private fun calculate(operator: String) {
        val num1 = number1.text.toString().toDoubleOrNull()
        val num2 = number2.text.toString().toDoubleOrNull()

        if (num1 == null || num2 == null) {
            result.text = "Please enter valid numbers"
            return
        }

        val answer = when(operator) {
            "+" -> num1 + num2
            "-" -> num1 - num2
            "*" -> num1 * num2
            "/" -> if (num2 != 0.0) num1 / num2 else "Cannot divide by zero"
            else -> 0
        }

        result.text = "Result: $answer"
    }
}