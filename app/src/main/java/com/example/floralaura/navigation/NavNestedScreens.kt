package com.example.floralaura.navigation

import com.example.floralaura.utils.APP_LAUNCH
import com.example.floralaura.utils.FLORAL_HOME_DASHBOARD
import com.example.floralaura.utils.MY_CART_SCREEN
import com.example.floralaura.utils.OFFERS_AND_COUPONS
import com.example.floralaura.utils.ROUTE_SPLASH_SCREEN
import com.example.floralaura.utils.WISHLIST_SCREEN


sealed class NavNestedScreens(val route: String) {

    object Launch : NavNestedScreens(APP_LAUNCH) {
        object Splash : NavNestedScreens(ROUTE_SPLASH_SCREEN)

        object Home : NavNestedScreens(FLORAL_HOME_DASHBOARD)

        object Wishlist : NavNestedScreens(WISHLIST_SCREEN)

        object OffersCoupons : NavNestedScreens(OFFERS_AND_COUPONS)

        object CartSreen : NavNestedScreens(MY_CART_SCREEN)
    }
}