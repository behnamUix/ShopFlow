package com.behnamuix.shopflow.core.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.outlined.Category
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation3.runtime.NavKey
import com.behnamuix.shopflow.R
import kotlinx.serialization.Serializable

sealed interface AppRoute : NavKey

@Serializable
data object HomeRoute : AppRoute

@Serializable
data object CategoriesRoute : AppRoute

@Serializable
data object CartRoute : AppRoute

@Serializable
data object WishlistRoute : AppRoute

@Serializable
data object ProfileRoute : AppRoute

@Serializable
data class ProductDetailRoute(val productId: Int, val isPhone: Boolean = false) : AppRoute

enum class BottomNavItem(
    val route: NavKey,
    val title: String,
    val selectedIcon: Int,
    val unselectedIcon: Int,
    val badgeCount: Int? = null,
) {
    HOME(
        route = HomeRoute,
        title = "خانه",
        selectedIcon = R.drawable.home_icon,
        unselectedIcon = R.drawable.home_icon
    ),
    CATEGORIES(
        route = CategoriesRoute,
        title = "دسته بندی",
        selectedIcon = R.drawable.icon_catgeory,
        unselectedIcon = R.drawable.icon_catgeory,
    ),
    CART(
        route = CartRoute,
        title = "سبد خرید",
        selectedIcon = R.drawable.icon_cart,
        unselectedIcon = R.drawable.icon_cart,
        badgeCount = 3,
    ),
    WISHLIST(
        route = WishlistRoute,
        title = "علاقه مندی",
        selectedIcon = R.drawable.favorite_icon,
        unselectedIcon = R.drawable.favorite_icon,
    ),
    PROFILE(
        route = ProfileRoute,
        title = "پروفایل",
        selectedIcon = R.drawable.icon_user,
        unselectedIcon = R.drawable.icon_user,
    )
}
