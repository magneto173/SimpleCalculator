package com.example.simplecalculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etNum1: EditText
    private lateinit var etNum2: EditText
    private lateinit var tvResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etNum1 = findViewById(R.id.etNum1)
        etNum2 = findViewById(R.id.etNum2)
        tvResult = findViewById(R.id.tvResult)

        findViewById<Button>(R.id.btnAdd).setOnClickListener { calculate("+") }
        findViewById<Button>(R.id.btnSub).setOnClickListener { calculate("-") }
        findViewById<Button>(R.id.btnMul).setOnClickListener { calculate("*") }
        findViewById<Button>(R.id.btnDiv).setOnClickListener { calculate("/") }
    }

    private fun calculate(op: String) {
        val aText = etNum1.text.toString().trim()
        val bText = etNum2.text.toString().trim()

        if (aText.isEmpty() || bText.isEmpty()) {
            Toast.makeText(this, "Both numbers are required", Toast.LENGTH_SHORT).show()
            return
        }

        val a = aText.toDoubleOrNull()
        val b = bText.toDoubleOrNull()

        if (a == null || b == null) {
            Toast.makeText(this, "Enter valid numbers", Toast.LENGTH_SHORT).show()
            return
        }

        if (op == "/" && b == 0.0) {
            Toast.makeText(this, "Cannot divide by zero", Toast.LENGTH_SHORT).show()
            return
        }

        val result = when (op) {
            "+" -> a + b
            "-" -> a - b
            "*" -> a * b
            "/" -> a / b
            else -> 0.0
        }

        tvResult.text = "Result: %.2f".format(result)
    }
}