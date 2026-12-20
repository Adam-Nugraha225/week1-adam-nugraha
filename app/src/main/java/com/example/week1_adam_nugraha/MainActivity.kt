package com.example.week1_adam_nugraha

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.week1_adam_nugraha.ui.theme.Week1AdamNugrahaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Week1AdamNugrahaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    StudentIdentity(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun StudentIdentity(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Hello, Android!")
        Text(text = "Adam Nugraha")
        Text(text = "103012400280")
    }
}

@Preview(showBackground = true)
@Composable
fun StudentIdentityPreview() {
    Week1AdamNugrahaTheme {
        StudentIdentity(modifier = Modifier.fillMaxSize())
    }
}