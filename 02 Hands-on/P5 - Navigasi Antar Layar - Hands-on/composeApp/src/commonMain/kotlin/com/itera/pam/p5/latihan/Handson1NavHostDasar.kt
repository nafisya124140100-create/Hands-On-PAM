package com.itera.pam.p5.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

// Hands-on 1: NavHost & NavController Dasar
@Composable
fun Handson1Screen() {
    val navController = rememberNavController()

    // JAWABAN TODO 1, 2, 3
    NavHost(navController = navController, startDestination = "home") {
        composable("home") { 
            HomeScreen(navController) 
        }
        composable("detail") { 
            DetailScreen(navController) 
        }
    }
}

@Composable
private fun HomeScreen(navController: NavHostController) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Home Screen")
        Button(onClick = {
            // JAWABAN TODO 4: Navigasi ke halaman detail
            navController.navigate("detail")
        }) {
            Text("Buka Detail")
        }
    }
}

@Composable
private fun DetailScreen(navController: NavHostController) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Detail Screen")
        Button(onClick = {
            // JAWABAN TODO 5: Kembali ke layar sebelumnya
            navController.popBackStack()
        }) {
            Text("< Kembali")
        }
    }
}