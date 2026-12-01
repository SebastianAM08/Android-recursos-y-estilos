package com.example.android3

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.example.android3.databinding.ActivityEj15Binding
import com.example.android3.databinding.ItemColorPageBinding

class Ej15Activity : AppCompatActivity() {

    private data class ColorPage(val titulo: String, val color: Int)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityEj15Binding.inflate(layoutInflater)
        setContentView(binding.root)
        title = "Ej 15: ViewPager2 vertical"

        val paginas = listOf(
            ColorPage("Página 1 - Azul", Color.parseColor("#1976D2")),
            ColorPage("Página 2 - Verde", Color.parseColor("#388E3C")),
            ColorPage("Página 3 - Naranja", Color.parseColor("#F57C00")),
            ColorPage("Página 4 - Morado", Color.parseColor("#7B1FA2"))
        )

        binding.viewPagerVertical.orientation = ViewPager2.ORIENTATION_VERTICAL
        binding.viewPagerVertical.adapter = object : RecyclerView.Adapter<ColorViewHolder>() {
            override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ColorViewHolder {
                val itemBinding = ItemColorPageBinding.inflate(LayoutInflater.from(parent.context), parent, false)
                return ColorViewHolder(itemBinding)
            }

            override fun onBindViewHolder(holder: ColorViewHolder, position: Int) {
                val page = paginas[position]
                holder.binding.pageContainer.setBackgroundColor(page.color)
                holder.binding.tvPageTitle.text = page.titulo
            }

            override fun getItemCount(): Int = paginas.size
        }
    }

    private class ColorViewHolder(val binding: ItemColorPageBinding) : RecyclerView.ViewHolder(binding.root)
}
