package com.abc.themovie.screens.movies
import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Box

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage


@SuppressLint("StateFlowValueCalledInComposition")
@Composable
fun MovieScreen() {


    val movieviewmodel = hiltViewModel<MovieViewmodel>()
    var list = movieviewmodel.allmovie.value

    LazyColumn(modifier = Modifier
        .padding(5.dp)
        ) {
        item{
            Box(
                modifier =
            Modifier.fillMaxHeight(0.3f)
                .wrapContentWidth()){
                AsyncImage(
                    model = "https://image.tmdb.org/t/p/w500${list!!.results[0].poster_path}",
                    contentDescription = list!!.results[0].title,
                    modifier = Modifier
                        .fillMaxHeight()
                        .align(Alignment.Center)
                        .wrapContentWidth()
                )


                Text(list.results.get(0).title)


            }
        }
        val movies = list!!.results
        itemsIndexed(items = movies) { index , item ->
            AsyncImage(
                model = "https://image.tmdb.org/t/p/w500${list!!.results[index].poster_path}",
                contentDescription = list!!.results[0].title,
                modifier = Modifier
                    .fillMaxHeight()
                    .wrapContentWidth()
            )
            Text(text = item.title)
        }

    }

}


@Composable
fun firstmajor(){

}