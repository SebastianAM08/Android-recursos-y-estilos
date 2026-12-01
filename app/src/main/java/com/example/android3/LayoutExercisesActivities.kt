package com.example.android3

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.android3.databinding.ActivityEj17Binding
import com.example.android3.databinding.ActivityEj1Binding
import com.example.android3.databinding.ActivityEj2Binding
import com.example.android3.databinding.ActivityEj3Binding
import com.example.android3.databinding.ActivityEj4Binding
import com.example.android3.databinding.ActivityEj5Binding
import com.example.android3.databinding.ActivityEj6Binding
import com.example.android3.databinding.ActivityEj8Binding
import com.example.android3.databinding.ActivityEj9Binding

class Ej1Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(ActivityEj1Binding.inflate(layoutInflater).root)
    }
}

class Ej2Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(ActivityEj2Binding.inflate(layoutInflater).root)
    }
}

class Ej3Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(ActivityEj3Binding.inflate(layoutInflater).root)
    }
}

class Ej4Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(ActivityEj4Binding.inflate(layoutInflater).root)
    }
}

class Ej5Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(ActivityEj5Binding.inflate(layoutInflater).root)
    }
}

class Ej6Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityEj6Binding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.btnSubmit.setOnClickListener {
            val selectedId = binding.rgMontanas.checkedRadioButtonId
            val msg = if (selectedId == binding.rb3.id) "Correcto: Mount Everest" else "Respuesta seleccionada"
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
        }
    }
}

class Ej8Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(ActivityEj8Binding.inflate(layoutInflater).root)
    }
}

class Ej9Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(ActivityEj9Binding.inflate(layoutInflater).root)
    }
}

class Ej17Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(ActivityEj17Binding.inflate(layoutInflater).root)
    }
}
