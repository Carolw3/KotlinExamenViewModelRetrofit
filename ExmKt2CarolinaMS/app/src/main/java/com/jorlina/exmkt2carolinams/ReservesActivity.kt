package com.jorlina.exmkt2carolinams

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.jorlina.exmkt2carolinams.ViewModel.ReservesViewModel
import kotlin.getValue

class ReservesActivity : AppCompatActivity() {
    private val viewModel: ReservesViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_reserves)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        initComponents()
        initListeners()
        initUI()

    }

    private fun initComponents() {

    }

    private fun initListeners() {
        val userIdString = intent.getStringExtra("RecueprarIdUser")
        val userId: Long? = userIdString?.toLongOrNull()
        viewModel.getAllItems()
    }

    private fun initUI() {

    }

}