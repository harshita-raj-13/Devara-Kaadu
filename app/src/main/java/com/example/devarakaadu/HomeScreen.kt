package com.example.devarakaadu

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {

    // Nature-inspired colors
    val forestGreen = Color(0xFF2E5E4E)
    val leafGreen = Color(0xFF6BA368)
    val mistGreen = Color(0xFFE8F5E9)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        mistGreen,
                        Color(0xFFCFE8CF),
                        Color(0xFFB7D8B0)
                    )
                )
            )
            .padding(24.dp)
    ) {

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "🌿 Devara Kaadu",
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold,
                color = forestGreen
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Sacred Groves • Nature • Conservation",
                color = Color(0xFF4F6F52),
                fontSize = 12.sp
            )

            Spacer(modifier = Modifier.height(40.dp))

            NatureButton(
                text = "Explore Groves 🗺️",
                color = forestGreen
            ) {
                navController.navigate("map")
            }

            Spacer(modifier = Modifier.height(16.dp))

            NatureButton(
                text = "Scan Species 🔍",
                color = leafGreen
            ) {
                navController.navigate("scan")
            }

            Spacer(modifier = Modifier.height(16.dp))

            NatureButton(
                text = "Report Issue ⚠️",
                color = Color(0xFF5C8D57)
            ) {
                navController.navigate("report")
            }
        }
    }
}

@Composable
fun NatureButton(
    text: String,
    color: Color,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = color,
            contentColor = Color.White
        ),
        modifier = Modifier
            .fillMaxWidth(0.8f)
            .height(58.dp)
            .shadow(8.dp, RoundedCornerShape(20.dp))
    ) {
        Text(
            text = text,
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium
        )
    }
}