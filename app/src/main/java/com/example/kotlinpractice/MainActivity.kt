package com.example.kotlinpractice

import android.icu.text.CaseMap
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.kotlinpractice.ui.theme.KotlinPracticeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotlinPracticeTheme {
                    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                        // Row coloca los elementos hijos de forma horizontal (uno al lado del otro)
                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding)
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp) // Espacio entre columnas
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = "Película 1")
                                Text(text = "Película 2")
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = "Película 3")
                                Text(text = "Película 4")
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = "Película 5")
                                Text(text = "Película 6")
                            }
                        }
                }
            }
        }
    }
}





