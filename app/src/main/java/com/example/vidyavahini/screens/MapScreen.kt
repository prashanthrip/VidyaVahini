package com.example.vidyavahini.screens

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import com.example.vidyavahini.R
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*
import kotlinx.coroutines.delay

@Composable
fun MapScreen(navController: NavHostController) {

    val routePoints = listOf(

        LatLng(12.9141, 77.5150),
        LatLng(12.9160, 77.5180),
        LatLng(12.9180, 77.5210),
        LatLng(12.9200, 77.5240),
        LatLng(12.9220, 77.5270)

    )

    var currentIndex by remember {
        mutableStateOf(0)
    }

    val cameraPositionState = rememberCameraPositionState {

        position = CameraPosition.fromLatLngZoom(
            routePoints[0],
            14f
        )
    }

    val context = LocalContext.current

    val bitmap = BitmapFactory.decodeResource(
        context.resources,
        R.drawable.bus
    )

    val smallMarker = Bitmap.createScaledBitmap(
        bitmap,
        120,
        120,
        false
    )

    LaunchedEffect(Unit) {

        while (true) {

            delay(3000)

            currentIndex =
                (currentIndex + 1) % routePoints.size

            cameraPositionState.position =
                CameraPosition.fromLatLngZoom(
                    routePoints[currentIndex],
                    15f
                )
        }
    }

    GoogleMap(
        modifier = Modifier.fillMaxSize(),
        cameraPositionState = cameraPositionState
    ) {

        Polyline(
            points = routePoints,
            color = Color.Blue,
            width = 12f
        )

        Marker(
            state = MarkerState(
                position = routePoints[currentIndex]
            ),

            title = "VidyaVahini Bus",

            snippet = "Live Bus Tracking 🚍",

            icon = BitmapDescriptorFactory.fromBitmap(smallMarker)
        )
    }
}