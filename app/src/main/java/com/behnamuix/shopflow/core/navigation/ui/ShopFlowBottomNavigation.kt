package com.behnamuix.shopflow.core.navigation.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Badge
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavKey
import com.behnamuix.shopflow.core.navigation.BottomNavItem

private val DockBackground = Color(0xFF151515)
private val DockRed = Color(0xFFEF4444)
private val DockMuted = Color(0xFF777777)

@Composable
fun ShopFlowBottomNavigation(
    currentRoute: NavKey,
    onRouteSelected: (NavKey) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .offset(y = (-24).dp)
            .padding(horizontal = 24.dp, vertical = 12.dp)
            .shadow(
                elevation = 18.dp,
                shape = CircleShape,
                spotColor = DockRed.copy(alpha = 0.12f)
            )
            .background(
                DockBackground,
                CircleShape
            )
            .border(
                1.dp,
                Color.White.copy(alpha = 0.07f),
                CircleShape
            )
            .padding(horizontal = 12.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        BottomNavItem.entries.forEach { item ->

            DockItem(
                item = item,
                selected = currentRoute == item.route,
                onClick = {
                    onRouteSelected(item.route)
                },
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun DockItem(
    item: BottomNavItem,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bubbleSize by animateDpAsState(
        targetValue = if (selected) 48.dp else 44.dp,
        animationSpec = tween(1000),
        label = "bubbleSize"
    )

    val iconScale by animateFloatAsState(
        targetValue = if (selected) 1.15f else 1f,
          animationSpec = tween(1000),
        label = "iconScale"
    )

    Box(
        modifier = modifier
            .clickable(
                indication = null,
                interactionSource = MutableInteractionSource()
            ) {
                onClick()
            },
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Box(
                modifier = Modifier
                    .size(bubbleSize)
                    .scale(iconScale)
                    .shadow(
                        elevation = if (selected) 12.dp else 0.dp,
                        shape = CircleShape,
                        ambientColor = DockRed,
                        spotColor = DockRed
                    )
                    .background(
                        brush = if (selected) {
                            Brush.linearGradient(
                                colors = listOf(
                                    Color(0xFFFF6262),
                                    Color(0xFFEF4444),
                                    Color(0xFFCC2525)
                                )
                            )
                        } else {
                            Brush.linearGradient(
                                colors = listOf(
                                    DockBackground,
                                    DockBackground
                                )
                            )
                        },
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    painter = if (selected) {
                        painterResource( item.selectedIcon)
                    } else {
                        painterResource(item.unselectedIcon)
                    },
                    contentDescription = item.title,
                    tint = if (selected) Color.White else DockMuted,
                    modifier = Modifier.size(23.dp)
                )


            }

            AnimatedVisibility(
                visible = selected,
                enter = fadeIn() + scaleIn(initialScale = 0.8f),
                exit = fadeOut() + scaleOut(targetScale = 0.8f)
            ) {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Spacer(modifier = Modifier.size(5.dp))

                    Text(
                        text = item.title,
                        color = DockRed,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}