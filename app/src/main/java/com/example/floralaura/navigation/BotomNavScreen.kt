package com.example.floralaura.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavScreen(val route: String, val title: String, val icon: ImageVector) {
    object Home : BottomNavScreen(NavNestedScreens.Launch.Home.route, "Home", Icons.Default.Home)
    object Wishlist : BottomNavScreen(NavNestedScreens.Launch.Wishlist.route, "Wishlist", Icons.Default.Favorite)
    object Offers : BottomNavScreen(NavNestedScreens.Launch.OffersCoupons.route, "Offers", Icons.Default.Home)
}