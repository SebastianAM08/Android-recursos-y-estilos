package com.example.android3

import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import com.example.android3.databinding.ActivityEj16Binding
import com.example.android3.databinding.ItemImagePageBinding

class Ej16Activity : AppCompatActivity() {

    private data class ImagenSlide(val titulo: String, val drawableRes: Int)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityEj16Binding.inflate(layoutInflater)
        setContentView(binding.root)
        title = "Ej 16: ViewPager2 Imágenes"

        val slides = listOf(
            ImagenSlide("Imagen 1: Montañas y Sol", R.drawable.img_slide_1),
            ImagenSlide("Imagen 2: Atardecer", R.drawable.img_slide_2),
            ImagenSlide("Imagen 3: Pirámide", R.drawable.img_slide_3)
        )

        binding.viewPagerImagenes.adapter = object : RecyclerView.Adapter<ImageViewHolder>() {
            override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ImageViewHolder {
                val itemBinding = ItemImagePageBinding.inflate(LayoutInflater.from(parent.context), parent, false)
                return ImageViewHolder(itemBinding)
            }

            override fun onBindViewHolder(holder: ImageViewHolder, position: Int) {
                val slide = slides[position]
                holder.binding.ivSlide.setImageResource(slide.drawableRes)
                holder.binding.tvSlideCaption.text = slide.titulo
            }

            override fun getItemCount(): Int = slides.size
        }
    }

    private class ImageViewHolder(val binding: ItemImagePageBinding) : RecyclerView.ViewHolder(binding.root)
}
