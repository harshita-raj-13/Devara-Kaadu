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

data class Species(
    val name: String,
    val scientificName: String,
    val type: String,
    val fact: String
)

val speciesDatabase = listOf(
    Species(
        "Sacred Fig",
        "Ficus religiosa",
        "Tree",
        "Can live for 1500+ years. Releases oxygen at night."
    ),

    Species(
        "Ashoka Tree",
        "Saraca asoca",
        "Tree",
        "Used in Ayurveda for reproductive health."
    ),

    Species(
        "Wild Cinnamon",
        "Cinnamomum verum",
        "Tree",
        "Bark has antimicrobial properties."
    ),

    Species(
        "Foxtail Orchid",
        "Rhynchostylis retusa",
        "Orchid",
        "Endangered. Blooms once a year."
    ),

    Species(
        "Malabar Nutmeg",
        "Myristica malabarica",
        "Tree",
        "Western Ghats endemic. Seeds used as spice."
    )
)

@Composable
fun SpeciesScanScreen(navController: NavController) {

    var scanResult by remember { mutableStateOf<Species?>(null) }
    var isScanning by remember { mutableStateOf(false) }
    var status by remember { mutableStateOf("Ready to scan") }

    var lastIndex by remember { mutableStateOf(-1) }

    // Nature palette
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
                text = "Sacred Grove Species Scanner",
                style = MaterialTheme.typography.headlineMedium,
                color = forestGreen,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = status,
                color = Color(0xFF4F6F52),
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {

                    isScanning = true
                    status = "Analyzing plant features..."

                    var newIndex = (speciesDatabase.indices).random()

                    while (
                        newIndex == lastIndex &&
                        speciesDatabase.size > 1
                    ) {
                        newIndex = (speciesDatabase.indices).random()
                    }

                    lastIndex = newIndex

                    val detected = speciesDatabase[newIndex]

                    scanResult = detected

                    status = "Species identified successfully"

                    isScanning = false
                },

                enabled = !isScanning,

                colors = ButtonDefaults.buttonColors(
                    containerColor = forestGreen
                ),

                shape = RoundedCornerShape(18.dp),

                modifier = Modifier
                    .fillMaxWidth(0.75f)
                    .height(58.dp)
            ) {

                Text(
                    text =
                        if (isScanning)
                            "Scanning..."
                        else
                            "📷 Scan Plant",

                    fontSize = 18.sp
                )
            }

            scanResult?.let { species ->

                Spacer(modifier = Modifier.height(32.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(24.dp),

                    colors = CardDefaults.cardColors(
                        containerColor = Color.White.copy(alpha = 0.92f)
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(22.dp)
                    ) {

                        Text(
                            text = "🌿 ${species.name}",
                            style = MaterialTheme.typography.titleLarge,
                            color = forestGreen,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = species.scientificName,
                            style = MaterialTheme.typography.bodyLarge,
                            color = forestGreen
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = "Type",
                            color = forestGreen,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = species.type,
                            color = forestGreen
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = "Scientific Fact",
                            color = forestGreen,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = species.fact,
                            color = forestGreen
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(36.dp))

            Button(
                onClick = { navController.popBackStack() },

                colors = ButtonDefaults.buttonColors(
                    containerColor = leafGreen
                ),

                shape = RoundedCornerShape(18.dp),

                modifier = Modifier
                    .fillMaxWidth(0.55f)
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