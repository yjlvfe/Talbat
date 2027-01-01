package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.local.MaqadiDatabase
import com.example.data.preferences.UserPreferencesRepository
import com.example.data.repository.GroceryRepository
import com.example.ui.MaqadiApp
import com.example.ui.theme.MaqadiTheme
import com.example.ui.viewmodel.MaqadiViewModel
import com.example.ui.viewmodel.MaqadiViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        )

        val database = MaqadiDatabase.getInstance(applicationContext)
        val preferences = UserPreferencesRepository(applicationContext)
        val repository = GroceryRepository(database.groceryDao(), preferences)
        val viewModelFactory = MaqadiViewModelFactory(repository)

        setContent {
            MaqadiTheme {
                val viewModel: MaqadiViewModel = viewModel(factory = viewModelFactory)
                MaqadiApp(viewModel = viewModel)
            }
        }
    }
}
