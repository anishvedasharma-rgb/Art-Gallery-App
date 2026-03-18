package com.example.artgalleryapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            ArtGalleryApp()
        }
    }
}

@Composable
fun ArtGalleryApp() {

    var currentImage by remember { mutableStateOf(0) }

    val images = listOf(
        R.drawable._536x864_cmsv2_77348dec_4370_5eb5_9447_c51e9ab4a296_9090080
    )

    val titles = listOf(
        "Sailing Under the Bridge"
    )

    val artists = listOf(
        "Kat Kuan (2017)"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // Image Card
        Card(
            modifier = Modifier
                .shadow(8.dp, RoundedCornerShape(8.dp))
                .padding(16.dp)
        ) {
            Image(
                painter = painterResource(images[currentImage]),
                contentDescription = null,
                modifier = Modifier
                    .padding(24.dp)
                    .size(300.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Text Box
        Column(
            modifier = Modifier
                .background(Color(0xFFEDE7F6))
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = titles[currentImage],
                fontSize = 20.sp
            )
            Text(
                text = artists[currentImage],
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = {
                    currentImage =
                        if (currentImage > 0) currentImage - 1
                        else images.lastIndex
                }
            ) {
                Text("Previous")
            }

            Button(
                onClick = {
                    currentImage =
                        if (currentImage < images.lastIndex) currentImage + 1
                        else 0
                }
            ) {
                Text("Next")
            }
        }
    }
}