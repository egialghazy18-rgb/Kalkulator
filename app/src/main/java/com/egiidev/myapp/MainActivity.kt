package com.example.kalkulator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var editTextNumber1: EditText
    private lateinit var editTextNumber2: EditText
    private lateinit var textViewResult: TextView
    private lateinit var buttonAdd: Button
    private lateinit var buttonSubtract: Button
    private lateinit var buttonMultiply: Button
    private lateinit var buttonDivide: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editTextNumber1 = findViewById(R.id.editTextNumber1)
        editTextNumber2 = findViewById(R.id.editTextNumber2)
        textViewResult = findViewById(R.id.textViewResult)
        buttonAdd = findViewById(R.id.buttonAdd)
        buttonSubtract = findViewById(R.id.buttonSubtract)
        buttonMultiply = findViewById(R.id.buttonMultiply)
        buttonDivide = findViewById(R.id.buttonDivide)

        buttonAdd.setOnClickListener { performOperation { num1, num2 -> num1 + num2 } }
        buttonSubtract.setOnClickListener { performOperation { num1, num2 -> num1 - num2 } }
        buttonMultiply.setOnClickListener { performOperation { num1, num2 -> num1 * num2 } }
        buttonDivide.setOnClickListener { performOperation { num1, num2 -> if (num2 != 0.0) num1 / num2 else 0.0 } }
    }

    private fun performOperation(operation: (Double, Double) -> Double) {
        val number1 = editTextNumber1.text.toString().toDoubleOrNull()
        val number2 = editTextNumber2.text.toString().toDoubleOrNull()

        if (number1 != null && number2 != null) {
            val result = operation(number1, number2)
            textViewResult.text = "Result: $result"
        } else {
            textViewResult.text = "Invalid input"
        }
    }
}