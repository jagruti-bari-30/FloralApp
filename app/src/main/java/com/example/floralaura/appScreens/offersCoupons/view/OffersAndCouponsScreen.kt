package com.example.floralaura.appScreens.offersCoupons.view

import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import kotlinx.coroutines.delay

@Composable
fun OffersAndCouponsScreen(navController: NavController) {

    val context = LocalContext.current

    /*Let’s build a working example of LaunchedEffect that you can run directly in Android Studio with Jetpack Compose.
    We’ll make a simple screen where:
    When the screen opens, LaunchedEffect shows a Toast after 2 seconds.
    This simulates a "Welcome message" or "Auto navigation delay"*/
    //LaunchedEffect runs when this Composable first enters composition
    LaunchedEffect(Unit) {
        delay(2000)
        Toast.makeText(context,"welcome to the offers",Toast.LENGTH_LONG).show()
    }

    //Without remember, the count would reset on recomposition.
    //With remember, the value is stored and survives recomposition.
    //'remember' keeps this state across recompositions
    var count by remember { mutableStateOf(0) }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Hello, Jetpack Compose!",
            style = MaterialTheme.typography.headlineMedium
        )

        Button(onClick = { count++ }) {
            Text("Clicked $count times")
        }
    }




}