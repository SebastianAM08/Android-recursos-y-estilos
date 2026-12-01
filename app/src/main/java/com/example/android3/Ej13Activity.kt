package com.example.android3

import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.android3.databinding.ActivityEj13Binding
import kotlin.random.Random

class Ej13Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityEj13Binding.inflate(layoutInflater)
        setContentView(binding.root)
        title = "Ej 13: Color de fondo"

        binding.btnRojo.setOnClickListener { binding.rootLayout.setBackgroundColor(Color.RED) }
        binding.btnVerde.setOnClickListener { binding.rootLayout.setBackgroundColor(Color.GREEN) }
        binding.btnAzul.setOnClickListener { binding.rootLayout.setBackgroundColor(Color.BLUE) }
        binding.btnAleatorio.setOnClickListener {
            val r = Random.nextInt(256)
            val g = Random.nextInt(256)
            val b = Random.nextInt(256)
            binding.rootLayout.setBackgroundColor(Color.rgb(r, g, b))
        }
    }
}
