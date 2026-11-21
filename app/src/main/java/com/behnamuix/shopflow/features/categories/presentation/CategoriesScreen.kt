package com.behnamuix.shopflow.features.categories.presentation

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.behnamuix.shopflow.features.home.data.remote.dto.home.Category
import com.behnamuix.shopflow.features.home.data.remote.dto.home.FakeCategories
import com.behnamuix.shopflow.features.home.data.remote.dto.home.MainCategory

@Composable
fun CategoriesScreen() {

    var selectedCategory by remember {
        mutableIntStateOf(0)
    }

    val categories = FakeCategories.mainCategories
    Scaffold() {
        Box(Modifier.padding(it)){
            Column(Modifier.padding(16.dp)) {
                Text(
                    text = "دسته بندی",
                    Modifier.fillMaxWidth(),
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.End,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(600.dp)

                ) {

                    // زیر دسته‌ها
                    SubCategoriesSection(
                        categories = categories[selectedCategory].subCategories,
                        modifier = Modifier.weight(1f)
                    )
                    VerticalDivider(color = Color.LightGray, thickness = 0.5.dp)

                    // دسته‌های اصلی
                    MainCategoriesSection(
                        categories = categories,
                        selectedIndex = selectedCategory,
                        onCategorySelected = { selectedCategory = it }
                    )
                }
            }

        }
    }

}

@Composable
fun CategorySection(
    title: String,
    onCategoryClick: (Category) -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Column(
            Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = title,
                color = Color.White,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleMedium
            )

            CategoriesScreen()
        }
    }
}



@Composable
fun MainCategoriesSection(
    categories: List<MainCategory>,
    selectedIndex: Int,
    onCategorySelected: (Int) -> Unit
) {

    LazyColumn(
        modifier = Modifier
            .animateContentSize(tween(1000))
            .width(100.dp)
            .fillMaxHeight()

    ) {

        itemsIndexed(categories) { index, category ->

            val isSelected = selectedIndex == index

            Column(
                modifier = Modifier

                    .fillMaxWidth()

                    .clickable {
                        onCategorySelected(index)
                    }
                    .padding(vertical = 16.dp, horizontal = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Surface(
                    shape = RoundedCornerShape(4.dp)
                ) {
                    AsyncImage(
                        model = category.image,
                        contentDescription = category.title,
                        modifier = Modifier.size(42.dp),
                        contentScale = ContentScale.Crop
                    )

                }

                Spacer(Modifier.height(8.dp))

                Text(
                    text = category.title,
                    color = if (isSelected) Color.White
                    else Color.LightGray,
                    style = MaterialTheme.typography.labelSmall
                )
                Spacer(Modifier.height(8.dp))

                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .background(
                            (if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent),
                            shape = CircleShape
                        )
                )
            }
        }
    }


}

@Composable
fun SubCategoriesSection(
    categories: List<Category>,
    modifier: Modifier = Modifier
) {

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier
            .fillMaxHeight(),
        contentPadding = PaddingValues(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        items(categories) { category ->

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                AsyncImage(
                    model = category.image,
                    contentDescription = category.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1f)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )

                Spacer(Modifier.height(8.dp))

                Text(
                    text = category.title,
                    color = Color.White,
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }
    }
}