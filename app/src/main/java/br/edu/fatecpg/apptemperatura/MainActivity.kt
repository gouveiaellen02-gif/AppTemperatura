package br.edu.fatecpg.apptemperatura

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Mapeamento dos componentes da tela
        val edtCelsius = findViewById<EditText>(R.id.edtCelsius)
        val btnConverter = findViewById<Button>(R.id.btnConverter)
        val txvResultado = findViewById<TextView>(R.id.txvResultado)

        // Configuração do clique no botão
        btnConverter.setOnClickListener {
            val textoCelsius = edtCelsius.text.toString()

            if (textoCelsius.isNotEmpty()) {
                val celsius = textoCelsius.toDouble()
                // Fórmula: F = (C * 9/5) + 32
                val fahrenheit = (celsius * 9 / 5) + 32

                txvResultado.text = String.format("Resultado: %.1f °F", fahrenheit)
            } else {
                Toast.makeText(this, "Digite uma temperatura em Celsius!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}