package com.example.testfilms.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.testfilms.R
import com.example.testfilms.databinding.FragmentFilmsListBinding
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel
import androidx.navigation.fragment.findNavController
import androidx.core.os.bundleOf

class FilmsListFragment : Fragment() {
    private var _binding: FragmentFilmsListBinding? = null
    private val binding get() = _binding!!
    private val vm: FilmsViewModel by viewModel()
    private lateinit var genresAdapter: GenresAdapter
    private lateinit var filmsAdapter: FilmsAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentFilmsListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        genresAdapter = GenresAdapter(emptyList(), null) { genre -> vm.onGenreClicked(genre) }
        binding.rvGenres.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = genresAdapter
        }
        val span = resources.getInteger(R.integer.span_count_films)
        filmsAdapter = FilmsAdapter(emptyList()) { film ->
            val bundle = bundleOf("film" to film)
            try {
                findNavController().navigate(R.id.filmDetailFragment, bundle)
            } catch (e: Exception) {
                // игнорь ошибку с навигом
            }
        }
        binding.rvFilms.apply {
            layoutManager = GridLayoutManager(context, span)
            adapter = filmsAdapter
        }

        observeState()
    }
    private fun observeState() {
        viewLifecycleOwner.lifecycleScope.launch {
            vm.uiState.collectLatest { state ->
                binding.progress.visibility = if (state.isLoading) View.VISIBLE else View.GONE

                if (state.isLoading) {
                    binding.progress.visibility = View.VISIBLE
                    binding.rvGenres.visibility = View.GONE
                    binding.rvFilms.visibility = View.GONE
                    binding.tvGenresTitle.visibility = View.GONE
                    binding.tvFilmsTitle.visibility = View.GONE
                }
                else {
                    binding.progress.visibility = View.GONE
                    binding.rvGenres.visibility = View.VISIBLE
                    binding.rvFilms.visibility = View.VISIBLE
                    binding.tvGenresTitle.visibility = View.VISIBLE
                    binding.tvFilmsTitle.visibility = View.VISIBLE
                }
                genresAdapter.submitList(state.genres, state.selectedGenre)
                filmsAdapter.submitList(state.displayedFilms)
                state.error?.let { msg ->
                    showErrorSnackbar(msg) { vm.loadFilms() }
                }
            }
        }
    }
    //snackar с сообщением об ошибке
    private fun showErrorSnackbar(message: String, retry: () -> Unit) {
        val snackbar = Snackbar.make(binding.root, message, Snackbar.LENGTH_INDEFINITE)
        snackbar.setAction("Повторить") { retry() }
        snackbar.setBackgroundTint(resources.getColor(R.color.snackbar_bg))
        snackbar.setActionTextColor(resources.getColor(R.color.snackbar_action))
        snackbar.show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}