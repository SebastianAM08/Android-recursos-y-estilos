package com.example.android3

import android.os.Bundle
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.android3.databinding.ActivityEj14Binding

class Ej14Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityEj14Binding.inflate(layoutInflater)
        setContentView(binding.root)
        title = "Ej 14: Encuesta interactiva"

        binding.btnEnviarEncuesta.setOnClickListener {
            val checkedId = binding.rgEncuesta.checkedRadioButtonId
            if (checkedId == -1) {
                Toast.makeText(this, "Por favor, selecciona una opción antes de enviar", Toast.LENGTH_SHORT).show()
            } else {
                val seleccion = findViewById<RadioButton>(checkedId).text.toString()
                Toast.makeText(this, "Opción seleccionada: $seleccion", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
