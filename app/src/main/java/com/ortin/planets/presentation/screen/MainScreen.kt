package com.ortin.planets.presentation.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import coil3.compose.AsyncImage
import com.ortin.planets.R
import com.ortin.planets.presentation.components.CustomTopBar
import com.ortin.planets.presentation.components.clickableWithoutIndication
import com.ortin.planets.presentation.navigation.ScreenRoutes
import com.ortin.planets.presentation.viewModel.MainScreenViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun MainScreen(navController: NavController) {
    val viewModel: MainScreenViewModel = koinViewModel()
    val items = viewModel.apodFlow.collectAsLazyPagingItems()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        item {
            CustomTopBar(Modifier.padding(20.dp))
        }
        items(
            count = (items.itemCount + 1) / 2,
            key = { it }
        ) { rowIndex ->
            val firstIndex = rowIndex * 2
            val secondIndex = firstIndex + 1

            val firstItem = if (firstIndex < items.itemCount) items[firstIndex] else null
            val secondItem = if (secondIndex < items.itemCount) items[secondIndex] else null

            Row(
                modifier = Modifier.padding(bottom = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf(firstItem, secondItem).forEach { item ->
                    if (item != null) {
                        AsyncImage(
                            modifier = Modifier
                                .weight(1f)
                                .aspectRatio(1f)
                                .clip(RoundedCornerShape(8.dp))
                                .clickableWithoutIndication {
                                    navController.navigate(ScreenRoutes.DETAIL_SCREEN(
                                        title = item.title,
                                        explanation = item.explanation,
                                        url = item.url,
                                        date = item.date,
                                        mediaType = item.mediaType
                                    ))
                                },
                            model = item.url,
                            placeholder = painterResource(R.drawable.default_image),
                            error = painterResource(R.drawable.default_image),
                            contentDescription = "Image",
                            contentScale = ContentScale.Crop,
                        )
                    } else {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
        when {
            items.loadState.refresh is LoadState.Loading -> {
                item {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .size(200.dp)
                            .padding(20.dp)
                    )
                }
            }

            items.loadState.append is LoadState.Loading -> {
                item {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .size(200.dp)
                            .padding(16.dp)
                    )
                }
            }
            items.itemCount == 0 -> {
                item {
                    Text(
                        text = "Ошибка загрузки, приносим свои извенения. Попробуйте позже или проверьте ваше интернет соединение",
                        modifier = Modifier.padding(16.dp),
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis,
                        textAlign = TextAlign.Center,
                        style = TextStyle(
                            color = Color.Red,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Normal,
                            letterSpacing = 0.sp,
                        )
                    )
                }
            }
        }

        items.loadState.refresh.let { state ->
            if (state is LoadState.Error) {
                item {
                    Text(
                        text = "Ошибка загрузки, приносим свои извенения. Попробуйте позже или проверьте ваше интернет соединение",
                        modifier = Modifier.padding(16.dp),
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis,
                        textAlign = TextAlign.Center,
                        style = TextStyle(
                            color = Color.Red,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Normal,
                            letterSpacing = 0.sp,
                        )
                    )
                }
            }
        }
    }
}
