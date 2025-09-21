package com.example.floralaura.appScreens.homeScreen.view

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.floralaura.ui.theme.AppTheme
import com.example.floralaura.utils.FLORAL_HOME_DASHBOARD
import com.example.floralaura.utils.MY_CART_SCREEN
import com.example.floralaura.utils.OFFERS_AND_COUPONS
import com.example.floralaura.utils.WISHLIST_SCREEN
import kotlinx.coroutines.delay

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeScreen(navController: NavController) {

    val context = LocalContext.current
    BackHandler {
        (context as? Activity)?.finish() // Exits the app
    }

    var isMenuExpanded by remember { mutableStateOf(false) }

    Scaffold(
        /*topBar = {
            TopBar(
                onOpenDrawer = { isMenuExpanded = true }
            )
        },*/
        floatingActionButton = {
            FloatingActionButton(
                onClick = { isMenuExpanded = true },
                containerColor = AppTheme.colors.color_indpro_blue
            ) {
                Icon(
                    Icons.Filled.Add,
                    contentDescription = "Add",
                    tint = AppTheme.colors.color_white
                )
            }
        },
        floatingActionButtonPosition = FabPosition.End
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = paddingValues.calculateStartPadding(LayoutDirection.Ltr),
                    end = paddingValues.calculateEndPadding(LayoutDirection.Ltr),
                    bottom = paddingValues.calculateBottomPadding()
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()) // Enable vertical scrolling
            ) {

                // ✅ Other Content Below Image Slider
                Text(
                    text = "Welcome to Floral Aura App",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier
                        .padding(top = AppTheme.dimens.dimen_8dp)
                )

            }
        }

    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(
    navController: NavController,
    onOpenDrawer: () -> Unit
) {
    val currentDestination = navController.currentBackStackEntryAsState()?.value?.destination?.route
    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = AppTheme.colors.color_indpro_blue/*.copy(0.6f)*/
        ),
        navigationIcon = {
            if (currentDestination == FLORAL_HOME_DASHBOARD) {
                //Show Drawer menu icon only on Home
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = null,
                    modifier = Modifier
                        .padding(
                            start = AppTheme.dimens.dimen_16dp,
                            end = AppTheme.dimens.dimen_8dp
                        )
                        .size(AppTheme.dimens.dimen_28dp)
                        .clickable {
                            onOpenDrawer()
                        },
                    tint = AppTheme.colors.color_white
                )
            } else {
                // Show back arrow if not on home screen
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    modifier = Modifier
                        .padding(
                            start = AppTheme.dimens.dimen_16dp,
                            end = AppTheme.dimens.dimen_8dp
                        )
                        .size(AppTheme.dimens.dimen_28dp)
                        .clickable {
                            navController.popBackStack()
                        },
                    tint = AppTheme.colors.color_white
                )
            }
        },
        title = {

            // Dynamic title based on screen
            val title = when (currentDestination) {
                FLORAL_HOME_DASHBOARD -> "Floral Aura"
                WISHLIST_SCREEN -> "Wishlist"
                OFFERS_AND_COUPONS -> "Offers & Coupons"
                MY_CART_SCREEN -> "My Cart"
                else -> "Floral Aura"
            }

            Text(text = title, color = AppTheme.colors.color_white)

        },
        actions = {
            Icon(
                imageVector = Icons.Default.Notifications,
                contentDescription = null,
                modifier = Modifier
                    .size(AppTheme.dimens.dimen_30dp),
                tint = AppTheme.colors.color_white
            )
            Icon(
                imageVector = Icons.Default.AccountCircle,
                contentDescription = null,
                modifier = Modifier
                    .padding(start = AppTheme.dimens.dimen_8dp, end = AppTheme.dimens.dimen_16dp)
                    .size(AppTheme.dimens.dimen_28dp),
                tint = AppTheme.colors.color_white
            )
        }
    )
}
