package com.example.astrid_os_ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.astrid_os_ui.ui.HomeScreen
import com.example.astrid_os_ui.ui.theme.AstridOSUITheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AstridOSUITheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // For now, showing HomeScreen directly for Phase 2
                    HomeScreen()
                }
            }
        }
    }
}
