package com.example.retrofitroomontap.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.retrofitroomontap.data.dao.PokemonDao
import com.example.retrofitroomontap.data.dao.RemoteKeyDao
import com.example.retrofitroomontap.data.model.PokemonEntity
import com.example.retrofitroomontap.data.model.PokemonRemoteKey

@Database(entities = [PokemonEntity::class, PokemonRemoteKey::class], version = 1)
abstract class PokemonDatabase : RoomDatabase(){
    abstract fun pokemonDao(): PokemonDao
    abstract fun remoteKeyDao(): RemoteKeyDao
}