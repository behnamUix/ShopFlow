package com.behnamuix.shopflow.features.home.presentation.home

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.behnamuix.shopflow.R
import com.behnamuix.shopflow.core.navigation.CartRoute
import com.behnamuix.shopflow.core.navigation.CategoriesRoute
import com.behnamuix.shopflow.core.navigation.Navigator
import com.behnamuix.shopflow.core.navigation.ProductDetailRoute
import com.behnamuix.shopflow.core.ui.ShopFlowSearchBar
import com.behnamuix.shopflow.features.cart.presentation.CartViewModel
import com.behnamuix.shopflow.features.home.data.remote.dto.home.FakeCategories
import com.behnamuix.shopflow.features.home.domain.model.PhoneModel
import com.behnamuix.shopflow.features.home.domain.model.ProductModel
import com.behnamuix.shopflow.features.profile.presentation.ProfileViewModel
import com.behnamuix.shopflow.ui.theme.Bakh
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.roundToInt
import kotlin.random.Random
import androidx.compose.runtime.collectAsState

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),

    cartViewModel: CartViewModel = hiltViewModel(),
    nav: Navigator
) {
    val homeState by viewModel.homeState.collectAsStateWithLifecycle()
    val cartState by cartViewModel.state.collectAsStateWithLifecycle()
    var query by remember { mutableStateOf("") }
    val favoriteIds = remember { mutableStateListOf<Int>() }
    val addedToCartIds = remember(cartState.items) { cartState.items.map { it.id } }
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        if (homeState.products.isEmpty()) {
            viewModel.onAction(HomeContract.HomeAction.GetProducts)
        }
        if (homeState.phones.isEmpty()) {
            viewModel.onAction(HomeContract.HomeAction.GetPhones)
        }
    }

    val filteredProducts = remember(query, homeState.products) {
        if (query.isBlank()) homeState.products
        else homeState.products.filter { it.title.contains(query, ignoreCase = true) }
    }

    val filteredPhones = remember(query, homeState.phones) {
        if (query.isBlank()) homeState.phones
        else homeState.phones.filter { it.title.contains(query, ignoreCase = true) }
    }

    // Diverse Shuffled Product Lists for richer horizontal rows
    val bestsellingProducts = remember(homeState.products) {
        if (homeState.products.isEmpty()) emptyList()
        else homeState.products.shuffled(Random(101)).take(6)
    }

    val topRatedProducts = remember(homeState.products) {
        if (homeState.products.isEmpty()) emptyList()
        else homeState.products.filter { it.rating >= 4.0 }.shuffled(Random(202)).take(6)
    }

    val specialOffers = remember(homeState.products) {
        if (homeState.products.isEmpty()) emptyList()
        else homeState.products.shuffled(Random(303)).take(6)
    }

    val onProductClick: (Int, Boolean) -> Unit = { id, isPhone ->
        nav.navigate(ProductDetailRoute(productId = id, isPhone = isPhone))
    }

    Scaffold { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Toolbar
            item {
                CustomToolbar(

                    nav = nav,
                    cartCount = cartState.items.sumOf { it.quantity }
                )
            }

            // 2. Search Field
            item {
                Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                    StoreSearchField(
                        query = query,
                        onQueryChange = { query = it },
                        onFilterClick = {
                            Toast.makeText(context, "فیلتر پیشرفته به زودی...", Toast.LENGTH_SHORT).show()
                        }
                    )
                }
            }

            // 3. Error Banner (if any)
            if (homeState.errorMessage != null) {
                item {
                    ErrorBanner(
                        message = homeState.errorMessage ?: "خطا در دریافت اطلاعات",
                        onRetry = {
                            viewModel.onAction(HomeContract.HomeAction.GetProducts)
                            viewModel.onAction(HomeContract.HomeAction.GetPhones)
                        }
                    )
                }
            }

            // 4. Search Results View (If User Types a Query)
            if (query.isNotBlank()) {
                item {
                    SearchResultsSection(
                        query = query,
                        products = filteredProducts,
                        phones = filteredPhones,
                        favoriteIds = favoriteIds,
                        addedToCartIds = addedToCartIds,
                        onFavoriteClick = { id ->
                            if (favoriteIds.contains(id)) favoriteIds.remove(id) else favoriteIds.add(id)
                        },
                        onAddToCartClick = { id, name ->
                            val product = homeState.products.find { it.id == id }
                            val phone = homeState.phones.find { it.id == id }
                            if (product != null) {
                                viewModel.onAction(HomeContract.HomeAction.AddToCart(product))
                            } else if (phone != null) {
                                viewModel.onAction(HomeContract.HomeAction.AddPhoneToCart(phone))
                            }
                            Toast.makeText(context, "$name به سبد خرید اضافه شد", Toast.LENGTH_SHORT).show()
                        },
                        onProductClick = onProductClick
                    )
                }
            } else {
                // Main Home Sections

                // 5. Hero Banner Section
                item {
                    Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                        HeroSection()
                    }
                }

                // 6. Store Key Features Bar
                item {
                    StoreFeaturesSection()
                }

                // 7. Categories Section
                item {
                    CategoryMiniSection(nav = nav)
                }

                // 8. Amazing Deals (پیشنهاد شگفت‌انگیز)
                if (homeState.products.isNotEmpty()) {
                    item {
                        AmazingDealsSection(
                            products = homeState.products.take(6),
                            favoriteIds = favoriteIds,
                            addedToCartIds = addedToCartIds,
                            onFavoriteClick = { id ->
                                if (favoriteIds.contains(id)) favoriteIds.remove(id) else favoriteIds.add(id)
                            },
                            onAddToCartClick = { id, name ->
                                val product = homeState.products.find { it.id == id }
                                if (product != null) {
                                    viewModel.onAction(HomeContract.HomeAction.AddToCart(product))
                                    Toast.makeText(context, "$name به سبد خرید اضافه شد", Toast.LENGTH_SHORT).show()
                                }
                            },
                            onProductClick = { id -> onProductClick(id, false) }
                        )
                    }
                }

                // 9. Phone Section
                item {
                    if (homeState.isLoading && homeState.phones.isEmpty()) {
                        LoadingSection(title = "جدیدترین گوشی‌های تلفن")
                    } else {
                        PhoneSection(
                            title = "جدیدترین گوشی‌های تلفن 📱",
                            phones = homeState.phones,
                            favoriteIds = favoriteIds,
                            addedToCartIds = addedToCartIds,
                            onFavoriteClick = { id ->
                                if (favoriteIds.contains(id)) favoriteIds.remove(id) else favoriteIds.add(id)
                            },
                            onAddToCartClick = { id, name ->
                                val phone = homeState.phones.find { it.id == id }
                                if (phone != null) {
                                    viewModel.onAction(HomeContract.HomeAction.AddPhoneToCart(phone))
                                    Toast.makeText(context, "$name به سبد خرید اضافه شد", Toast.LENGTH_SHORT).show()
                                }
                            },
                            onProductClick = { id -> onProductClick(id, true) }
                        )
                    }
                }

                // 10. Bestselling Products Section
                if (bestsellingProducts.isNotEmpty()) {
                    item {
                        GenericProductSection(
                            title = "🔥 پرفروش‌ترین محصولات هفته",
                            products = bestsellingProducts,
                            favoriteIds = favoriteIds,
                            addedToCartIds = addedToCartIds,
                            onFavoriteClick = { id ->
                                if (favoriteIds.contains(id)) favoriteIds.remove(id) else favoriteIds.add(id)
                            },
                            onAddToCartClick = { id, name ->
                                val product = homeState.products.find { it.id == id }
                                if (product != null) {
                                    viewModel.onAction(HomeContract.HomeAction.AddToCart(product))
                                    Toast.makeText(context, "$name به سبد خرید اضافه شد", Toast.LENGTH_SHORT).show()
                                }
                            },
                            onProductClick = { id -> onProductClick(id, false) }
                        )
                    }
                }

                // 11. Promo Banners Grid
                item {
                    PromoBannersSection()
                }

                // 12. Top Rated Products Section
                if (topRatedProducts.isNotEmpty()) {
                    item {
                        GenericProductSection(
                            title = "⭐ محبوب‌ترین محصولات از دید خریداران",
                            products = topRatedProducts,
                            favoriteIds = favoriteIds,
                            addedToCartIds = addedToCartIds,
                            onFavoriteClick = { id ->
                                if (favoriteIds.contains(id)) favoriteIds.remove(id) else favoriteIds.add(id)
                            },
                            onAddToCartClick = { id, name ->
                                val product = homeState.products.find { it.id == id }
                                if (product != null) {
                                    viewModel.onAction(HomeContract.HomeAction.AddToCart(product))
                                    Toast.makeText(context, "$name به سبد خرید اضافه شد", Toast.LENGTH_SHORT).show()
                                }
                            },
                            onProductClick = { id -> onProductClick(id, false) }
                        )
                    }
                }

                // 13. Top Brands Section
                item {
                    TopBrandsSection()
                }

                // 14. Cosmetics & New Products Section
                item {
                    if (homeState.isLoading && homeState.products.isEmpty()) {
                        LoadingSection(title = "جدیدترین لوازم آرایشی و بهداشتی")
                    } else {
                        NewProductSection(
                            title = "جدیدترین لوازم آرایشی و بهداشتی 💄",
                            products = homeState.products,
                            favoriteIds = favoriteIds,
                            addedToCartIds = addedToCartIds,
                            onFavoriteClick = { id ->
                                if (favoriteIds.contains(id)) favoriteIds.remove(id) else favoriteIds.add(id)
                            },
                            onAddToCartClick = { id, name ->
                                val product = homeState.products.find { it.id == id }
                                if (product != null) {
                                    viewModel.onAction(HomeContract.HomeAction.AddToCart(product))
                                    Toast.makeText(context, "$name به سبد خرید اضافه شد", Toast.LENGTH_SHORT).show()
                                }
                            },
                            onProductClick = { id -> onProductClick(id, false) }
                        )
                    }
                }

                // 15. Special Offers Row
                if (specialOffers.isNotEmpty()) {
                    item {
                        GenericProductSection(
                            title = "🎁 پیشنهادهای ویژه و شگفت‌انگیز",
                            products = specialOffers,
                            favoriteIds = favoriteIds,
                            addedToCartIds = addedToCartIds,
                            onFavoriteClick = { id ->
                                if (favoriteIds.contains(id)) favoriteIds.remove(id) else favoriteIds.add(id)
                            },
                            onAddToCartClick = { id, name ->
                                val product = homeState.products.find { it.id == id }
                                if (product != null) {
                                    viewModel.onAction(HomeContract.HomeAction.AddToCart(product))
                                    Toast.makeText(context, "$name به سبد خرید اضافه شد", Toast.LENGTH_SHORT).show()
                                }
                            },
                            onProductClick = { id -> onProductClick(id, false) }
                        )
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// TOOLBAR
// -----------------------------------------------------------------------------
@Composable
fun CustomToolbar(
    profileViewModel: ProfileViewModel = hiltViewModel(),
    nav: Navigator,
    cartCount: Int
) {
    OutlinedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, Color(0xFF2C2C2E)),
        colors = CardDefaults.outlinedCardColors(
            containerColor = Color(0xFF1C1C1E)
        )
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
        ) {
            // Cart Icon with Badge
            IconButton(
                onClick = { nav.navigate(CartRoute) },
                modifier = Modifier.size(40.dp)
            ) {
                BadgedBox(
                    badge = {
                        if (cartCount > 0) {
                            Badge(
                                containerColor = Color(0xFFEF4444),
                                contentColor = Color.White
                            ) {
                                Text(
                                    text = cartCount.toString(),
                                    fontFamily = Bakh,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                ) {
                    Icon(
                        painter = painterResource(R.drawable.icon_cart),
                        contentDescription = "Cart",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            Spacer(Modifier.width(8.dp))

            // Notification Icon with Fixed Badge Positioning
            IconButton(
                onClick = { },
                modifier = Modifier.size(40.dp)
            ) {
                BadgedBox(
                    badge = {
                        Badge(
                            containerColor = Color(0xFFEF4444),
                            modifier = Modifier
                                .size(8.dp)
                                .offset(x = (-2).dp, y = 2.dp)
                        )
                    }
                ) {
                    Icon(
                        painter = painterResource(R.drawable.icon_notif),
                        contentDescription = "Notifications",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            Spacer(Modifier.weight(1f))

            // User Info Greeting
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "  سلام ${profileViewModel.state.collectAsState().value.inputName} عزیز 👋",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "خوش آمدید به شاپ‌فلو",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color(0xFF8E8E93)
                    )
                }

                // Avatar Circle
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                colors = listOf(Color(0xFFEF4444), Color(0xFF991B1B))
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(R.drawable.icon_user),
                        contentDescription = "Profile",
                        tint = Color.White,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// STORE FEATURES HIGHLIGHTS
// -----------------------------------------------------------------------------
@Composable
fun StoreFeaturesSection() {
    val features = remember {
        listOf(
            Triple(Icons.Default.LocalShipping, "تحویل اکسپرس", Color(0xFF3B82F6)),
            Triple(Icons.Default.VerifiedUser, "ضمانت اصالت", Color(0xFF10B981)),
            Triple(Icons.Default.Refresh, "۷ روز بازگشت", Color(0xFFF59E0B)),
            Triple(Icons.Default.Lock, "پرداخت امن", Color(0xFFEC4899))
        )
    }

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            features.forEach { (icon, title, color) ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(color.copy(alpha = 0.15f))
                            .border(1.dp, color.copy(alpha = 0.3f), RoundedCornerShape(14.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = title,
                            tint = color,
                            modifier = Modifier.size(22.dp)
                        )
                    }

                    Text(
                        text = title,
                        style = MaterialTheme.typography.labelSmall,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.LightGray,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// HERO SECTION
// -----------------------------------------------------------------------------
@Composable
fun HeroSection() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp),
        shape = RoundedCornerShape(22.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(R.drawable.banner2),
                contentDescription = "Special Offer Banner",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            // Dark Gradient Overlay
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color(0xF2000000)
                            )
                        )
                    )
            )

            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth(0.85f)
                        .align(Alignment.CenterEnd)
                        .padding(16.dp),
                    horizontalAlignment = Alignment.End,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedCard(
                        border = BorderStroke(1.dp, color = Color(0xFFEF4444)),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFEF4444).copy(alpha = 0.2f)),
                        shape = RoundedCornerShape(bottomEnd = 14.dp, topStart = 14.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 3.dp)
                        ) {
                            Text(
                                text = "تخفیف ویژه تا ۵۰٪",
                                color = Color.White,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Icon(
                                imageVector = Icons.Default.FlashOn,
                                contentDescription = null,
                                tint = Color(0xFFFFD700),
                                modifier = Modifier.size(14.dp)
                            )
                        }
                    }

                    Column(
                        horizontalAlignment = Alignment.End,
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(
                            text = "لوازم آرایشی و بهداشتی برند",
                            color = Color.White,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.ExtraBold,
                            textAlign = TextAlign.End,
                            maxLines = 1
                        )

                        Text(
                            text = "زیبایی، به سبک تو ✨",
                            color = Color(0xFFEF4444),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.End,
                            maxLines = 1
                        )
                    }

                    Text(
                        text = "مجموعه‌ای کامل از برترین برندها با گارانتی اصالت کالا",
                        color = Color(0xFFD1D5DB),
                        style = MaterialTheme.typography.labelSmall,
                        textAlign = TextAlign.End,
                        maxLines = 2
                    )

                    Button(
                        onClick = {},
                        modifier = Modifier.height(36.dp),
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFEF4444),
                            contentColor = Color.White
                        ),
                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "مشاهده محصولات",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.Default.ChevronLeft,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// CATEGORIES SECTION
// -----------------------------------------------------------------------------
@Composable
fun CategoryMiniSection(nav: Navigator) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "مشاهده همه",
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFFEF4444),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { nav.navigate(CategoriesRoute) }
            )
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = "دسته بندی ها",
                fontWeight = FontWeight.ExtraBold,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(horizontal = 16.dp)
            ) {
                items(FakeCategories.mainCategories) { category ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.clickable { nav.navigate(CategoriesRoute) }
                    ) {
                        Box(
                            modifier = Modifier
                                .size(68.dp)
                                .clip(RoundedCornerShape(18.dp))
                                .border(1.dp, Color(0xFF2C2C2E), RoundedCornerShape(18.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            AsyncImage(
                                model = category.image,
                                contentDescription = category.title,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.7f))
                                        )
                                    )
                            )
                        }

                        Spacer(Modifier.height(6.dp))

                        Text(
                            text = category.title,
                            style = MaterialTheme.typography.labelSmall,
                            fontSize = 11.sp,
                            color = Color.White,
                            fontWeight = FontWeight.Medium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// AMAZING DEALS SECTION (پیشنهاد شگفت‌انگیز با تایمر واقعی)
// -----------------------------------------------------------------------------
@Composable
fun AmazingDealsSection(
    products: List<ProductModel>,
    favoriteIds: List<Int>,
    addedToCartIds: List<Int>,
    onFavoriteClick: (Int) -> Unit,
    onAddToCartClick: (Int, String) -> Unit,
    onProductClick: (Int) -> Unit
) {
    var timeLeftSeconds by remember { mutableLongStateOf(16095L) } // 4h 28m 15s countdown
    LaunchedEffect(Unit) {
        while (timeLeftSeconds > 0) {
            kotlinx.coroutines.delay(1000L)
            timeLeftSeconds--
        }
    }

    val hours = (timeLeftSeconds / 3600) % 24
    val minutes = (timeLeftSeconds % 3600) / 60
    val seconds = timeLeftSeconds % 60
    val timerText = String.format(Locale.US, "%02d : %02d : %02d", hours, minutes, seconds)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(Color(0xFFE53935), Color(0xFF8E0000))
                    )
                )
                .padding(vertical = 16.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                // Header with Live Countdown Timer Badge
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Card(
                        shape = RoundedCornerShape(50),
                        colors = CardDefaults.cardColors(containerColor = Color.Black.copy(alpha = 0.4f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = timerText,
                                color = Color.White,
                                fontFamily = Bakh,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Icon(
                                imageVector = Icons.Default.FlashOn,
                                contentDescription = null,
                                tint = Color(0xFFFFD700),
                                modifier = Modifier.size(14.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.weight(1f))

                    Text(
                        text = "🔥 پیشنهاد شگفت‌انگیز",
                        fontWeight = FontWeight.ExtraBold,
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White
                    )
                }

                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        contentPadding = PaddingValues(horizontal = 16.dp)
                    ) {
                        items(products) { product ->
                            ProductItemCard(
                                item = product,
                                isFavorite = favoriteIds.contains(product.id),
                                isAddedToCart = addedToCartIds.contains(product.id),
                                onFavoriteClick = { onFavoriteClick(product.id) },
                                onAddToCartClick = { onAddToCartClick(product.id, product.title) },
                                onProductClick = { onProductClick(product.id) }
                            )
                        }
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// GENERIC PRODUCT SECTION
// -----------------------------------------------------------------------------
@Composable
fun GenericProductSection(
    title: String,
    products: List<ProductModel>,
    favoriteIds: List<Int>,
    addedToCartIds: List<Int>,
    onFavoriteClick: (Int) -> Unit,
    onAddToCartClick: (Int, String) -> Unit,
    onProductClick: (Int) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "مشاهده همه",
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFFEF4444),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { }
            )
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = title,
                fontWeight = FontWeight.ExtraBold,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(products) { product ->
                    ProductItemCard(
                        item = product,
                        isFavorite = favoriteIds.contains(product.id),
                        isAddedToCart = addedToCartIds.contains(product.id),
                        onFavoriteClick = { onFavoriteClick(product.id) },
                        onAddToCartClick = { onAddToCartClick(product.id, product.title) },
                        onProductClick = { onProductClick(product.id) }
                    )
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// PROMO BANNERS GRID
// -----------------------------------------------------------------------------
@Composable
fun PromoBannersSection() {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Banner 1
            Card(
                modifier = Modifier
                    .weight(1f)
                    .height(115.dp),
                shape = RoundedCornerShape(18.dp),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Image(
                        painter = painterResource(R.drawable.banner),
                        contentDescription = "Promo 1",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(Color.Transparent, Color.Black.copy(0.75f))
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(10.dp)
                    ) {
                        Text(
                            text = "لپ‌تاپ‌های گیمینگ",
                            color = Color.White,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "تخفیف تا ۳۰٪",
                            color = Color(0xFFFFD700),
                            style = MaterialTheme.typography.labelSmall,
                            fontSize = 10.sp
                        )
                    }
                }
            }

            // Banner 2
            Card(
                modifier = Modifier
                    .weight(1f)
                    .height(115.dp),
                shape = RoundedCornerShape(18.dp),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Image(
                        painter = painterResource(R.drawable.banner3),
                        contentDescription = "Promo 2",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(Color.Transparent, Color.Black.copy(0.75f))
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(10.dp)
                    ) {
                        Text(
                            text = "لوازم جانبی موبایل",
                            color = Color.White,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "ارسال رایگان",
                            color = Color(0xFF10B981),
                            style = MaterialTheme.typography.labelSmall,
                            fontSize = 10.sp
                        )
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// TOP BRANDS SECTION
// -----------------------------------------------------------------------------
@Composable
fun TopBrandsSection() {
    val brands = remember {
        listOf(
            "سامسونگ",
            "اپل",
            "شیائومی",
            "ایسوس",
            "اسنس",
            "سونی"
        )
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "برندهای برتر",
                fontWeight = FontWeight.ExtraBold,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Right
            )
        }

        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(horizontal = 16.dp)
            ) {
                items(brands) { brand ->
                    OutlinedCard(
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, Color(0xFF2C2C2E)),
                        colors = CardDefaults.outlinedCardColors(containerColor = Color(0xFF1C1C1E)),
                        modifier = Modifier.clickable { }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFFEF4444))
                            )
                            Text(
                                text = brand,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// PHONE SECTION
// -----------------------------------------------------------------------------
@Composable
fun PhoneSection(
    title: String,
    phones: List<PhoneModel>,
    favoriteIds: List<Int>,
    addedToCartIds: List<Int>,
    onFavoriteClick: (Int) -> Unit,
    onAddToCartClick: (Int, String) -> Unit,
    onProductClick: (Int) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "مشاهده همه",
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFFEF4444),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { }
            )
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = title,
                fontWeight = FontWeight.ExtraBold,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(phones) { phone ->
                    PhoneItemCard(
                        item = phone,
                        isFavorite = favoriteIds.contains(phone.id),
                        isAddedToCart = addedToCartIds.contains(phone.id),
                        onFavoriteClick = { onFavoriteClick(phone.id) },
                        onAddToCartClick = { onAddToCartClick(phone.id, phone.title) },
                        onProductClick = { onProductClick(phone.id) }
                    )
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// NEW PRODUCTS SECTION
// -----------------------------------------------------------------------------
@Composable
fun NewProductSection(
    title: String,
    products: List<ProductModel>,
    favoriteIds: List<Int>,
    addedToCartIds: List<Int>,
    onFavoriteClick: (Int) -> Unit,
    onAddToCartClick: (Int, String) -> Unit,
    onProductClick: (Int) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "مشاهده همه",
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFFEF4444),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { }
            )
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = title,
                fontWeight = FontWeight.ExtraBold,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(products) { product ->
                    ProductItemCard(
                        item = product,
                        isFavorite = favoriteIds.contains(product.id),
                        isAddedToCart = addedToCartIds.contains(product.id),
                        onFavoriteClick = { onFavoriteClick(product.id) },
                        onAddToCartClick = { onAddToCartClick(product.id, product.title) },
                        onProductClick = { onProductClick(product.id) }
                    )
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// SEARCH RESULTS VIEW
// -----------------------------------------------------------------------------
@Composable
fun SearchResultsSection(
    query: String,
    products: List<ProductModel>,
    phones: List<PhoneModel>,
    favoriteIds: List<Int>,
    addedToCartIds: List<Int>,
    onFavoriteClick: (Int) -> Unit,
    onAddToCartClick: (Int, String) -> Unit,
    onProductClick: (Int, Boolean) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "نتایج جستجو برای «$query» (${products.size + phones.size} کالا)",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Right
        )

        if (products.isEmpty() && phones.isEmpty()) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 24.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1E))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(text = "🔍", fontSize = 32.sp)
                    Text(
                        text = "محصولی یافت نشد",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "لطفاً کلمه دیگری را جستجو کنید.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.LightGray
                    )
                }
            }
        } else {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(products) { product ->
                        ProductItemCard(
                            item = product,
                            isFavorite = favoriteIds.contains(product.id),
                            isAddedToCart = addedToCartIds.contains(product.id),
                            onFavoriteClick = { onFavoriteClick(product.id) },
                            onAddToCartClick = { onAddToCartClick(product.id, product.title) },
                            onProductClick = { onProductClick(product.id, false) }
                        )
                    }
                    items(phones) { phone ->
                        PhoneItemCard(
                            item = phone,
                            isFavorite = favoriteIds.contains(phone.id),
                            isAddedToCart = addedToCartIds.contains(phone.id),
                            onFavoriteClick = { onFavoriteClick(phone.id) },
                            onAddToCartClick = { onAddToCartClick(phone.id, phone.title) },
                            onProductClick = { onProductClick(phone.id, true) }
                        )
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// PRODUCT ITEM CARD
// -----------------------------------------------------------------------------
@Composable
fun ProductItemCard(
    item: ProductModel,
    isFavorite: Boolean = false,
    isAddedToCart: Boolean = false,
    onFavoriteClick: () -> Unit = {},
    onAddToCartClick: () -> Unit = {},
    onProductClick: () -> Unit = {}
) {
    val priceInToman = (item.price * 269_000).toLong()
    val isAvailable = item.rating > 3.8

    OutlinedCard(
        modifier = Modifier
            .width(165.dp)
            .height(260.dp)
            .clickable { onProductClick() },
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, Color(0xFF2C2C2E)),
        colors = CardDefaults.outlinedCardColors(
            containerColor = Color(0xFF1C1C1E)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp)
        ) {
            // Top Bar: Favorite Button & Discount Badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onFavoriteClick,
                    modifier = Modifier.size(28.dp)
                ) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Favorite",
                        tint = if (isFavorite) Color(0xFFEF4444) else Color(0xFF8E8E93),
                        modifier = Modifier.size(18.dp)
                    )
                }

                if (item.discountPercentage > 0) {
                    Card(
                        shape = RoundedCornerShape(50.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFEF4444))
                    ) {
                        Text(
                            text = "${item.discountPercentage.roundToInt()}٪",
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontFamily = Bakh,
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp)
                        )
                    }
                }
            }

            // Product Image
            AsyncImage(
                model = item.thumbnail,
                contentDescription = item.title,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(95.dp)
                    .padding(vertical = 4.dp)
            )

            // Product Title
            Text(
                text = item.title,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Start,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.bodySmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(Modifier.height(4.dp))

            // Rating & Stock Status
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = Color(0xFFFFD700),
                        modifier = Modifier.size(12.dp)
                    )
                    Spacer(Modifier.width(2.dp))
                    Text(
                        text = "${item.rating}",
                        color = Color.LightGray,
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp)
                    )
                }

                Spacer(Modifier.weight(1f))

                Card(
                    shape = RoundedCornerShape(4.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isAvailable) Color(0xFF10B981).copy(0.15f) else Color(0xFFEF4444).copy(0.15f)
                    )
                ) {
                    Text(
                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp),
                        text = if (isAvailable) "موجود" else "ناموجود",
                        color = if (isAvailable) Color(0xFF10B981) else Color(0xFFEF4444),
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp)
                    )
                }
            }

            Spacer(Modifier.weight(1f))

            // Price and Add Button
            Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(horizontalAlignment = Alignment.Start) {
                    Text(
                        text = NumberFormat.getNumberInstance(Locale.US).format(priceInToman),
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontFamily = Bakh,
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                        maxLines = 1
                    )
                    Text(
                        text = "تومان",
                        color = Color(0xFF8E8E93),
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp)
                    )
                }

                Spacer(Modifier.weight(1f))

                OutlinedButton(
                    enabled = isAvailable,
                    onClick = onAddToCartClick,
                    modifier = Modifier.height(32.dp),
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = if (isAddedToCart) Color(0xFF10B981) else Color.Transparent
                    ),
                    border = BorderStroke(
                        1.dp,
                        if (isAddedToCart) Color(0xFF10B981) else Color(0xFFEF4444)
                    )
                ) {
                    if (isAddedToCart) {
                        Icon(
                            imageVector = Icons.Rounded.Check,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(14.dp)
                        )
                    } else {
                        Text(
                            text = "افزودن",
                            color = Color.White,
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        )
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// PHONE ITEM CARD
// -----------------------------------------------------------------------------
@Composable
fun PhoneItemCard(
    item: PhoneModel,
    isFavorite: Boolean = false,
    isAddedToCart: Boolean = false,
    onFavoriteClick: () -> Unit = {},
    onAddToCartClick: () -> Unit = {},
    onProductClick: () -> Unit = {}
) {
    val priceInToman = (item.price * 269_000).toLong()
    val isAvailable = item.rating > 3.8

    OutlinedCard(
        modifier = Modifier
            .width(165.dp)
            .height(260.dp)
            .clickable { onProductClick() },
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, Color(0xFF2C2C2E)),
        colors = CardDefaults.outlinedCardColors(
            containerColor = Color(0xFF1C1C1E)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp)
        ) {
            // Top Bar: Favorite & Discount
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onFavoriteClick,
                    modifier = Modifier.size(28.dp)
                ) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Favorite",
                        tint = if (isFavorite) Color(0xFFEF4444) else Color(0xFF8E8E93),
                        modifier = Modifier.size(18.dp)
                    )
                }

                if (item.discountPercentage > 0) {
                    Card(
                        shape = RoundedCornerShape(50.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFEF4444))
                    ) {
                        Text(
                            text = "${item.discountPercentage.roundToInt()}٪",
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontFamily = Bakh,
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp)
                        )
                    }
                }
            }

            // Image
            AsyncImage(
                model = item.thumbnail,
                contentDescription = item.title,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(95.dp)
                    .padding(vertical = 4.dp)
            )

            // Title
            Text(
                text = item.title,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Start,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.bodySmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(Modifier.height(4.dp))

            // Rating & Stock
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = Color(0xFFFFD700),
                        modifier = Modifier.size(12.dp)
                    )
                    Spacer(Modifier.width(2.dp))
                    Text(
                        text = "${item.rating}",
                        color = Color.LightGray,
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp)
                    )
                }

                Spacer(Modifier.weight(1f))

                Card(
                    shape = RoundedCornerShape(4.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isAvailable) Color(0xFF10B981).copy(0.15f) else Color(0xFFEF4444).copy(0.15f)
                    )
                ) {
                    Text(
                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp),
                        text = if (isAvailable) "موجود" else "ناموجود",
                        color = if (isAvailable) Color(0xFF10B981) else Color(0xFFEF4444),
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp)
                    )
                }
            }

            Spacer(Modifier.weight(1f))

            // Price and Add Button
            Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(horizontalAlignment = Alignment.Start) {
                    Text(
                        text = NumberFormat.getNumberInstance(Locale.US).format(priceInToman),
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontFamily = Bakh,
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                        maxLines = 1
                    )
                    Text(
                        text = "تومان",
                        color = Color(0xFF8E8E93),
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp)
                    )
                }

                Spacer(Modifier.weight(1f))

                OutlinedButton(
                    enabled = isAvailable,
                    onClick = onAddToCartClick,
                    modifier = Modifier.height(32.dp),
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = if (isAddedToCart) Color(0xFF10B981) else Color.Transparent
                    ),
                    border = BorderStroke(
                        1.dp,
                        if (isAddedToCart) Color(0xFF10B981) else Color(0xFFEF4444)
                    )
                ) {
                    if (isAddedToCart) {
                        Icon(
                            imageVector = Icons.Rounded.Check,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(14.dp)
                        )
                    } else {
                        Text(
                            text = "افزودن",
                            color = Color.White,
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        )
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// SEARCH FIELD & HELPER COMPONENTS (LOADING & ERROR)
// -----------------------------------------------------------------------------
@Composable
fun StoreSearchField(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    onFilterClick: () -> Unit = {}
) {
    ShopFlowSearchBar(
        query = query,
        onQueryChange = onQueryChange,
        modifier = modifier,
        onFilterClick = onFilterClick,
        onClear = { onQueryChange("") }
    )
}

@Composable
fun LoadingSection(title: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = title,
            fontWeight = FontWeight.ExtraBold,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Right
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0xFF1C1C1E)),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(color = Color(0xFFEF4444))
        }
    }
}

@Composable
fun ErrorBanner(message: String, onRetry: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFEF4444).copy(0.15f)),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, Color(0xFFEF4444).copy(0.4f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = onRetry,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEF4444)),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Text(text = "تلاش مجدد", fontSize = 11.sp, color = Color.White, fontWeight = FontWeight.Bold)
            }

            Text(
                text = message,
                color = Color.White,
                style = MaterialTheme.typography.bodySmall,
                textAlign = TextAlign.Right,
                modifier = Modifier.weight(1f).padding(start = 12.dp)
            )
        }
    }
}
