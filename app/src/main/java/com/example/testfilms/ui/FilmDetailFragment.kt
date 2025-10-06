package com.example.testfilms.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.testfilms.databinding.FragmentFilmDetailBinding
import com.example.testfilms.data.Film
import com.example.testfilms.R
import coil.load
import androidx.navigation.fragment.findNavController

class FilmDetailFragment : Fragment() {

    private var _binding: FragmentFilmDetailBinding? = null
    private val binding get() = _binding!!

    private var film: Film? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        @Suppress("DEPRECATION") // отключаю предупреждение, чтобы нормально работало
        film = arguments?.getParcelable("film")
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentFilmDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        film?.let { f ->
            requireActivity().title = f.localizedName ?: f.name ?: "Фильм"
            binding.ivCover.load(f.imageUrl) {
                placeholder(R.drawable.ic_placeholder)
                error(R.drawable.ic_placeholder)
            }
            binding.tvLocalized.text = f.localizedName ?: f.name ?: ""
            binding.tvGenresYear.text = "${(f.genres?.joinToString(", ") ?: "-")} , ${f.year ?: ""}"
            val ratingText = f.rating?.let { String.format("%.1f", it) } ?: "-"
            binding.tvRating.text = "$ratingText КиноПоиск"
            binding.tvDescription.text = f.description ?: "Описание отсутствует"
        } ?: run {
            // если аргументы пустые чтобы вернлуся назад
            findNavController().popBackStack()
        }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}