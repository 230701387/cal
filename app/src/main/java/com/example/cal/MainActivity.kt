package com.example.cal

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val number1 = findViewById<EditText>(R.id.number1)
        val number2 = findViewById<EditText>(R.id.number2)
        val resultText = findViewById<TextView>(R.id.resultText)

        val addBtn = findViewById<Button>(R.id.addBtn)
        val subBtn = findViewById<Button>(R.id.subBtn)
        val mulBtn = findViewById<Button>(R.id.mulBtn)
        val divBtn = findViewById<Button>(R.id.divBtn)

        addBtn.setOnClickListener {
            calculate(number1, number2, resultText, "+")
        }

        subBtn.setOnClickListener {
            calculate(number1, number2, resultText, "-")
        }

        mulBtn.setOnClickListener {
            calculate(number1, number2, resultText, "*")
        }

        divBtn.setOnClickListener {
            calculate(number1, number2, resultText, "/")
        }
    }

    private fun calculate(
        number1: EditText,
        number2: EditText,
        resultText: TextView,
        operator: String
    ) {
        val num1 = number1.text.toString().toDoubleOrNull()
        val num2 = number2.text.toString().toDoubleOrNull()

        if (num1 == null || num2 == null) {
            resultText.text = "Please enter valid numbers"
            return
        }

        val result = when (operator) {
            "+" -> num1 + num2
            "-" -> num1 - num2
            "*" -> num1 * num2
            "/" -> {
                if (num2 == 0.0) {
                    resultText.text = "Cannot divide by zero"
                    return
                }
                num1 / num2
            }
            else -> 0.0
        }

        resultText.text = "Result: $result"
    }
}