package com.example.simplecalculator

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import com.example.simplecalculator.R

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNumber1 = findViewById<EditText>(R.id.etNumber1)
        val etNumber2 = findViewById<EditText>(R.id.etNumber2)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnSubtract = findViewById<Button>(R.id.btnSubtract)
        val btnMultiply = findViewById<Button>(R.id.btnMultiply)
        val btnDivide = findViewById<Button>(R.id.btnDivide)

        fun getNumbers(): Pair<Double, Double>? {
            val num1 = etNumber1.text.toString().toDoubleOrNull()
            val num2 = etNumber2.text.toString().toDoubleOrNull()
            if (num1 == null || num2 == null) {
                Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show()
                return null
            }
            return Pair(num1, num2)
        }

        btnAdd.setOnClickListener {
            getNumbers()?.let { (num1, num2) ->
                tvResult.text = "Result: ${num1 + num2}"
            }
        }

        btnSubtract.setOnClickListener {
            getNumbers()?.let { (num1, num2) ->
                tvResult.text = "Result: ${num1 - num2}"
            }
        }

        btnMultiply.setOnClickListener {
            getNumbers()?.let { (num1, num2) ->
                tvResult.text = "Result: ${num1 * num2}"
            }
        }

        btnDivide.setOnClickListener {
            getNumbers()?.let { (num1, num2) ->
                if (num2 != 0.0) {
                    tvResult.text = "Result: ${num1 / num2}"
                } else {
                    Toast.makeText(this, "Cannot divide by zero", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}