package com.example.viewsplayground.gallery

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.viewsplayground.R
import com.example.viewsplayground.data.Flower

class GalleryAdapter(private val onClick: (Flower) -> Unit) :
    PagingDataAdapter<Flower, GalleryAdapter.FlowerViewHolder>(ItemDiffCallback()) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): FlowerViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.flower_grid, parent, false)
        return FlowerViewHolder(view, onClick)
    }

    override fun onBindViewHolder(
        holder: FlowerViewHolder,
        position: Int
    ) {
        holder.bind(getItem(position))
    }

    class FlowerViewHolder(itemView: View, val onClick: (Flower) -> Unit) :
        RecyclerView.ViewHolder(itemView) {
        private val imageView: ImageView = itemView.findViewById(R.id.flower_grid_image)
        private var curFlower: Flower? = null

        init {
            itemView.setOnClickListener { curFlower?.let { onClick(it) } }
        }

        fun bind(flower: Flower?) {
            curFlower = flower
            imageView.setImageResource(flower?.image ?: R.drawable.rose)
        }
    }

    class ItemDiffCallback : DiffUtil.ItemCallback<Flower>() {
        override fun areItemsTheSame(
            oldItem: Flower,
            newItem: Flower
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: Flower,
            newItem: Flower
        ): Boolean {
            return oldItem == newItem
        }
    }
}