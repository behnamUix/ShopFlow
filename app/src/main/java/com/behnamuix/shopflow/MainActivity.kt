package com.behnamuix.shopflow

import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.behnamuix.shopflow.core.navigation.CartRoute
import com.behnamuix.shopflow.core.navigation.CategoriesRoute
import com.behnamuix.shopflow.core.navigation.HomeRoute
import com.behnamuix.shopflow.core.navigation.Navigator
import com.behnamuix.shopflow.core.navigation.ProductDetailRoute
import com.behnamuix.shopflow.core.navigation.ProfileRoute
import com.behnamuix.shopflow.core.navigation.WishlistRoute
import com.behnamuix.shopflow.core.navigation.rememberNavigationState
import com.behnamuix.shopflow.core.navigation.ui.ShopFlowBottomNavigation
import com.behnamuix.shopflow.features.cart.presentation.CartScreen
import com.behnamuix.shopflow.features.categories.presentation.CategoriesScreen
import com.behnamuix.shopflow.features.home.presentation.home.HomeScreen
import com.behnamuix.shopflow.features.product_detail.presentation.ProductDetailScreen
import com.behnamuix.shopflow.features.profile.presentation.ProfileScreen
import com.behnamuix.shopflow.features.wishlist.presentation.WishlistScreen
import com.behnamuix.shopflow.ui.theme.ShopFlowTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT)
        )
        setContent {
            ShopFlowTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    val topLevelRoutes = remember<Set<NavKey>> {
        setOf(HomeRoute, CategoriesRoute, CartRoute, WishlistRoute, ProfileRoute)
    }

    val navigationState = rememberNavigationState(
        startRoute = HomeRoute,
        topLevelRoutes = topLevelRoutes,
    )

    val navigator = remember { Navigator(navigationState) }

    val entryProvider = entryProvider<NavKey> {
        entry<HomeRoute> {
            HomeScreen(nav=navigator)
        }
        entry<CategoriesRoute> {
            CategoriesScreen()
        }
        entry<CartRoute> {
            CartScreen()
        }
        entry<WishlistRoute> {
            WishlistScreen()
        }
        entry<ProfileRoute> {



            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                ProfileScreen()
            }
        }
        entry<ProductDetailRoute> { route ->
            ProductDetailScreen(
                productId = route.productId,
                isPhone = route.isPhone,
                nav = navigator
            )
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets(0.dp),
        bottomBar = {
            ShopFlowBottomNavigation(
                currentRoute = navigationState.topLevelRoute,
                onRouteSelected = { route ->
                    navigator.navigate(route)
                }
            )
        }
    ) { innerPadding ->
        NavDisplay(
            entries = navigationState.toDecoratedEntries(entryProvider),
            onBack = { navigator.goBack() },
            modifier = Modifier.padding(innerPadding)
        )
    }
}
