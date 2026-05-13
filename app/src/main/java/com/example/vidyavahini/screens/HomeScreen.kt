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
fun HomeScreen(navController: NavHostController) {

    var busStatus by remember { mutableStateOf("Loading...") }
    var eta by remember { mutableStateOf("Loading...") }
    var alert by remember { mutableStateOf("Loading...") }
    var selectedRoute by remember { mutableStateOf("Loading Route...") }

    val db = FirebaseDatabase.getInstance(
        "https://vidyavahini-b218f-default-rtdb.asia-southeast1.firebasedatabase.app/"
    ).reference

    LaunchedEffect(Unit) {

        db.child("busStatus")
            .addValueEventListener(object : com.google.firebase.database.ValueEventListener {

                override fun onDataChange(snapshot: com.google.firebase.database.DataSnapshot) {
                    busStatus = snapshot.value.toString()
                }

                override fun onCancelled(error: com.google.firebase.database.DatabaseError) {

                }
            })

        db.child("eta")
            .addValueEventListener(object : com.google.firebase.database.ValueEventListener {

                override fun onDataChange(snapshot: com.google.firebase.database.DataSnapshot) {
                    eta = snapshot.value.toString()
                }

                override fun onCancelled(error: com.google.firebase.database.DatabaseError) {

                }
            })

        db.child("alert")
            .addValueEventListener(object : com.google.firebase.database.ValueEventListener {

                override fun onDataChange(snapshot: com.google.firebase.database.DataSnapshot) {
                    alert = snapshot.value.toString()
                }

                override fun onCancelled(error: com.google.firebase.database.DatabaseError) {

                }
            })

        db.child("selectedRoute")
            .addValueEventListener(object : com.google.firebase.database.ValueEventListener {

                override fun onDataChange(snapshot: com.google.firebase.database.DataSnapshot) {
                    selectedRoute = snapshot.value.toString()
                }

                override fun onCancelled(error: com.google.firebase.database.DatabaseError) {

                }
            })
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF020617),
                        Color(0xFF0F172A),
                        Color(0xFF111827)
                    )
                )
            )
            .padding(20.dp)
    ) {

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "VidyaVahini 🚍",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Smart Student Commute Assistant",
            fontSize = 15.sp,
            color = Color.LightGray
        )

        Spacer(modifier = Modifier.height(28.dp))

        DashboardCard(
            "📍 Selected Route",
            selectedRoute,
            Color(0xFF2563EB)
        )

        Spacer(modifier = Modifier.height(16.dp))

        DashboardCard(
            "🚌 Live Bus Status",
            busStatus,
            Color(0xFF059669)
        )

        Spacer(modifier = Modifier.height(16.dp))

        DashboardCard(
            "⏱ ETA",
            eta,
            Color(0xFFD97706)
        )

        Spacer(modifier = Modifier.height(16.dp))

        DashboardCard(
            "⚠ Alerts",
            alert,
            Color(0xFFDC2626)
        )

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = {

                db.child("busStatus")
                    .setValue("Bus reached JSSATEB")

                db.child("eta")
                    .setValue("Expected in 5 mins")

                db.child("alert")
                    .setValue("Route active via Kengeri")

                navController.navigate("map")
            },

            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),

            shape = RoundedCornerShape(18.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF2563EB)
            )
        ) {

            Text(
                text = "Ping Bus Location",
                fontSize = 16.sp
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        OutlinedButton(
            onClick = {
                navController.navigate("admin")
            },

            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),

            shape = RoundedCornerShape(18.dp)
        ) {

            Text(
                text = "Admin Panel",
                fontSize = 16.sp,
                color = Color.White
            )
        }
    }
}

@Composable
fun DashboardCard(
    title: String,
    value: String,
    accentColor: Color
) {

    Card(
        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(22.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1E293B)
        ),

        elevation = CardDefaults.cardElevation(8.dp)
    ) {

        Column(
            modifier = Modifier.padding(20.dp)
        ) {

            Text(
                text = title,

                color = accentColor,

                fontSize = 17.sp,

                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = value,

                color = Color.White,

                fontSize = 16.sp
            )
        }
    }
}