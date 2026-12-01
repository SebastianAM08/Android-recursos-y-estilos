package com.example.android3

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.android3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnEj1.setOnClickListener { startActivity(Intent(this, Ej1Activity::class.java)) }
        binding.btnEj2.setOnClickListener { startActivity(Intent(this, Ej2Activity::class.java)) }
        binding.btnEj3.setOnClickListener { startActivity(Intent(this, Ej3Activity::class.java)) }
        binding.btnEj4.setOnClickListener { startActivity(Intent(this, Ej4Activity::class.java)) }
        binding.btnEj5.setOnClickListener { startActivity(Intent(this, Ej5Activity::class.java)) }
        binding.btnEj6.setOnClickListener { startActivity(Intent(this, Ej6Activity::class.java)) }
        binding.btnEj7.setOnClickListener { startActivity(Intent(this, Ej7Activity::class.java)) }
        binding.btnEj8.setOnClickListener { startActivity(Intent(this, Ej8Activity::class.java)) }
        binding.btnEj9.setOnClickListener { startActivity(Intent(this, Ej9Activity::class.java)) }
        binding.btnEj10.setOnClickListener { startActivity(Intent(this, Ej10Activity::class.java)) }
        binding.btnEj11.setOnClickListener { startActivity(Intent(this, Ej11Activity::class.java)) }
        binding.btnEj12.setOnClickListener { startActivity(Intent(this, Ej12Activity::class.java)) }
        binding.btnEj13.setOnClickListener { startActivity(Intent(this, Ej13Activity::class.java)) }
        binding.btnEj14.setOnClickListener { startActivity(Intent(this, Ej14Activity::class.java)) }
        binding.btnEj15.setOnClickListener { startActivity(Intent(this, Ej15Activity::class.java)) }
        binding.btnEj16.setOnClickListener { startActivity(Intent(this, Ej16Activity::class.java)) }
        binding.btnEj17.setOnClickListener { startActivity(Intent(this, Ej17Activity::class.java)) }
    }
}
