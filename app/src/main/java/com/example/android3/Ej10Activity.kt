package com.example.android3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.android3.databinding.ActivityEj10Binding

class Ej10Activity : AppCompatActivity() {
    private var contador = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityEj10Binding.inflate(layoutInflater)
        setContentView(binding.root)
        title = "Ej 10: Contador de clics"

        binding.btnContar.setOnClickListener {
            contador++
            binding.tvContador.text = "Clics: $contador"
        }
    }
}
