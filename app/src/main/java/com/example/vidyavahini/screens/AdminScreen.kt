package com.example.vidyavahini.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.google.firebase.database.FirebaseDatabase

@Composable
fun AdminScreen(navController: NavHostController) {

    var busStatus by remember { mutableStateOf("") }
    var eta by remember { mutableStateOf("") }
    var alert by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    val db = FirebaseDatabase.getInstance(
        "https://vidyavahini-b218f-default-rtdb.asia-southeast1.firebasedatabase.app/"
    ).reference

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF020617),
                        Color(0xFF0F172A)
                    )
                )
            )
            .padding(20.dp)
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Driver/Admin Panel 🚍",
            color = Color.White,
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = busStatus,
            onValueChange = { busStatus = it },
            label = { Text("Bus Status") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = eta,
            onValueChange = { eta = it },
            label = { Text("ETA") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = alert,
            onValueChange = { alert = it },
            label = { Text("Alert") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {

                db.child("busStatus").setValue(busStatus)
                db.child("eta").setValue(eta)
                db.child("alert").setValue(alert)

                message = "Live data updated successfully ✅"
            },

            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),

            shape = RoundedCornerShape(18.dp)
        ) {

            Text("Update Live Data")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = message,
            color = Color.Green,
            fontSize = 16.sp
        )
    }
}