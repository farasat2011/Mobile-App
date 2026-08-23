package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.ui.screens.AboutScreen
import com.example.ui.screens.BrandingSettingsScreen
import com.example.ui.screens.CustomersSuppliersScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.InventoryScreen
import com.example.ui.screens.InvoicesScreen
import com.example.ui.screens.LoginScreen
import com.example.ui.screens.PharmacySetupScreen
import com.example.ui.screens.PosScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.WelcomeScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.PharmacyViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: PharmacyViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    PharmaManagerApp(viewModel = viewModel)
                }
            }
        }
    }
}

@Composable
fun PharmaManagerApp(viewModel: PharmacyViewModel) {
    val currentScreen by viewModel.currentScreen.collectAsState()

    // Handle back button behavior
    if (currentScreen != AppScreen.DASHBOARD &&
        currentScreen != AppScreen.SPLASH &&
        currentScreen != AppScreen.WELCOME &&
        currentScreen != AppScreen.LOGIN
    ) {
        BackHandler {
            viewModel.navigateTo(AppScreen.DASHBOARD)
        }
    } else if (currentScreen == AppScreen.LOGIN) {
        BackHandler {
            viewModel.navigateTo(AppScreen.WELCOME)
        }
    }

    AnimatedContent(
        targetState = currentScreen,
        transitionSpec = {
            fadeIn() togetherWith fadeOut()
        },
        label = "ScreenTransition"
    ) { screen ->
        when (screen) {
            AppScreen.SPLASH -> SplashScreen(viewModel = viewModel)
            AppScreen.WELCOME -> WelcomeScreen(viewModel = viewModel)
            AppScreen.PHARMACY_SETUP -> PharmacySetupScreen(viewModel = viewModel)
            AppScreen.LOGIN -> LoginScreen(viewModel = viewModel)
            AppScreen.DASHBOARD -> DashboardScreen(viewModel = viewModel)
            AppScreen.POS_SALE -> PosScreen(viewModel = viewModel)
            AppScreen.INVENTORY -> InventoryScreen(viewModel = viewModel)
            AppScreen.INVOICES -> InvoicesScreen(viewModel = viewModel)
            AppScreen.CUSTOMERS -> CustomersSuppliersScreen(viewModel = viewModel)
            AppScreen.SUPPLIERS -> CustomersSuppliersScreen(viewModel = viewModel)
            AppScreen.BRANDING_SETTINGS -> BrandingSettingsScreen(viewModel = viewModel)
            AppScreen.ABOUT -> AboutScreen(viewModel = viewModel)
            AppScreen.REPORTS -> DashboardScreen(viewModel = viewModel)
        }
    }
}
