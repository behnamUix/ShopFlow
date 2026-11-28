package com.behnamuix.shopflow.features.product_detail.presentation

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Autorenew
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Inventory
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.behnamuix.shopflow.core.navigation.Navigator
import com.behnamuix.shopflow.features.home.domain.model.ProductDimensions
import com.behnamuix.shopflow.features.home.domain.model.ProductReview
import com.behnamuix.shopflow.ui.theme.Bakh
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.roundToInt

private fun String.toPersianDigits(): String {
    return this.map { char ->
        when (char) {
            '0' -> '۰'
            '1' -> '۱'
            '2' -> '۲'
            '3' -> '۳'
            '4' -> '۴'
            '5' -> '۵'
            '6' -> '۶'
            '7' -> '۷'
            '8' -> '۸'
            '9' -> '۹'
            else -> char
        }
    }.joinToString("")
}

private fun Int.toPersianDigits(): String {
    return this.toString().toPersianDigits()
}

private fun Long.formatPricePersian(): String {
    return NumberFormat.getNumberInstance(Locale.US).format(this).toPersianDigits()
}

private fun Double.formatPersianDecimal(): String {
    return String.format(Locale.US, "%.2f", this).toPersianDigits()
}

private fun translateShipping(text: String): String {
    return when {
        text.contains("1-2", ignoreCase = true) -> "ارسال سریع در ۱ تا ۲ روز کاری"
        text.contains("3-5", ignoreCase = true) -> "ارسال در ۳ تا ۵ روز کاری"
        text.contains("Ships in", ignoreCase = true) -> text.replace("Ships in", "ارسال در ").toPersianDigits()
        text.isBlank() -> "ارسال در ۱ تا ۲ روز کاری"
        else -> text.toPersianDigits()
    }
}

private fun translateWarranty(text: String): String {
    return when {
        text.contains("3 months", ignoreCase = true) -> "گارانتی ۳ ماهه معتبر"
        text.contains("6 months", ignoreCase = true) -> "گارانتی ۶ ماهه معتبر"
        text.contains("1 year", ignoreCase = true) -> "گارانتی ۱ ساله شرکتی"
        text.contains("No warranty", ignoreCase = true) -> "بدون گارانتی"
        text.isBlank() -> "ضمانت سلامت اصالت"
        else -> text.toPersianDigits()
    }
}

private fun translateReturnPolicy(text: String): String {
    return when {
        text.contains("No return", ignoreCase = true) -> "بدون مهلت مرجوعی"
        text.contains("30 days", ignoreCase = true) -> "۳۰ روز مهلت بازگشت کالا"
        text.contains("7 days", ignoreCase = true) -> "۷ روز ضمانت بازگشت"
        text.isBlank() -> "ضمانت بازگشت کالا"
        else -> text.toPersianDigits()
    }
}

private fun translateAvailability(text: String): String {
    return when {
        text.contains("In Stock", ignoreCase = true) -> "موجود در انبار"
        text.contains("Low Stock", ignoreCase = true) -> "موجودی محدود"
        text.contains("Out of Stock", ignoreCase = true) -> "ناموجود"
        text.isBlank() -> "موجود"
        else -> text
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProductDetailScreen(
    productId: Int,
    isPhone: Boolean = false,
    nav: Navigator,
    viewModel: ProductDetailViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(productId, isPhone) {
        viewModel.onAction(ProductDetailContract.Action.LoadProduct(productId, isPhone))
    }

    val product = state.product
    val phone = state.phone

    val title = product?.title ?: phone?.title ?: "جزئیات محصول"
    val thumbnail = product?.thumbnail ?: phone?.thumbnail ?: ""
    val images = product?.images ?: phone?.images ?: listOf(thumbnail)
    val priceDouble = product?.price ?: phone?.price ?: 0.0
    val discount = product?.discountPercentage ?: phone?.discountPercentage ?: 0.0
    val rating = product?.rating ?: phone?.rating ?: 0.0
    val category = product?.category ?: phone?.category ?: "عمومی"
    val description = product?.description ?: phone?.description ?: "توضیحی ثبت نشده است."
    val brand = product?.brand ?: phone?.brand ?: "نامشخص"
    val stock = product?.stock ?: phone?.stock ?: 0
    val sku = product?.sku ?: phone?.sku ?: "نامشخص"
    val weight = product?.weight ?: phone?.weight ?: 0
    val warrantyInfo = product?.warrantyInformation ?: phone?.warrantyInformation ?: ""
    val shippingInfo = product?.shippingInformation ?: phone?.shippingInformation ?: ""
    val availabilityStatus = product?.availabilityStatus ?: phone?.availabilityStatus ?: ""
    val returnPolicy = product?.returnPolicy ?: phone?.returnPolicy ?: ""
    val minOrderQty = product?.minimumOrderQuantity ?: phone?.minimumOrderQuantity ?: 1
    val tags = product?.tags ?: phone?.tags ?: emptyList()
    val reviews = product?.reviews ?: emptyList()
    val dimensions = product?.dimensions

    val payablePriceInToman = (priceDouble * 269_000).toLong()
    val originalPriceInToman = if (discount > 0) {
        (payablePriceInToman / (1 - (discount / 100.0))).toLong()
    } else {
        payablePriceInToman
    }

    Scaffold(
        bottomBar = {
            if (!state.isLoading && state.errorMessage == null) {
                ProductDetailBottomBar(
                    payablePrice = payablePriceInToman,
                    originalPrice = originalPriceInToman,
                    discountPercentage = discount,
                    isAddedToCart = state.isAddedToCart,
                    onAddToCart = {
                        viewModel.onAction(ProductDetailContract.Action.AddToCart)
                        Toast.makeText(context, "محصول با موفقیت به سبد خرید اضافه شد", Toast.LENGTH_SHORT).show()
                    }
                )
            }
        }
    ) { innerPadding ->
        if (state.isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = Color(0xFFEF4444))
            }
        } else if (state.errorMessage != null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = state.errorMessage ?: "خطا در بارگذاری",
                    color = Color.White,
                    style = MaterialTheme.typography.bodyLarge,
                    fontFamily = Bakh
                )
            }
        } else {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentPadding = PaddingValues(bottom = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // 1. Top Bar
                    item {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(onClick = { nav.goBack() }) {
                                Icon(
                                    imageVector = Icons.Default.ArrowForward,
                                    contentDescription = "بازگشت",
                                    tint = Color.White
                                )
                            }

                            Text(
                                text = "اطلاعات و جزئیات محصول",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                fontFamily = Bakh,
                                color = Color.White
                            )

                            Row {
                                IconButton(onClick = {
                                    viewModel.onAction(ProductDetailContract.Action.ToggleFavorite)
                                }) {
                                    Icon(
                                        imageVector = if (state.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                        contentDescription = "Favorite",
                                        tint = if (state.isFavorite) Color(0xFFEF4444) else Color.White
                                    )
                                }
                                IconButton(onClick = {
                                    Toast.makeText(context, "لینک محصول کپی شد", Toast.LENGTH_SHORT).show()
                                }) {
                                    Icon(
                                        imageVector = Icons.Default.Share,
                                        contentDescription = "Share",
                                        tint = Color.White
                                    )
                                }
                            }
                        }
                    }

                    // 2. Main Image Card + Badges
                    item {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(270.dp)
                                .padding(horizontal = 16.dp),
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1E))
                        ) {
                            Box(modifier = Modifier.fillMaxSize()) {
                                val selectedImage = if (images.isNotEmpty() && state.selectedImageIndex < images.size) {
                                    images[state.selectedImageIndex]
                                } else thumbnail

                                AsyncImage(
                                    model = selectedImage,
                                    contentDescription = title,
                                    contentScale = ContentScale.Fit,
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(16.dp)
                                )

                                // Discount Badge (Top End)
                                if (discount > 0) {
                                    Card(
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(12.dp),
                                        shape = RoundedCornerShape(50),
                                        colors = CardDefaults.cardColors(containerColor = Color(0xFFEF4444))
                                    ) {
                                        Text(
                                            text = "با ${discount.formatPersianDecimal()}٪ تخفیف",
                                            color = Color.White,
                                            fontWeight = FontWeight.Bold,
                                            fontFamily = Bakh,
                                            fontSize = 11.sp,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }
                                }

                                // Availability Badge (Top Start)
                                Surface(
                                    modifier = Modifier
                                        .align(Alignment.TopStart)
                                        .padding(12.dp),
                                    shape = RoundedCornerShape(50),
                                    color = Color(0xFF10B981).copy(alpha = 0.15f)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(6.dp)
                                                .clip(CircleShape)
                                                .background(Color(0xFF10B981))
                                        )
                                        Text(
                                            text = "${translateAvailability(availabilityStatus)} (${stock.toPersianDigits()} عدد)",
                                            color = Color(0xFF10B981),
                                            fontWeight = FontWeight.Bold,
                                            fontFamily = Bakh,
                                            fontSize = 10.sp
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // 3. Thumbnails Strip
                    if (images.size > 1) {
                        item {
                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                contentPadding = PaddingValues(horizontal = 16.dp)
                            ) {
                                itemsIndexed(images) { index, imgUrl ->
                                    val isSelected = index == state.selectedImageIndex
                                    Box(
                                        modifier = Modifier
                                            .size(60.dp)
                                            .clip(RoundedCornerShape(12.dp))
                                            .border(
                                                width = if (isSelected) 2.dp else 1.dp,
                                                color = if (isSelected) Color(0xFFEF4444) else Color(0xFF2C2C2E),
                                                shape = RoundedCornerShape(12.dp)
                                            )
                                            .background(Color(0xFF1C1C1E))
                                            .clickable {
                                                viewModel.onAction(ProductDetailContract.Action.SelectImage(index))
                                            },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        AsyncImage(
                                            model = imgUrl,
                                            contentDescription = null,
                                            contentScale = ContentScale.Fit,
                                            modifier = Modifier
                                                .fillMaxSize()
                                                .padding(4.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // 4. Main Product Info Header
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            // Category & Brand Badges Row
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    color = Color(0xFF2C2C2E),
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text(
                                        text = "دسته: $category",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color.LightGray,
                                        fontFamily = Bakh,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }

                                Surface(
                                    color = Color(0xFF2C2C2E),
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text(
                                        text = "برند: $brand",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color.LightGray,
                                        fontFamily = Bakh,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }

                            // Title
                            Text(
                                text = title,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                fontFamily = Bakh,
                                color = Color.White
                            )

                            // Rating & Reviews Summary
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Star,
                                        contentDescription = null,
                                        tint = Color(0xFFFFD700),
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(Modifier.width(4.dp))
                                    Text(
                                        text = "${rating.formatPersianDecimal()} از ۵",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold,
                                        fontFamily = Bakh
                                    )
                                }

                                if (reviews.isNotEmpty()) {
                                    Text(
                                        text = "•",
                                        color = Color(0xFF8E8E93)
                                    )
                                    Text(
                                        text = "(${reviews.size.toPersianDigits()} دیدگاه ثبت شده)",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color(0xFF8E8E93),
                                        fontFamily = Bakh
                                    )
                                }
                            }

                            // Tags Chips Row
                            if (tags.isNotEmpty()) {
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp),
                                    modifier = Modifier.padding(top = 4.dp)
                                ) {
                                    tags.forEach { tag ->
                                        Surface(
                                            color = Color(0xFF1C1C1E),
                                            shape = RoundedCornerShape(50),
                                            border = BorderStroke(1.dp, Color(0xFF2C2C2E))
                                        ) {
                                            Text(
                                                text = "#$tag",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = Color(0xFF8E8E93),
                                                fontFamily = Bakh,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // 5. Trust & Guarantee Feature Grid (4 Cards)
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                TrustCard(
                                    icon = Icons.Default.LocalShipping,
                                    iconColor = Color(0xFF3B82F6),
                                    title = "ارسال سریع",
                                    subtitle = translateShipping(shippingInfo),
                                    modifier = Modifier.weight(1f)
                                )

                                TrustCard(
                                    icon = Icons.Default.VerifiedUser,
                                    iconColor = Color(0xFF10B981),
                                    title = "گارانتی",
                                    subtitle = translateWarranty(warrantyInfo),
                                    modifier = Modifier.weight(1f)
                                )
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                TrustCard(
                                    icon = Icons.Default.Autorenew,
                                    iconColor = Color(0xFFF59E0B),
                                    title = "سیاست مرجوعی",
                                    subtitle = translateReturnPolicy(returnPolicy),
                                    modifier = Modifier.weight(1f)
                                )

                                TrustCard(
                                    icon = Icons.Default.ShoppingCart,
                                    iconColor = Color(0xFFA855F7),
                                    title = "حداقل سفارش",
                                    subtitle = "${minOrderQty.toPersianDigits()} عدد",
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }

                    // 6. Technical Specifications Card (جدول مشخصات فنی)
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "مشخصات فنی و ابعاد",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                fontFamily = Bakh,
                                color = Color.White
                            )

                            OutlinedCard(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                border = BorderStroke(1.dp, Color(0xFF2C2C2E)),
                                colors = CardDefaults.outlinedCardColors(containerColor = Color(0xFF1C1C1E))
                            ) {
                                Column {
                                    SpecRow(label = "کد انبارداری (SKU)", value = sku)
                                    SpecRow(label = "برند سازنده", value = brand)
                                    SpecRow(label = "موجودی انبار", value = "${stock.toPersianDigits()} عدد")
                                    SpecRow(label = "وزن محصول", value = "${weight.toPersianDigits()} گرم")

                                    if (dimensions != null) {
                                        SpecRow(
                                            label = "ابعاد (عرض × ارتفاع × عمق)",
                                            value = "${dimensions.width.formatPersianDecimal()} × ${dimensions.height.formatPersianDecimal()} × ${dimensions.depth.formatPersianDecimal()} سانتی‌متر"
                                        )
                                    }

                                    SpecRow(
                                        label = "حداقل سفارش",
                                        value = "${minOrderQty.toPersianDigits()} عدد",
                                        isLast = true
                                    )
                                }
                            }
                        }
                    }

                    // 7. Product Description Section
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "توضیحات و نقد محصول",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                fontFamily = Bakh,
                                color = Color.White
                            )

                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1E))
                            ) {
                                Text(
                                    text = description,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontFamily = Bakh,
                                    color = Color(0xFFD1D5DB),
                                    lineHeight = 24.sp,
                                    modifier = Modifier.padding(16.dp)
                                )
                            }
                        }
                    }

                    // 8. User Reviews Section
                    if (reviews.isNotEmpty()) {
                        item {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(
                                    text = "نظرات کاربران (${reviews.size.toPersianDigits()})",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    fontFamily = Bakh,
                                    color = Color.White
                                )

                                reviews.forEach { review ->
                                    ReviewCard(review = review)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TrustCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconColor: Color,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    OutlinedCard(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, Color(0xFF2C2C2E)),
        colors = CardDefaults.outlinedCardColors(containerColor = Color(0xFF1C1C1E))
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(iconColor.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconColor,
                    modifier = Modifier.size(20.dp)
                )
            }

            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFF8E8E93),
                    fontFamily = Bakh
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    fontFamily = Bakh,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun SpecRow(
    label: String,
    value: String,
    isLast: Boolean = false
) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp, horizontal = 14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF8E8E93),
                fontFamily = Bakh
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                fontFamily = Bakh
            )
        }
        if (!isLast) {
            HorizontalDivider(color = Color(0xFF2C2C2E), thickness = 0.8.dp)
        }
    }
}

@Composable
fun ReviewCard(review: ProductReview) {
    OutlinedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, Color(0xFF2C2C2E)),
        colors = CardDefaults.outlinedCardColors(containerColor = Color(0xFF1C1C1E))
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF2C2C2E)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = null,
                            tint = Color.LightGray,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Text(
                        text = review.reviewerName,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        fontFamily = Bakh
                    )
                }

                // Rating Stars
                Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                    for (i in 1..5) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = if (i <= review.rating) Color(0xFFFFD700) else Color(0xFF3A3A3C),
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }
            }

            Text(
                text = review.comment,
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFFD1D5DB),
                fontFamily = Bakh
            )
        }
    }
}

@Composable
fun ProductDetailBottomBar(
    payablePrice: Long,
    originalPrice: Long,
    discountPercentage: Double,
    isAddedToCart: Boolean,
    onAddToCart: () -> Unit
) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1E)),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    if (discountPercentage > 0 && originalPrice > payablePrice) {
                        Text(
                            text = "${originalPrice.formatPricePersian()} تومان",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFF8E8E93),
                            fontFamily = Bakh,
                            textDecoration = TextDecoration.LineThrough
                        )
                    } else {
                        Text(
                            text = "قیمت محصول:",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFF8E8E93),
                            fontFamily = Bakh
                        )
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = payablePrice.formatPricePersian(),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            fontFamily = Bakh,
                            color = Color.White
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = "تومان",
                            style = MaterialTheme.typography.labelSmall,
                            fontFamily = Bakh,
                            color = Color(0xFF8E8E93)
                        )
                    }
                }

                Button(
                    onClick = onAddToCart,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isAddedToCart) Color(0xFF10B981) else Color(0xFFEF4444)
                    ),
                    modifier = Modifier.height(48.dp),
                    contentPadding = PaddingValues(horizontal = 20.dp)
                ) {
                    if (isAddedToCart) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(Icons.Rounded.Check, null, tint = Color.White, modifier = Modifier.size(18.dp))
                            Text(
                                text = "افزوده شد به سبد",
                                fontWeight = FontWeight.Bold,
                                fontFamily = Bakh,
                                color = Color.White,
                                fontSize = 13.sp
                            )
                        }
                    } else {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(Icons.Default.ShoppingCart, null, tint = Color.White, modifier = Modifier.size(18.dp))
                            Text(
                                text = "افزودن به سبد خرید",
                                fontWeight = FontWeight.Bold,
                                fontFamily = Bakh,
                                color = Color.White,
                                fontSize = 13.sp
                            )
                        }
                    }
                }
            }
        }
    }
}
