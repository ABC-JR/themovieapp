package com.abc.themovie.data.retrofit

import retrofit2.http.Query
import com.abc.themovie.data.models.movie
import retrofit2.http.GET


interface Api {
    @GET("discover/movie?include_adult=false&include_video=false&language=en-US&page=1&sort_by=popularity.desc")
    suspend fun gettingmovie(
        @Query("api_key") apiKey: String
    ): movie

}
