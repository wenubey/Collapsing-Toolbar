package com.wenubey.collapsingtoolbar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wenubey.collapsingtoolbar.ui.theme.CollapsingToolbarTheme
import kotlin.math.abs

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Enable edge-to-edge display
        enableEdgeToEdge()
        setContent {
            CollapsingToolbarTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CollapsingToolbarScreen()
                }
            }
        }
    }
}

@Composable
fun CollapsingToolbarScreen() {
    val expandedHeight = 280.dp
    val collapsedHeight = 64.dp
    val density = LocalDensity.current

    // Get status bar height
    val statusBarHeight = with(density) {
        WindowInsets.statusBars.getTop(this).toDp()
    }

    var scrollOffset by remember { mutableFloatStateOf(0f) }
    val maxOffset = with(density) { (expandedHeight - collapsedHeight).toPx() }

    val nestedScrollConnection = remember {
        object : NestedScrollConnection {
            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
                val delta = available.y
                val newOffset = (scrollOffset + delta).coerceIn(-maxOffset, 0f)
                scrollOffset = newOffset
                return Offset.Zero
            }
        }
    }

    // Calculate collapse progress (0f = expanded, 1f = collapsed)
    val collapseProgress = abs(scrollOffset) / maxOffset

    Box(
        modifier = Modifier
            .fillMaxSize()
            .nestedScroll(nestedScrollConnection)
    ) {
        // Content
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                top = expandedHeight + statusBarHeight
            )
        ) {
            items(30) { index ->
                ContentCard(index = index)
            }
        }

        // Collapsing Toolbar
        AnimatedToolbar(
            expandedHeight = expandedHeight,
            collapsedHeight = collapsedHeight,
            collapseProgress = collapseProgress,
            statusBarHeight = statusBarHeight
        )
    }
}

@Composable
fun AnimatedToolbar(
    modifier: Modifier = Modifier,
    expandedHeight: androidx.compose.ui.unit.Dp,
    collapsedHeight: androidx.compose.ui.unit.Dp,
    collapseProgress: Float,
    statusBarHeight: androidx.compose.ui.unit.Dp
) {
    // Animate toolbar height
    val toolbarHeight by animateDpAsState(
        targetValue = expandedHeight - (expandedHeight - collapsedHeight) * collapseProgress,
        animationSpec = tween(durationMillis = 300),
        label = "toolbar_height"
    )

    // Animate background color
    val backgroundColor by animateColorAsState(
        targetValue = if (collapseProgress > 0.5f)
            MaterialTheme.colorScheme.primary
        else
            MaterialTheme.colorScheme.primaryContainer,
        animationSpec = tween(durationMillis = 500),
        label = "background_color"
    )

    // Animate elevation
    val elevation by animateDpAsState(
        targetValue = if (collapseProgress > 0.3f) 8.dp else 0.dp,
        animationSpec = tween(durationMillis = 300),
        label = "elevation"
    )

    // Full toolbar container including status bar area
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(toolbarHeight + statusBarHeight)
            .shadow(elevation)
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        backgroundColor,
                        backgroundColor.copy(alpha = 0.95f)
                    )
                )
            )
    ) {
        // Content positioned below status bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = statusBarHeight)
                .height(toolbarHeight)
        ) {
            // Back button
            IconButton(
                onClick = { /* Handle back */ },
                modifier = Modifier
                    .padding(8.dp)
                    .align(Alignment.TopStart)
            ) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = if (collapseProgress > 0.5f) Color.White else MaterialTheme.colorScheme.onPrimaryContainer
                )
            }

            // Profile content with animations
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // Avatar - animates size and position
                val avatarSize by animateDpAsState(
                    targetValue = if (collapseProgress < 0.5f) 80.dp else 0.dp,
                    animationSpec = tween(durationMillis = 300),
                    label = "avatar_size"
                )

                if (avatarSize > 0.dp) {
                    Box(
                        modifier = Modifier
                            .size(avatarSize)
                            .clip(CircleShape)
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(
                                        MaterialTheme.colorScheme.secondary,
                                        MaterialTheme.colorScheme.tertiary
                                    )
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "W",
                            fontSize = (avatarSize.value / 3).sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                }

                // Title - changes position based on collapse state
                Text(
                    text = "Wenubey",
                    fontSize = if (collapseProgress < 0.5f) 24.sp else 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (collapseProgress > 0.5f) Color.White else MaterialTheme.colorScheme.onPrimaryContainer,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                // Subtitle - fades out when collapsing
                if (collapseProgress < 0.7f) {
                    Text(
                        text = "Android Developer • Compose Expert",
                        fontSize = 14.sp,
                        color = if (collapseProgress > 0.5f)
                            Color.White.copy(alpha = 1f - collapseProgress)
                        else
                            MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 1f - collapseProgress),
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun ContentCard(index: Int) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Placeholder icon
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                                MaterialTheme.colorScheme.secondary.copy(alpha = 0.1f)
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "${index + 1}",
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Item #${index + 1}",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp
                )
                Text(
                    text = "This is a sample content item demonstrating the collapsing toolbar effect",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}