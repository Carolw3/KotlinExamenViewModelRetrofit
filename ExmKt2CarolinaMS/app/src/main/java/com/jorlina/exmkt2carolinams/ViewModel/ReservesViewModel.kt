package com.jorlina.exmkt2carolinams.ViewModel

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.viewModelScope
import com.jorlina.exmkt2carolinams.LlistaReserves.ReservesAdapter
import com.jorlina.exmkt2carolinams.Model.Reserves
import com.jorlina.exmkt2carolinams.R
import com.jorlina.exmkt2carolinams.Retrofit.UsuariApi
import com.jorlina.exmkt2carolinams.Retrofit.UsuariService
import kotlinx.coroutines.launch
import kotlin.Int

class ReservesViewModel : ViewModel() {
    private val _listaMenuPrincipal = MutableLiveData<List<Reserves>>()
    val items: LiveData<List<Reserves>> = _listaMenuPrincipal

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    private var listaCompleta: List<Reserves> = listOf()

    private lateinit var itemService: UsuariService

    fun getAllItems(id: Int){
        lifecycleScope.launch {
            try {
                val response = UsuariApi.API().getReservesUsusari(idusuari)
                if (response.isSuccessful) {
                    val itemsDTO = response.body() ?: listOf()

                    val items: List<Reserves> = itemsDTO.map { dto ->
                        Reserves(
                            idusuari= dto.idusuari,
                            idmaterial= dto.idmaterial,
                            datareserva= dto.datareserva,
                            datafinal= dto.datafinal
                        )
                    }

                    listaCompleta = items
                    ReservesAdapter.updateList(listaCompleta)

                } else {
                    Toast.makeText(
                        this@ReservesViewModel,
                        "Error al carregar items: ${response.code()}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(this@ReservesViewModel, "Error al carregar items", Toast.LENGTH_SHORT).show()
            }
        }
    }
}