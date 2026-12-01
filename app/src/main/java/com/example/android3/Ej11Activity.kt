package com.example.android3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.android3.databinding.ActivityEj11Binding

class Ej11Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityEj11Binding.inflate(layoutInflater)
        setContentView(binding.root)
        title = "Ej 11: CheckBox"

        binding.btnAlternar.setOnClickListener {
            binding.cbOpcion.isChecked = !binding.cbOpcion.isChecked
            binding.cbOpcion.text = if (binding.cbOpcion.isChecked) "Opción activada" else "Opción desactivada"
        }
    }
}
