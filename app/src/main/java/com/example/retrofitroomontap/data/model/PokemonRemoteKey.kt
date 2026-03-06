package com.example.retrofitroomontap.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "remote_keys")
data class PokemonRemoteKey(
    @PrimaryKey val id: Int,
    val prevKey:String?,
    val nextKey:String?
)