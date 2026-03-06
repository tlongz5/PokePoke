package com.example.retrofitroomontap.ui
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.retrofitroomontap.adapter.PokemonAdapter
import com.example.retrofitroomontap.databinding.FragmentPokemonBinding
import com.example.retrofitroomontap.viewmodel.PokemonViewmodel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch


@AndroidEntryPoint
class PokemonFragment : Fragment(){
    private val viewmodel: PokemonViewmodel by viewModels()
    private var _binding: FragmentPokemonBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentPokemonBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.rcvPokemon.adapter = PokemonAdapter(callback = {
            Log.d("Tag","chuyen trang")
        })
        binding.rcvPokemon.layoutManager = LinearLayoutManager(this.context)

        viewLifecycleOwner.lifecycleScope.launch {
            viewmodel.pokemonFlow.collectLatest { pagingData ->
                (binding.rcvPokemon.adapter as PokemonAdapter).submitData(pagingData)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}