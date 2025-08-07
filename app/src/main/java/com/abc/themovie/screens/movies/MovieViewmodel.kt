package com.abc.themovie.screens.movies

import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.abc.themovie.data.models.movie
import com.abc.themovie.data.retrofit.Api
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Inject


@HiltViewModel
class MovieViewmodel @Inject constructor() :ViewModel() {
    private val _movies = MutableStateFlow<movie?>(null)
    var allmovie =_movies

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://api.themoviedb.org/3/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
    val apiservise =retrofit.create(Api::class.java)

    fun gettingAllMovie(){
        viewModelScope.launch {
            var response = apiservise.gettingmovie("1efbbe95cf84a2672d68b4dee74aa43c")
            _movies.value =response
        }
    }





}