package com.example.sct_ad_01_calculator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvResult: TextView

    private var firstNumber = 0.0
    private var operator = ""
    private var isNewNumber = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvResult = findViewById(R.id.tvResult)

        // Number buttons
        val numberButtons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        )

        for (id in numberButtons) {
            val button = findViewById<Button>(id)

            button.setOnClickListener {
                if (isNewNumber || tvResult.text.toString() == "Error") {
                    tvResult.text = button.text
                    isNewNumber = false
                } else {
                    tvResult.append(button.text)
                }
            }
        }

        // 00 Button
        findViewById<Button>(R.id.btn00).setOnClickListener {
            if (isNewNumber) {
                tvResult.text = "00"
                isNewNumber = false
            } else {
                tvResult.append("00")
            }
        }

        // Decimal
        findViewById<Button>(R.id.btnDot).setOnClickListener {
            if (isNewNumber) {
                tvResult.text = "0."
                isNewNumber = false
            } else if (!tvResult.text.toString().contains(".")) {
                tvResult.append(".")
            }
        }

        // AC
        findViewById<Button>(R.id.btnClear).setOnClickListener {
            tvResult.text = "0"
            firstNumber = 0.0
            operator = ""
            isNewNumber = true
        }

        // Delete
        findViewById<Button>(R.id.btnDelete).setOnClickListener {
            val text = tvResult.text.toString()

            if (text.length > 1 && text != "Error") {
                tvResult.text = text.dropLast(1)
            } else {
                tvResult.text = "0"
                isNewNumber = true
            }
        }

        // Percentage
        findViewById<Button>(R.id.btnPercent).setOnClickListener {
            if (tvResult.text.toString() != "Error") {
                val value = tvResult.text.toString().toDouble()
                val result = value / 100

                tvResult.text =
                    if (result % 1 == 0.0)
                        result.toInt().toString()
                    else
                        result.toString()

                isNewNumber = true
            }
        }

        // Operators
        findViewById<Button>(R.id.btnPlus).setOnClickListener {
            saveOperator("+")
        }

        findViewById<Button>(R.id.btnMinus).setOnClickListener {
            saveOperator("-")
        }

        findViewById<Button>(R.id.btnMultiply).setOnClickListener {
            saveOperator("*")
        }

        findViewById<Button>(R.id.btnDivide).setOnClickListener {
            saveOperator("/")
        }

        // Equal
        findViewById<Button>(R.id.btnEqual).setOnClickListener {

            if (operator.isEmpty()) return@setOnClickListener

            val secondNumber = tvResult.text.toString().toDouble()

            val result = when (operator) {

                "+" -> firstNumber + secondNumber

                "-" -> firstNumber - secondNumber

                "*" -> firstNumber * secondNumber

                "/" -> {
                    if (secondNumber == 0.0) {
                        tvResult.text = "Error"
                        isNewNumber = true
                        return@setOnClickListener
                    } else {
                        firstNumber / secondNumber
                    }
                }

                else -> secondNumber
            }

            tvResult.text =
                if (result % 1 == 0.0)
                    result.toInt().toString()
                else
                    result.toString()

            isNewNumber = true
            operator = ""
        }
    }

    private fun saveOperator(op: String) {

        if (tvResult.text.toString() == "Error")
            return

        firstNumber = tvResult.text.toString().toDouble()
        operator = op
        isNewNumber = true
    }
}