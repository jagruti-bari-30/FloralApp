package com.example.floralaura.appScreens.homeScreen.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.floralaura.R
import com.example.floralaura.navigation.NavNestedScreens
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavController) {
    LaunchedEffect(key1 = true) {
        delay(1000L)
        navController.navigate(route = NavNestedScreens.Launch.Home.route){
            popUpTo(NavNestedScreens.Launch.Splash.route) {
                inclusive = true
            }
        }
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Assuming you have a logo or an image for the flowers
            Image(
                painter = painterResource(id = R.drawable.full_splash_screen_img), // Replace with your image
                contentDescription = "Flower Image",
                modifier = Modifier.fillMaxSize(),
                //contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text("Floral Aura App")
            Text("Shop flowers & gifts")
        }
    }
}