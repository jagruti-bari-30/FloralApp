package com.example.floralaura.appScreens.cart.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import com.example.floralaura.R
import com.example.floralaura.navigation.NavNestedScreens
import com.example.floralaura.ui.theme.AppTheme

@Composable
fun MyCartScreen(navController: NavController) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(AppTheme.dimens.dimen_16dp)
    ){
        /*Column(
            modifier = Modifier
                .padding(AppTheme.dimens.dimen_16dp),
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.cart_img), // Replace with your image
                contentDescription = "Flower Image",
                modifier = Modifier.size(AppTheme.dimens.dimen_100dp),
                contentScale = ContentScale.Crop
            )

            Text("Your cart is empty")
            Text("Let's fill it up, shall we?")
        }*/
        // Center content (cart image + texts)
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.align(Alignment.Center) // 👈 perfectly center inside screen
        ) {
            Image(
                painter = painterResource(id = R.drawable.cart_img),
                contentDescription = "Flower Image",
                modifier = Modifier.size(AppTheme.dimens.dimen_100dp),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(AppTheme.dimens.dimen_16dp))

            Text("Your cart is empty")
            Text("Let's fill it up, shall we?")
        }
        // Button at the bottom
        Button(
            onClick = {
                // navigate back to home or any screen
                navController.navigate(NavNestedScreens.Launch.Home.route)
            },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(AppTheme.dimens.dimen_16dp),
            colors = ButtonDefaults.buttonColors(AppTheme.colors.color_indpro_blue),
            shape = RoundedCornerShape(AppTheme.dimens.dimen_12dp)
        ) {
            Icon(
                imageVector = Icons.Default.ShoppingCart,
                contentDescription = "Cart",
                modifier = Modifier.size(AppTheme.dimens.dimen_20dp)
            )
            Spacer(modifier = Modifier.width(AppTheme.dimens.dimen_8dp))
            Text("Shop Now")
        }

    }

}