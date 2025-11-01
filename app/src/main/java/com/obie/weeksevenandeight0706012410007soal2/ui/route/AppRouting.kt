package com.obie.weeksevenandeight0706012410007soal2.ui.route

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.obie.weeksevenandeight0706012410007soal2.ui.view.DetailMenu
import com.obie.weeksevenandeight0706012410007soal2.ui.view.MainMenu
import com.obie.weeksevenandeight0706012410007soal2.ui.viewmodel.ArtistViewModel

enum class AppView(val title: String){
    MainMenu("Main Menu"),
    DetailMenu("Detail Menu")
}

@Composable
fun AppRoute(){
    val viewModel: ArtistViewModel = viewModel()
    val navController: NavHostController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppView.MainMenu.title
    ){
        composable(route = AppView.MainMenu.title){
            MainMenu(viewModel, navController)
        }

        composable(route = AppView.DetailMenu.title){
            DetailMenu(viewModel)
        }
    }
}