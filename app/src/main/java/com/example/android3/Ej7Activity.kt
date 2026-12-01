package com.example.android3

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.example.android3.databinding.ActivityEj7Binding

class Ej7Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityEj7Binding.inflate(layoutInflater)
        setContentView(binding.root)

        val items = (0..9).map { "Item $it" }
        binding.lvItems.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, items)
    }
}
