package com.example.devarakaadu

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun ReportScreen(navController: NavController) {

    var text by remember { mutableStateOf("") }
    var showSuccess by remember { mutableStateOf(false) }

    // Nature-inspired palette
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
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),

            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Report Environmental Issue",
                style = MaterialTheme.typography.headlineMedium,
                color = forestGreen,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Help protect sacred groves and biodiversity",
                color = Color(0xFF4F6F52),
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(32.dp))

            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.92f)
                ),
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = "📝 Describe the Issue",
                        color = forestGreen,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = text,
                        onValueChange = { text = it },

                        label = {
                            Text("Dumping, tree cutting, pollution...")
                        },

                        textStyle = LocalTextStyle.current.copy(
                            color = forestGreen
                        ),

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp),

                        shape = RoundedCornerShape(18.dp),

                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = forestGreen,
                            unfocusedBorderColor = leafGreen,
                            focusedLabelColor = forestGreen,
                            cursorColor = forestGreen
                        )
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = {

                            if (text.isNotBlank()) {

                                ReportStore.reports.add(
                                    Report(
                                        id = ReportStore.reports.size + 1,
                                        message = text
                                    )
                                )

                                text = ""
                                showSuccess = true
                            }
                        },

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),

                        shape = RoundedCornerShape(18.dp),

                        colors = ButtonDefaults.buttonColors(
                            containerColor = forestGreen
                        )
                    ) {

                        Text(
                            "Submit Report 🌱",
                            fontSize = 18.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            if (showSuccess) {

                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFDDEEDB)
                    ),
                    shape = RoundedCornerShape(18.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "✅ Report submitted successfully!",
                            color = forestGreen,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "🌿 Thank you for protecting sacred groves!",
                            color = Color(0xFF4F6F52)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "📌 Total Reports Submitted: ${ReportStore.reports.size}",
                style = MaterialTheme.typography.bodyLarge,
                color = forestGreen,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { navController.popBackStack() },

                colors = ButtonDefaults.buttonColors(
                    containerColor = leafGreen
                ),

                shape = RoundedCornerShape(18.dp),

                modifier = Modifier
                    .fillMaxWidth(0.6f)
                    .height(54.dp)
            ) {

                Text(
                    "⬅ Back",
                    fontSize = 17.sp
                )
            }
        }
    }
}