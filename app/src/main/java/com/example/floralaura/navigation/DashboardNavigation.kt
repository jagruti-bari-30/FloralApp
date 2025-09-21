package com.example.floralaura.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.floralaura.R
import com.example.floralaura.appScreens.cart.view.MyCartScreen
import com.example.floralaura.appScreens.hamburgerMenu.DrawerContent
import com.example.floralaura.appScreens.homeScreen.view.HomeScreen
import com.example.floralaura.appScreens.homeScreen.view.SplashScreen
import com.example.floralaura.appScreens.homeScreen.view.TopBar
import com.example.floralaura.appScreens.offersCoupons.view.OffersAndCouponsScreen
import com.example.floralaura.appScreens.wishlist.view.WishListSceen
import com.example.floralaura.utils.FLORAL_HOME_DASHBOARD
import com.example.floralaura.utils.IS_FROM_HAMBURGER
import com.example.floralaura.utils.MY_CART_SCREEN
import com.example.floralaura.utils.OFFERS_AND_COUPONS
import com.example.floralaura.utils.ROUTE_SPLASH_SCREEN
import com.example.floralaura.utils.WISHLIST_SCREEN
import kotlinx.coroutines.launch

@Composable
fun DashboardNavigation() {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val navHostController = rememberNavController()
    val navBackStackEntry by navHostController.currentBackStackEntryAsState()

    // State of bottomBar, set state to false, if current page route no require bottom bar
    val bottomBarState = rememberSaveable { (mutableStateOf(false)) }
    // State of topBar, set state to false, if current page route no require top bar
    val topBarState = rememberSaveable { (mutableStateOf(false)) }
    // State of nav drawer, set state to false, if current page route no require drawer
    val sideDrawerGestureState = rememberSaveable { (mutableStateOf(true)) }

    when(navBackStackEntry?.destination?.route){

        ROUTE_SPLASH_SCREEN -> {
            // Hide BottomBar and TopBar
            topBarState.value = false
            bottomBarState.value = false
            sideDrawerGestureState.value = false
        }

        FLORAL_HOME_DASHBOARD -> {
            // Hide BottomBar and TopBar
            topBarState.value = true
            bottomBarState.value = true
            sideDrawerGestureState.value = false
        }

        WISHLIST_SCREEN -> {
            // Hide BottomBar and TopBar
            topBarState.value = true
            bottomBarState.value = true
            sideDrawerGestureState.value = false
        }

        OFFERS_AND_COUPONS -> {
            // Hide BottomBar and TopBar
            topBarState.value = true
            bottomBarState.value = true
            sideDrawerGestureState.value = false
        }

        MY_CART_SCREEN -> {
            // Hide BottomBar and TopBar
            topBarState.value = true
            bottomBarState.value = true
            sideDrawerGestureState.value = false
        }

    }

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
              CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                  ModalDrawerSheet {
                      DrawerContent(
                          userName = "Jagruti Bari",   // 👉 replace with actual user name from ViewModel / DB
                          userImage = R.drawable.splash_screen_img, // 👉 or null for default
                          onDrawerClose = {
                              scope.launch {
                                  drawerState.close()
                              }
                          }
                      ){
                          navHostController.currentBackStackEntry?.savedStateHandle?.set(
                              IS_FROM_HAMBURGER, true
                          )

                          when(it){
                              FLORAL_HOME_DASHBOARD -> {
                                  navHostController.navigate(NavNestedScreens.Launch.Home.route)
                              }
                              WISHLIST_SCREEN -> {
                                  navHostController.navigate(NavNestedScreens.Launch.Wishlist.route)
                              }
                              OFFERS_AND_COUPONS -> {
                                  navHostController.navigate(NavNestedScreens.Launch.OffersCoupons.route)
                              }
                              MY_CART_SCREEN -> {
                                  navHostController.navigate(NavNestedScreens.Launch.CartSreen.route)
                              }
                              else -> {
                                  scope.launch {
                                      drawerState.close()
                                  }
                              }
                          }
                          scope.launch {
                              drawerState.close()
                          }
                      }
                  }
              }
            },
            content = {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                    Scaffold (
                        topBar = {
                            if (topBarState.value){
                                TopBar (
                                    navHostController,
                                    onOpenDrawer = {
                                        topBarState.value = topBarState.value
                                        scope.launch {
                                            drawerState.open()
                                        }
                                    }
                                )
                            }
                        },
                        bottomBar = {
                            val currentRoute = navHostController.currentBackStackEntryAsState().value?.destination?.route
                            // ✅ Show bottom bar only on these screens
                            if (currentRoute in listOf(
                                    NavNestedScreens.Launch.Home.route,
                                    NavNestedScreens.Launch.Wishlist.route,
                                    NavNestedScreens.Launch.OffersCoupons.route
                                )) {
                                BottomBar(navHostController)
                            }
                        },
                        content = { paddingValues ->
                            Box (
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(paddingValues)
                            ){
                                NavHost(
                                    navController =  navHostController,
                                    route = NavNestedScreens.Launch.route,
                                    startDestination = NavNestedScreens.Launch.Splash.route
                                ) {
                                    //Splash
                                    composable(route = NavNestedScreens.Launch.Splash.route) {
                                        SplashScreen(
                                            navController = navHostController,
                                        )
                                    }

                                    composable(route = NavNestedScreens.Launch.Home.route) {
                                        HomeScreen(
                                            navHostController
                                        )
                                    }

                                    composable(route = NavNestedScreens.Launch.Wishlist.route){
                                        WishListSceen(
                                            navHostController
                                        )
                                    }

                                    composable(route = NavNestedScreens.Launch.CartSreen.route){
                                        MyCartScreen(
                                            navHostController
                                        )
                                    }

                                    composable(route = NavNestedScreens.Launch.OffersCoupons.route){
                                        OffersAndCouponsScreen(
                                            navHostController
                                        )
                                    }
                                }
                            }
                        }
                    )
                }
            },
            gesturesEnabled = true
        )
    }
}