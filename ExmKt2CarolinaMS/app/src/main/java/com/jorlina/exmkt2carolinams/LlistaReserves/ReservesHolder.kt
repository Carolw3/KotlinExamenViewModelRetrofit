package com.jorlina.exmkt2carolinams.LlistaReserves

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.jorlina.exmkt2carolinams.Model.Reserves
import com.jorlina.exmkt2carolinams.R

class ReservesHolder (
    itemView: View,
    private val onItemClick: (Reserves) -> Unit
): RecyclerView.ViewHolder(itemView){
    private val ivMaterial : ImageView = itemView.findViewById(R.id.ivMaterial)
    private val tvDescripcio :TextView = itemView.findViewById(R.id.tvDescripcio)
    private val tvDates :TextView = itemView.findViewById(R.id.tvDates)
    private val btnDelete : Button = itemView.findViewById(R.id.btnDelete)

    fun bind (item : Reserves){



    }
}