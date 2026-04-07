package com.jorlina.exmkt2carolinams.Model

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.jorlina.exmkt2carolinams.R

data class Reserves(
    val idusuari:  Int,
    val idmaterial : String,
    val datareserva : Long,
    val datafinal : Long

)