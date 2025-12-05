package com.example.painoindeksi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.painoindeksi.viewmodel.BmiViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BmiScreen()
        }
    }
}

@Composable
fun BmiScreen(bmiViewModel: BmiViewModel = viewModel()) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {

        Text(
            text = "Bmi calculator",
            style = MaterialTheme.typography.headlineMedium
        )

        TextField(
            value = bmiViewModel.height,
            onValueChange = { bmiViewModel.height = it },
            label = { Text("Height") },
            modifier = Modifier.fillMaxWidth()
        )

        TextField(
            value = bmiViewModel.weight,
            onValueChange = { bmiViewModel.weight = it },
            label = { Text("Weight") },
            modifier = Modifier.fillMaxWidth()
        )

        Text(
            text = "Your bmi is %.1f".format(bmiViewModel.bmi),
            style = MaterialTheme.typography.bodyLarge
        )
    }
}