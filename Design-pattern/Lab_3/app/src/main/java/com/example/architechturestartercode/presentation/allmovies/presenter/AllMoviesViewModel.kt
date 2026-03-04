package com.example.architechturestartercode.presentation.allmovies.presenter

import android.app.Application
import android.content.Context
import androidx.compose.runtime.mutableStateOf
import com.example.architechturestartercode.data.movie.MoviesRepository
import com.example.architechturestartercode.data.movie.datasource.remote.MoviesNetworkResponse
import com.example.architechturestartercode.data.movie.model.Movie
import androidx.compose.runtime.State
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class AllMoviesViewModel (val context: Application): AndroidViewModel(context){

    private val _isLoading = mutableStateOf<Boolean>(true)
    val isLoading: State<Boolean> get() = _isLoading
    private val _errorMsg = mutableStateOf<String>("")
    val errorMsg: State<String> get() = _errorMsg
    private val _moviesList = mutableStateOf<List<Movie>>(emptyList<Movie>())
    val moviesList: State<List<Movie>> get() = _moviesList

    private val moviesRepository = MoviesRepository(context)

     fun getAllMovies() {

       viewModelScope.launch {
           try {
               val movies: List<Movie> = moviesRepository.getAllMovies()
               _isLoading.value = false
               _moviesList.value = movies
           }catch (e: Exception) {
               _errorMsg.value = e.message ?: "Unknown error"
           } finally {
               _isLoading.value = false
           }
       }
    }

     fun addToFav(movie: Movie) {
        moviesRepository.insertMovieToFav(movie)
    }

//    override fun openMovieDetails(movie: Movie) {
//        allMoviesView.navigateToDetails(movie)
//    }
}

