package com.example.retrofitroomontap.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.retrofitroomontap.data.model.Pokemon
import com.example.retrofitroomontap.data.model.PokemonEntity
import com.example.retrofitroomontap.data.repo.PokemonRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

@HiltViewModel
class PokemonViewmodel @Inject constructor(private val pokemonRepo: PokemonRepo) : ViewModel() {
    val pokemonFlow : Flow<PagingData<PokemonEntity>> =
        pokemonRepo.getPokemonStream().cachedIn(viewModelScope)
}