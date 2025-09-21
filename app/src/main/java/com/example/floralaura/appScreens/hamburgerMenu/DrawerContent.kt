package com.example.floralaura.appScreens.hamburgerMenu

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.KeyboardArrowUp
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.ShoppingCart
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.floralaura.ui.theme.AppTheme
import com.example.floralaura.utils.FLORAL_HOME_DASHBOARD
import com.example.floralaura.utils.MY_CART_SCREEN
import com.example.floralaura.utils.OFFERS_AND_COUPONS
import com.example.floralaura.utils.WISHLIST_SCREEN

@Composable
fun DrawerContent(
    modifier: Modifier = Modifier,
    userName: String?,
    userImage: Int?, // pass drawable id if available, else null
    onDrawerClose: () -> Unit,
    onNavigationMenuClick: (menu: String) -> Unit
) {

    var isCategoriesSubMenuExpanded by remember { mutableStateOf(false) }

        Column(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(0.75f)
                .verticalScroll(rememberScrollState())
                .padding(AppTheme.dimens.dimen_16dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    // Profile Image
                    if (userImage != null) {
                        Image(
                            painter = painterResource(id = userImage),
                            contentDescription = "Profile Image",
                            modifier = Modifier
                                .size(AppTheme.dimens.dimen_80dp)
                                .clip(CircleShape)
                                .border(AppTheme.dimens.dimen_2dp, Color.Gray, CircleShape)
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Default.AccountCircle,
                            contentDescription = "Default Profile",
                            modifier = Modifier
                                .size(AppTheme.dimens.dimen_80dp)
                                .clip(CircleShape),
                            tint = Color.Gray
                        )
                    }

                    Spacer(modifier = Modifier.height(AppTheme.dimens.dimen_8dp))

                    // User Name
                    Text(
                        text = userName ?: "Guest User",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }



            HorizontalDivider(Modifier.padding(top = AppTheme.dimens.dimen_4dp),
                thickness = AppTheme.dimens.dimen_1dp,
                color = AppTheme.colors.color_gray)

            NavigationDrawerItem(
                icon = {
                    Icon(
                        imageVector = Icons.Rounded.Home,
                        contentDescription = "Home",
                        modifier = Modifier.size(AppTheme.dimens.dimen_27dp)
                    )
                },
                label = {
                    Text(
                        text = "Home",
                        fontSize = 17.sp,
                    )
                },
                selected = false,
                onClick = {
                    onNavigationMenuClick.invoke(FLORAL_HOME_DASHBOARD)
                    onDrawerClose.invoke()
                }
            )

            Spacer(modifier = Modifier.height(AppTheme.dimens.dimen_4dp))

            NavigationDrawerItem(
                /* icon = {
                     Icon(
                         imageVector = Icons.Rounded.AccountCircle,
                         contentDescription = "Products & Solutions",
                         modifier = Modifier.size(AppTheme.dimens.dimen_27dp)
                     )
                 },*/
                label = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Categories",
                            fontSize = 17.sp,
                            modifier = Modifier.weight(1f) // Pushes the arrow to the right
                        )
                        Icon(
                            imageVector = if (isCategoriesSubMenuExpanded) Icons.Rounded.KeyboardArrowUp else Icons.Rounded.KeyboardArrowDown,
                            contentDescription = "Expand Submenu"
                        )
                    }
                },
                selected = false,
                onClick = {
                    isCategoriesSubMenuExpanded = !isCategoriesSubMenuExpanded
                } // Toggle submenu visibility }
            )
            // Submenu Items (Only visible when `isSubMenuExpanded` is true)
            if (isCategoriesSubMenuExpanded) {
                Column(
                    modifier = Modifier.padding(start = AppTheme.dimens.dimen_32dp) // Indentation for submenu
                ) {
                    NavigationDrawerItem(
                        label = { Text("Bouquets") },
                        selected = false,
                        onClick = { /* Navigate to Profile */ }
                    )
                    NavigationDrawerItem(
                        label = { Text("Car Decorations") },
                        selected = false,
                        onClick = { /* Navigate to Settings */ }
                    )
                    NavigationDrawerItem(
                        label = { Text("Stage/Backdrop") },
                        selected = false,
                        onClick = { /* Navigate to Profile */ }
                    )
                    NavigationDrawerItem(
                        label = { Text("Event Packages") },
                        selected = false,
                        onClick = { /* Navigate to Settings */ }
                    )
                    NavigationDrawerItem(
                        label = { Text("Gifts & Add_ons") },
                        selected = false,
                        onClick = { /* Navigate to Profile */ }
                    )
                }
            }

            Spacer(modifier = Modifier.height(AppTheme.dimens.dimen_4dp))

            NavigationDrawerItem(
                icon = {
                    Icon(
                        imageVector = Icons.Rounded.Home,
                        contentDescription = "My Orders",
                        modifier = Modifier.size(AppTheme.dimens.dimen_27dp)
                    )
                },
                label = {
                    Text(
                        text = "My Orders",
                        fontSize = 17.sp,
                    )
                },
                selected = false,
                onClick = {
                    onNavigationMenuClick.invoke(FLORAL_HOME_DASHBOARD)
                    onDrawerClose.invoke()
                }
            )

            Spacer(modifier = Modifier.height(AppTheme.dimens.dimen_4dp))

            NavigationDrawerItem(
                icon = {
                    Icon(
                        imageVector = Icons.Rounded.ShoppingCart,
                        contentDescription = "Cart",
                        modifier = Modifier.size(AppTheme.dimens.dimen_27dp)
                    )
                },
                label = {
                    Text(
                        text = "Cart",
                        fontSize = 17.sp,
                    )
                },
                selected = false,
                onClick = {
                    onNavigationMenuClick.invoke(MY_CART_SCREEN)
                    onDrawerClose.invoke()
                }
            )

            Spacer(modifier = Modifier.height(AppTheme.dimens.dimen_4dp))

            NavigationDrawerItem(
                icon = {
                    Icon(
                        imageVector = Icons.Rounded.Home,
                        contentDescription = "offer and coupons",
                        modifier = Modifier.size(AppTheme.dimens.dimen_27dp)
                    )
                },
                label = {
                    Text(
                        text = "Offers & Coupons",
                        fontSize = 17.sp,
                    )
                },
                selected = false,
                onClick = {
                    onNavigationMenuClick.invoke(OFFERS_AND_COUPONS)
                    onDrawerClose.invoke()
                }
            )

            Spacer(modifier = Modifier.height(AppTheme.dimens.dimen_4dp))

            NavigationDrawerItem(
                icon = {
                    Icon(
                        imageVector = Icons.Rounded.Favorite,
                        contentDescription = "Wishlist",
                        modifier = Modifier.size(AppTheme.dimens.dimen_27dp)
                    )
                },
                label = {
                    Text(
                        text = "Wishlist",
                        fontSize = 17.sp,
                    )
                },
                selected = false,
                onClick = {
                    onNavigationMenuClick.invoke(WISHLIST_SCREEN)
                    onDrawerClose.invoke()
                }
            )

            Spacer(modifier = Modifier.height(AppTheme.dimens.dimen_4dp))

            NavigationDrawerItem(
                icon = {
                    Icon(
                        imageVector = Icons.Rounded.Build,
                        contentDescription = "support",
                        modifier = Modifier.size(AppTheme.dimens.dimen_27dp)
                    )
                },
                label = {
                    Text(
                        text = "Support",
                        fontSize = 17.sp,
                    )
                },
                selected = false,
                onClick = {
                    onNavigationMenuClick.invoke(FLORAL_HOME_DASHBOARD)
                    onDrawerClose.invoke()
                }
            )

            Spacer(modifier = Modifier.height(AppTheme.dimens.dimen_4dp))

            NavigationDrawerItem(
                icon = {
                    Icon(
                        imageVector = Icons.Rounded.Home,
                        contentDescription = "About us",
                        modifier = Modifier.size(AppTheme.dimens.dimen_27dp)
                    )
                },
                label = {
                    Text(
                        text = "About Us",
                        fontSize = 17.sp,
                    )
                },
                selected = false,
                onClick = {
                    onNavigationMenuClick.invoke(FLORAL_HOME_DASHBOARD)
                    onDrawerClose.invoke()
                }
            )

            Spacer(modifier = Modifier.height(AppTheme.dimens.dimen_4dp))

            NavigationDrawerItem(
                icon = {
                    Icon(
                        imageVector = Icons.Rounded.Settings,
                        contentDescription = "Settings",
                        modifier = Modifier.size(AppTheme.dimens.dimen_27dp)
                    )
                },
                label = {
                    Text(
                        text = "Settings",
                        fontSize = 17.sp,
                    )
                },
                selected = false,
                onClick = {
                    onNavigationMenuClick.invoke(FLORAL_HOME_DASHBOARD)
                    onDrawerClose.invoke()
                }
            )

            Spacer(modifier = Modifier.height(AppTheme.dimens.dimen_4dp))

            NavigationDrawerItem(
                icon = {
                    Icon(
                        imageVector = Icons.Rounded.Lock,
                        contentDescription = "Logout",
                        modifier = Modifier.size(AppTheme.dimens.dimen_27dp)
                    )
                },
                label = {
                    Text(
                        text = "Logout",
                        fontSize = 17.sp,
                    )
                },
                selected = false,
                onClick = {
                    onNavigationMenuClick.invoke(FLORAL_HOME_DASHBOARD)
                    onDrawerClose.invoke()
                }
            )

            Spacer(modifier = Modifier.height(AppTheme.dimens.dimen_4dp))


        }

}