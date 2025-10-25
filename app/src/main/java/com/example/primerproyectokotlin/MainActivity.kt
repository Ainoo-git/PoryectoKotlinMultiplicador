package com.example.primerproyectokotlin

import android.os.Bundle
import android.widget.EditText
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val num1 = findViewById<EditText>(R.id.textView2)
        val num2 = findViewById<EditText>(R.id.textView3)
        val resultado1 = findViewById<TextView>(R.id.ResultadoFinal)
        val botonMultiplicar = findViewById<Button>(R.id.multiplicador)

        botonMultiplicar.setOnClickListener {
            val n1 = num1.text.toString().toDoubleOrNull()
            val n2 = num2.text.toString().toDoubleOrNull()

            if (n1 != null && n2 != null) {
                resultado1.text = String.format("%.2f", n1 * n2)
            } else {
                resultado1.text = "Error"
                resultado1.setTextColor(getColor(R.color.ErrorColor))
            }
        }
    }
}
