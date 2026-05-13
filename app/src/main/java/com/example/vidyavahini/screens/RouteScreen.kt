package com.example.vidyavahini.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.google.firebase.database.FirebaseDatabase

@Composable
fun RouteScreen(navController: NavHostController) {

    var selectedRoute by remember { mutableStateOf("") }

    val routes = listOf(
        "Kengeri → Uttarahalli → JSSATEB",
        "RR Nagar → Kengeri → JSSATEB",
        "Uttarahalli → Kengeri → JSSATEB"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF020617),
                        Color(0xFF111827),
                        Color(0xFF0F172A)
                    )
                )
            )
            .padding(24.dp)
    ) {

        Spacer(modifier = Modifier.height(40.dp))

        Text(
            text = "Choose Your Route 🚌",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Select your daily commute route",
            color = Color.LightGray,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(28.dp))

        routes.forEach { route ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 14.dp),

                shape = RoundedCornerShape(18.dp),

                colors = CardDefaults.cardColors(
                    containerColor =
                        if (selectedRoute == route)
                            Color(0xFF2563EB)
                        else
                            Color(0xFF1E293B)
                )
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),

                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Text(
                        text = route,
                        color = Color.White,
                        fontSize = 15.sp
                    )

                    RadioButton(
                        selected = selectedRoute == route,

                        onClick = {
                            selectedRoute = route
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Button(

            onClick = {

                val db = FirebaseDatabase.getInstance(
                    "https://vidyavahini-b218f-default-rtdb.asia-southeast1.firebasedatabase.app/"
                ).reference

                db.child("selectedRoute")
                    .setValue(selectedRoute)

                navController.navigate("home")
            },

            modifier = Modifier.fillMaxWidth(),

            enabled = selectedRoute.isNotEmpty(),

            shape = RoundedCornerShape(16.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF2563EB)
            )

        ) {

            Text("Continue")
        }
    }
}