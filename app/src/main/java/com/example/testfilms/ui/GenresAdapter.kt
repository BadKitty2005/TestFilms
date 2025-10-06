package com.example.testfilms.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.testfilms.R

class GenresAdapter(
    private var items: List<String> = emptyList(),
    private var selected: String? = null,
    private val onClick: (String) -> Unit
) : RecyclerView.Adapter<GenresAdapter.GenreVH>() {

    fun submitList(list: List<String>, sel: String?) {
        items = list
        selected = sel
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GenreVH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_genre, parent, false)
        return GenreVH(v)
    }

    override fun onBindViewHolder(holder: GenreVH, position: Int) {
        val genre = items[position]
        holder.bind(genre, genre == selected)
        holder.itemView.setOnClickListener { onClick(genre) }
    }

    override fun getItemCount(): Int = items.size

    class GenreVH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tv: TextView = itemView.findViewById(R.id.tv_genre)
        fun bind(text: String, selected: Boolean) {
            tv.text = text
            if (selected) {
                tv.setBackgroundResource(R.drawable.bg_genre_selected)
                tv.setTextColor(itemView.context.getColor(android.R.color.white))
            } else {
                tv.setBackgroundResource(R.drawable.bg_genre_unselected)
                tv.setTextColor(itemView.context.getColor(R.color.textPrimary))
            }
        }
    }
}