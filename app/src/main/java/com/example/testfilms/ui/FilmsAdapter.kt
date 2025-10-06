package com.example.testfilms.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.testfilms.R
import com.example.testfilms.data.Film
import coil.load

class FilmsAdapter(
    private var items: List<Film> = emptyList(),
    private val onClick: (Film) -> Unit
) : RecyclerView.Adapter<FilmsAdapter.FilmVH>() {

    fun submitList(list: List<Film>) {
        items = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FilmVH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_film, parent, false)
        return FilmVH(v)
    }

    override fun onBindViewHolder(holder: FilmVH, position: Int) {
        val film = items.getOrNull(position) ?: return
        holder.bind(film)
        holder.itemView.setOnClickListener { onClick(film) }
    }

    override fun getItemCount(): Int = items.size

    class FilmVH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val iv: ImageView = itemView.findViewById(R.id.iv_poster)
        private val tv: TextView = itemView.findViewById(R.id.tv_title)

        fun bind(film: Film) {
            tv.text = film.localizedName ?: film.name ?: "Без названия"
            iv.load(film.imageUrl) {
                placeholder(R.drawable.ic_placeholder)
                error(R.drawable.ic_placeholder)
            }
        }
    }
}