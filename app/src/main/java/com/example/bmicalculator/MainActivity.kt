package com.example.bmicalculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etHeight = findViewById<EditText>(R.id.etHeight)
        val etWeight = findViewById<EditText>(R.id.etWeight)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val tvResult = findViewById<TextView>(R.id.tvResult)
        val tvCategory = findViewById<TextView>(R.id.tvCategory)

        btnCalculate.setOnClickListener {
            val heightStr = etHeight.text.toString()
            val weightStr = etWeight.text.toString()

            if (validateInput(heightStr, weightStr)) {
                val height = heightStr.toFloat() / 100 // cm to meters
                val weight = weightStr.toFloat()

                val bmi = weight / (height * height)
                
                displayResult(bmi, tvResult, tvCategory)
            }
        }
    }

    private fun validateInput(height: String, weight: String): Boolean {
        return when {
            height.isEmpty() -> {
                Toast.makeText(this, "Please enter height", Toast.LENGTH_SHORT).show()
                false
            }
            weight.isEmpty() -> {
                Toast.makeText(this, "Please enter weight", Toast.LENGTH_SHORT).show()
                false
            }
            height.toFloatOrNull() == null || height.toFloat() <= 0 -> {
                Toast.makeText(this, "Please enter valid height", Toast.LENGTH_SHORT).show()
                false
            }
            weight.toFloatOrNull() == null || weight.toFloat() <= 0 -> {
                Toast.makeText(this, "Please enter valid weight", Toast.LENGTH_SHORT).show()
                false
            }
            else -> true
        }
    }

    private fun displayResult(bmi: Float, tvResult: TextView, tvCategory: TextView) {
        val resultText = String.format(Locale.getDefault(), "%.2f", bmi)
        tvResult.text = "BMI: $resultText"

        val category = when {
            bmi < 18.5 -> "Underweight"
            bmi in 18.5..24.99 -> "Normal"
            bmi in 25.0..29.99 -> "Overweight"
            else -> "Obese"
        }
        tvCategory.text = category
    }
}