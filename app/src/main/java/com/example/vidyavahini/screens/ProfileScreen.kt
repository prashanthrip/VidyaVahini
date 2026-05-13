package com.example.vidyavahini.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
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
import androidx.navigation.NavHostController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

@Composable
fun ProfileScreen(navController: NavHostController) {

    var selectedRoute by remember {
        mutableStateOf("Loading...")
    }

    val user =
        FirebaseAuth.getInstance().currentUser

    val email =
        user?.email ?: "student@vidyavahini.com"

    val db = FirebaseDatabase.getInstance(
        "https://vidyavahini-b218f-default-rtdb.asia-southeast1.firebasedatabase.app/"
    ).reference

    LaunchedEffect(Unit) {

        db.child("selectedRoute")
            .get()
            .addOnSuccessListener {

                selectedRoute =
                    it.value.toString()
            }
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
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(40.dp))

        Surface(
            modifier = Modifier.size(110.dp),

            shape = CircleShape,

            color = Color(0xFF2563EB)
        ) {

            Box(
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = "👤",
                    fontSize = 42.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Student Profile",

            color = Color.White,

            fontSize = 28.sp,

            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(30.dp))

        ProfileCard(
            title = "📧 Email",
            value = email
        )

        Spacer(modifier = Modifier.height(16.dp))

        ProfileCard(
            title = "🚌 Selected Route",
            value = selectedRoute
        )

        Spacer(modifier = Modifier.height(16.dp))

        ProfileCard(
            title = "🏫 College",
            value = "JSSATEB"
        )
    }
}

@Composable
fun ProfileCard(
    title: String,
    value: String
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

                color = Color(0xFF60A5FA),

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