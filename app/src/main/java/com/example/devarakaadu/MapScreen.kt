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
import com.google.android.gms.maps.model.*
import com.google.maps.android.compose.*

@Composable
fun MapScreen(navController: NavController) {

    var selectedGrove by remember { mutableStateOf<SacredGrove?>(null) }

    // Nature-inspired colors matching HomeScreen
    val forestGreen = Color(0xFF2E5E4E)
    val leafGreen = Color(0xFF6BA368)
    val mistGreen = Color(0xFFE8F5E9)

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(
            LatLng(12.97, 77.59),
            7f
        )
    }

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
            modifier = Modifier.fillMaxSize()
        ) {

            // Top Nature Header
            Surface(
                color = forestGreen,
                tonalElevation = 8.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Button(
                        onClick = { navController.popBackStack() },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = leafGreen
                        ),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("← Back")
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Column {
                        Text(
                            text = "Sacred Groves Map",
                            color = Color.White,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Explore Karnataka's sacred forests",
                            color = Color(0xFFE8F5E9),
                            fontSize = 14.sp
                        )
                    }
                }
            }

            // Map Section
            Card(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.92f)
                )
            ) {

                GoogleMap(
                    modifier = Modifier.fillMaxSize(),
                    cameraPositionState = cameraPositionState
                ) {

                    sampleGroves.forEach { grove ->

                        Marker(
                            state = MarkerState(
                                position = LatLng(
                                    grove.latitude,
                                    grove.longitude
                                )
                            ),
                            title = grove.name,
                            snippet = grove.type,
                            onClick = {
                                selectedGrove = grove
                                true
                            }
                        )
                    }
                }
            }
        }
    }

    selectedGrove?.let {
        GroveDetailDialog(it) {
            selectedGrove = null
        }
    }
}

data class SacredGrove(
    val id: Int,
    val name: String,
    val type: String,
    val latitude: Double,
    val longitude: Double,
    val deity: String,
    val legend: String,
    val species: List<String>,
    val scientificFacts: String
)

val sampleGroves = listOf(

    SacredGrove(
        1,
        "Ammangeri Kaavu",
        "Kaavu",
        12.9716,
        77.5946,
        "Bhootappa",
        "Locals believe Bhootappa protects the grove. Cutting trees invites misfortune.",
        listOf("Ficus religiosa", "Neem", "Bamboo"),
        "Acts as a micro-climate regulator and supports groundwater recharge."
    ),

    SacredGrove(
        2,
        "Kadri Nagabana",
        "Nagabana",
        12.8780,
        74.8430,
        "Naga Devata",
        "Sacred to serpent gods. Disturbing soil is considered taboo.",
        listOf("Santalum album", "Wild Turmeric"),
        "Preserves rare medicinal plants and prevents soil erosion."
    ),

    SacredGrove(
        3,
        "Kodagu Devarakadu",
        "Devarakadu",
        12.3375,
        75.8069,
        "Ayyappa",
        "Protected as a divine forest for generations.",
        listOf("Teak", "Rosewood"),
        "Maintains biodiversity and acts as a carbon sink."
    ),

    SacredGrove(
        4,
        "Nagavana Mysore",
        "Nagavana",
        12.2958,
        76.6394,
        "Snake Deity",
        "Snake worship ensures grove protection.",
        listOf("Peepal Tree", "Tulsi"),
        "Improves air quality and supports pollinators."
    ),

    SacredGrove(
        5,
        "Bana Forest Patch",
        "Bana",
        13.3409,
        74.7421,
        "Village Deity",
        "Village rituals preserve the grove.",
        listOf("Jackfruit Tree", "Mango Tree"),
        "Supports local ecology and prevents flooding."
    )
)

@Composable
fun GroveDetailDialog(
    grove: SacredGrove,
    onDismiss: () -> Unit
) {

    val forestGreen = Color(0xFF2E5E4E)
    val leafGreen = Color(0xFF6BA368)

    AlertDialog(
        onDismissRequest = onDismiss,

        containerColor = Color(0xFFF1F8F1),

        title = {
            Text(
                text = "🌿 ${grove.name}",
                color = forestGreen,
                fontWeight = FontWeight.Bold
            )
        },

        text = {

            Column {

                Text(
                    "🪔 Traditional Belief",
                    style = MaterialTheme.typography.titleMedium,
                    color = leafGreen,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(grove.legend, color = forestGreen)

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    "🔬 Scientific Facts",
                    style = MaterialTheme.typography.titleMedium,
                    color = leafGreen,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(grove.scientificFacts, color = forestGreen)

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    "🌳 Species",
                    color = leafGreen,
                    fontWeight = FontWeight.Bold
                )

                Text(grove.species.joinToString(), color = forestGreen)

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    "🙏 Deity",
                    color = leafGreen,
                    fontWeight = FontWeight.Bold
                )

                Text(grove.deity, color = forestGreen)

                Spacer(modifier = Modifier.height(14.dp))

                val isNear = true

                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFDDEEDB)
                    ),
                    shape = RoundedCornerShape(14.dp)
                ) {

                    Text(
                        text =
                            if (isNear)
                                "🔓 You are near this grove. Full details unlocked."
                            else
                                "🔒 Visit this grove to unlock full details.",

                        modifier = Modifier.padding(12.dp),
                        color = forestGreen
                    )
                }
            }
        },

        confirmButton = {

            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(
                    containerColor = forestGreen
                ),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text("Close")
            }
        }
    )
}