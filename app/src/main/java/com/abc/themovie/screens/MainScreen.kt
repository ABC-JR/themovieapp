package com.abc.themovie.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import com.abc.themovie.R
import com.abc.themovie.domain.model.triple
import com.abc.themovie.screens.movies.MovieScreen

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun MainScreen(){
    val navcontroller = rememberNavController()

    Scaffold(topBar = {
        topAppBar()
    } ,
        bottomBar = {
            bottomAppBar(navController = navcontroller)
        }


    ) {
        padding->

        NavHost(navController = navcontroller, startDestination = "moviescreen") {
            composable("moviescreen") {
                Box(modifier = Modifier.padding(padding)){
                    MovieScreen()
                }
            }
            composable("tvscreen") {

            }
        }
    }

}



@Composable
fun topAppBar(){

}




@SuppressLint("UnrememberedMutableState")
@Composable
fun bottomAppBar(navController: NavController){
    val list = listOf(
        triple("moviescreen" , "Movies" , R.drawable.baseline_movie_creation_24) ,
        triple("tvscreen" , "TV" , R.drawable.baseline_live_tv_24)
    )
    var selectedid by remember{mutableStateOf(0)}
    NavigationBar {
        list.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = selectedid == index
                ,
                onClick = {
                    selectedid = index
                    when (item.route) {
                        "moviescreen" -> navController.navigate("moviescreen")
                        "tvscreen" -> navController.navigate("tvscreen")

                    }
                },
                icon = {
                    Icon(painter = painterResource(item.picture) , "picture")
                },
                label = {
                    Text(text = item.Name)
                }

            )
        }
    }


}







