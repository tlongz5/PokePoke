package com.example.retrofitroomontap.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.retrofitroomontap.data.model.PokemonEntity
import com.example.retrofitroomontap.databinding.ItemPokemonBinding

class PokemonAdapter(private val callback: (PokemonEntity) -> Unit) : PagingDataAdapter<PokemonEntity, PokemonAdapter.ViewHolder>(DIFFUTIL) {
    class ViewHolder(val binding: ItemPokemonBinding): RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = ItemPokemonBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val item = getItem(position)
        if(item!=null){
            holder.binding.tvPokemonName.text = item.name
            Glide.with(holder.binding.root.context)
                .load(item.imgUrl)
                .circleCrop()
                .into(holder.binding.ivPokemon)
            holder.itemView.setOnClickListener {
                callback(item)
            }
        }
    }

    companion object{
        private val DIFFUTIL = object : DiffUtil.ItemCallback<PokemonEntity>(){
            override fun areItemsTheSame(
                oldItem: PokemonEntity,
                newItem: PokemonEntity
            ): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(
                oldItem: PokemonEntity,
                newItem: PokemonEntity
            ): Boolean {
                return oldItem == newItem
            }

        }
    }
}