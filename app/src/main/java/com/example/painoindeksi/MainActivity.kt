package com.example.painoindeksi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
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
            text = stringResource(R.string.bmi_calculator_title),
            style = MaterialTheme.typography.headlineMedium
        )

        TextField(
            value = bmiViewModel.height,
            onValueChange = { bmiViewModel.height = it },
            label = { Text(stringResource(R.string.height_label)) },
            modifier = Modifier.fillMaxWidth()
        )

        TextField(
            value = bmiViewModel.weight,
            onValueChange = { bmiViewModel.weight = it },
            label = { Text(stringResource(R.string.weight_label)) },
            modifier = Modifier.fillMaxWidth()
        )

        Text(
            text = stringResource(R.string.your_bmi_is, bmiViewModel.bmi),
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
