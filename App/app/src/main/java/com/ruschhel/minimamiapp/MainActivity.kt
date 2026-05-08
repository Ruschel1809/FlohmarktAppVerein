package com.ruschhel.minimamiapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import com.ruschhel.minimamiapp.ui.offers.OffersScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MiniMamiApp()
        }
    }
}

enum class MiniMamiScreen {
    OFFERS, HELP, PROFILE
}

data class BottomNavDestination(
    val screen: MiniMamiScreen,
    val label: String,
    val icon: ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MiniMamiApp() {
    var currentScreen by remember { mutableStateOf(MiniMamiScreen.OFFERS) }

    val destinations = listOf(
        BottomNavDestination(
            screen = MiniMamiScreen.OFFERS,
            label = "Angebote",
            icon = Icons.Default.Home
        ),
        BottomNavDestination(
            screen = MiniMamiScreen.HELP,
            label = "Hilfe",
            icon = Icons.Default.Info
        ),
        BottomNavDestination(
            screen = MiniMamiScreen.PROFILE,
            label = "Profil",
            icon = Icons.Default.Person
        )
    )

    MaterialTheme {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = { Text("MiniMami") }
                )
            },
            bottomBar = {
                NavigationBar {
                    destinations.forEach { dest ->
                        NavigationBarItem(
                            selected = currentScreen == dest.screen,
                            onClick = { currentScreen = dest.screen },
                            icon = {
                                Icon(
                                    imageVector = dest.icon,
                                    contentDescription = dest.label
                                )
                            },
                            label = { Text(dest.label) }
                        )
                    }
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                when (currentScreen) {
                    MiniMamiScreen.OFFERS -> OffersScreen()
                    MiniMamiScreen.HELP -> HelpScreen()
                    MiniMamiScreen.PROFILE -> ProfileScreen()
                }
            }
        }
    }
}

@Composable
fun HelpScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Hier entsteht der Bereich Hilfe & Spenden ❤️")
    }
}

@Composable
fun ProfileScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Hier kannst du später dein Profil verwalten 👩‍👧‍👦")
    }
}

@Preview(showBackground = true)
@Composable
fun MiniMamiPreview() {
    MiniMamiApp()
}