package com.ortin.planets.presentation.components

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import com.ortin.planets.R

@Composable
fun CustomTopBar(modifier: Modifier) {
    val context = LocalContext.current

    Row(
        modifier = modifier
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
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .border(
                    width = 1.dp,
                    color = Color.White,
                    shape = CircleShape
                ),
            onClick = {
                val intent = Intent(Intent.ACTION_VIEW).apply {
                    data = "https://github.com/N1kySSS".toUri()
                }

                context.startActivity(intent)
            }
        ) {
            Icon(
                modifier = Modifier
                    .size(24.dp)
                    .align(Alignment.CenterVertically),
                imageVector = ImageVector.vectorResource(R.drawable.ic_github),
                contentDescription = "GitHub",
                tint = Color.White
            )
        }
        Text(
            text = "NASA",
            textAlign = TextAlign.Center,
            style = TextStyle(
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 0.sp,
            )
        )
        IconButton(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .border(
                    width = 1.dp,
                    color = Color.White,
                    shape = CircleShape
                ),
            onClick = {
                val intent = Intent(Intent.ACTION_VIEW).apply {
                    data = "https://api.nasa.gov".toUri()
                }

                context.startActivity(intent)
            }
        ) {
            Icon(
                modifier = Modifier
                    .size(24.dp)
                    .align(Alignment.CenterVertically),
                imageVector = ImageVector.vectorResource(R.drawable.ic_api),
                contentDescription = "Api",
                tint = Color.White
            )
        }
    }
}

@Preview
@Composable
fun CustomTopBarPreview() {
    Column(
        modifier = Modifier.fillMaxSize().background(Color.DarkGray)
    ) {
        CustomTopBar(Modifier.padding(all = 20.dp))
    }
}
