package com.example.painoindeksi.viewmodel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlin.math.pow

class BmiViewModel : ViewModel() {

    var height by mutableStateOf("")
    var weight by mutableStateOf("")

    val bmi: Double
        get() {
            val h = height.toDoubleOrNull()
            val w = weight.toDoubleOrNull()

            return if (h != null && w != null && h > 0) {
                w / h.pow(2)
            } else 0.0
        }
}
