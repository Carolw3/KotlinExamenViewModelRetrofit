package com.jorlina.exmkt2carolinams.LlistaReserves

import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.jorlina.exmkt2carolinams.Model.Reserves
import com.jorlina.exmkt2carolinams.R

class ReservesAdapter (
    private var items: List<Reserves>,
    private val onItemClick: (Reserves) -> Unit,
): RecyclerView.Adapter<ReservesHolder>(){
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReservesHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_reserva, parent, false)
        return ReservesHolder(view, onItemClick)
    }

    override fun onBindViewHolder(holder: ReservesHolder, position: Int){
        val item = items[position]
        holder.bind(item)
    }

    override fun getItemCount(): Int{
        return items.size
    }

    fun updateList(newList: List<Reserves>){
        items = newList
        items.addAll(newList)
        notifyDataSetChanged()
    }

    companion object
}