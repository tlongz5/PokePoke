package com.example.retrofitroomontap.utils

import com.example.retrofitroomontap.data.model.Pokemon
import com.example.retrofitroomontap.data.model.PokemonEntity

fun Pokemon.toEntity(): PokemonEntity{
    val id = this.url.trimEnd('/').split('/').last().toInt()
    val imgUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/$id.png"
    return PokemonEntity(id,this.name,imgUrl)
}