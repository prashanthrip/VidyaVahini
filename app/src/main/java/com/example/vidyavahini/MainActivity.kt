package com.example.vidyavahini

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.example.vidyavahini.navigation.AppNavigation
import com.example.vidyavahini.ui.theme.VidyaVahiniTheme
import com.google.firebase.messaging.FirebaseMessaging

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        FirebaseMessaging.getInstance().token
            .addOnCompleteListener { task ->

                if (task.isSuccessful) {

                    val token = task.result

                    Log.d("FCM_TOKEN", token)
                }
            }

        FirebaseMessaging.getInstance()
            .subscribeToTopic("vidyavahini")

        setContent {

            VidyaVahiniTheme {

                Surface {

                    App()
                }
            }
        }
    }
}

@Composable
fun App() {

    val navController = rememberNavController()

    AppNavigation(navController)
}