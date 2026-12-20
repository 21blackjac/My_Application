package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_calculator_host)

        val nombre1 = findViewById<EditText>(R.id.nombre1)
        val nombre2 = findViewById<EditText>(R.id.nombre2)
        val textResult = findViewById<TextView>(R.id.textResult)

        val btnMoins = findViewById<Button>(R.id.btnMoins)
        val btnMultiplier = findViewById<Button>(R.id.btnMultiplier)
        val btnDiviser = findViewById<Button>(R.id.btnDiviser)
        val btnAddition = findViewById<Button>(R.id.btnAddition)

        fun calculer(operation: String) {

            val n1 = nombre1.text.toString().toDoubleOrNull()
            val n2 = nombre2.text.toString().toDoubleOrNull()

            if (n1 == null || n2 == null) {
                val errorMsg = "Veuillez saisir deux nombres"
                textResult.text = errorMsg
                Toast.makeText(this, errorMsg, Toast.LENGTH_SHORT).show()
                return
            }

            val (resultat, errorMsg) = when (operation) {
                "+" -> Pair(n1 + n2, null)
                "-" -> Pair(n1 - n2, null)
                "*" -> Pair(n1 * n2, null)
                "/" -> {
                    if (n2 == 0.0) {
                        Pair(null, "Division par zéro impossible")
                    } else {
                        Pair(n1 / n2, null)
                    }
                }
                else -> Pair(0.0, null)
            }

            if (errorMsg != null) {
                textResult.text = errorMsg
                Toast.makeText(this, errorMsg, Toast.LENGTH_SHORT).show()
                return
            }

            val formatted = if (resultat != null && resultat % 1.0 == 0.0) {
                resultat.toLong().toString()
            } else {
                resultat.toString()
            }

            val displayMsg = "Résultat : $formatted"
            textResult.text = displayMsg
            Toast.makeText(this, displayMsg, Toast.LENGTH_LONG).show()
        }

        btnAddition.setOnClickListener {
            calculer("+")
        }

        btnMoins.setOnClickListener {
            calculer("-")
        }

        btnMultiplier.setOnClickListener {
            calculer("*")
        }

        btnDiviser.setOnClickListener {
            calculer("/")
        }

        PageNav.bind(this, PageNav.CALCULATOR)
    }
}
