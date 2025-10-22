package com.ortin.planets.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil3.compose.AsyncImage
import com.ortin.planets.R
import com.ortin.planets.domain.models.ApodItemModel
import com.ortin.planets.presentation.navigation.ScreenRoutes

@Composable
fun DetailScreen(item: ApodItemModel?, navController: NavController) {

    LazyColumn(
        modifier = Modifier
            .padding(20.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        item {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .fillMaxWidth()
                    .height(64.dp)
                    .background(
                        color = Color.Black,
                        shape = RoundedCornerShape(20.dp)
                    )
                    .border(
                        width = 2.dp,
                        color = Color.White,
                        shape = RoundedCornerShape(20.dp)
                    ),
            ) {
                IconButton(
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .padding(start = 20.dp)
                        .size(40.dp)
                        .clip(CircleShape)
                        .border(
                            width = 1.dp,
                            color = Color.White,
                            shape = CircleShape
                        ),
                    onClick = {
                        navController.navigate(ScreenRoutes.MAIN_SCREEN) {
                            launchSingleTop = true
                            popUpTo(ScreenRoutes.MAIN_SCREEN) { inclusive = true }
                        }
                    }
                ) {
                    Icon(
                        modifier = Modifier
                            .size(24.dp)
                            .align(Alignment.Center),
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                        contentDescription = "Go back",
                        tint = Color.White
                    )
                }
                Text(
                    modifier = Modifier.align(Alignment.Center),
                    text = "NASA",
                    textAlign = TextAlign.Start,
                    style = TextStyle(
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Medium,
                        letterSpacing = 0.sp,
                    )
                )
            }
        }

        if (item == null) {
            item {
                Text(
                    text = "Ошибка загрузки, приносим свои извенения. Попробуйте позже или проверьте ваше интернет соединение",
                    textAlign = TextAlign.Center,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis,
                    style = TextStyle(
                        color = Color.Red,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Normal,
                        letterSpacing = 0.sp,
                    )
                )
            }
        } else {
            item {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .fillMaxWidth()
                        .wrapContentHeight()
                        .background(
                            color = Color.Black,
                            shape = RoundedCornerShape(20.dp)
                        )
                        .border(
                            width = 2.dp,
                            color = Color.White,
                            shape = RoundedCornerShape(20.dp)
                        )
                ) {
                    AsyncImage(
                        modifier = Modifier
                            .padding(8.dp)
                            .fillMaxWidth()
                            .aspectRatio(1f)
                            .clip(RoundedCornerShape(8.dp)),
                        model = item.url,
                        placeholder = painterResource(R.drawable.default_image),
                        error = painterResource(R.drawable.default_image),
                        fallback = painterResource(R.drawable.default_image),
                        contentDescription = "Image",
                        contentScale = ContentScale.Crop,
                    )
                }
            }
            item {
                Text(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .background(
                            color = Color.Black,
                            shape = RoundedCornerShape(20.dp)
                        )
                        .border(
                            width = 2.dp,
                            color = Color.White,
                            shape = RoundedCornerShape(20.dp)
                        )
                        .padding(12.dp),
                    text = item.title,
                    textAlign = TextAlign.Start,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    style = TextStyle(
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Medium,
                        letterSpacing = 0.sp,
                    )
                )
            }
            item {
                Text(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .background(
                            color = Color.Black,
                            shape = RoundedCornerShape(20.dp)
                        )
                        .border(
                            width = 2.dp,
                            color = Color.White,
                            shape = RoundedCornerShape(20.dp)
                        )
                        .padding(12.dp),
                    text = item.explanation,
                    textAlign = TextAlign.Start,
                    style = TextStyle(
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Normal,
                        letterSpacing = 0.sp,
                    )
                )
            }
        }
    }
}

@Preview
@Composable
fun DetailScreenPreview() {
    DetailScreen(
        item = ApodItemModel(
            title = "Arecibo: The Largest Telescope",
            explanation = "The Arecibo radio telescope is currently the largest single-dish telescope in the world. First opening in 1963, this 305 meter (1000 foot) radio telescope resides in a natural valley of Puerto Rico. The Arecibo telescope has been used for many astronomical research projects, including searches and studies of pulsars, and mapping atomic and molecular gas in the Galaxy and the universe. As the Arecibo dish can also be used to send radio waves, it has bounced and recorded radiation off of planets in our Solar System, and has even broadcast messages to areas of the Galaxy that might contain intelligent extra-terrestrial life. Any person in the world may use the telescope, providing their proposal is selected by a review committee.   Information: The Scale of the Universe Debate in April 1996",
            url = "https://apod.nasa.gov/apod/image/arecibo_naic.gif",
            date = "1996-03-09",
            mediaType = "image"
        ),
        navController = rememberNavController()
    )
}
