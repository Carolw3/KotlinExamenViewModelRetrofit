package com.jorlina.exmkt2carolinams.ViewModel

import android.content.Intent
import android.os.Bundle
import android.util.Log.e
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.jorlina.exmkt2carolinams.R
import com.jorlina.exmkt2carolinams.ReservesActivity
import kotlin.apply

class LoginActivity : AppCompatActivity() {

private val viewModel: LoginViewModel by viewModels()
    private lateinit var etUsuari : EditText
    private lateinit var etPassword : EditText
    private lateinit var btnLogin : Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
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
        etUsuari.findViewById<EditText>(R.id.etUsuari)
        etPassword.findViewById<EditText>(R.id.etPassword)
        btnLogin.findViewById<Button>(R.id.btnLogin)
    }

    private fun initListeners() {
        btnLogin.setOnClickListener {
            viewModel.login(
                etUsuari.text.toString(),
                etPassword.text.toString()
            )
        }


        viewModel.errorMessage.observe(this){error ->
            Toast.makeText(
                this@LoginActivity,
                error,
                Toast.LENGTH_SHORT
            ).show()
        }

        viewModel.loginResult.observe(this){ success ->
            if (success){

                val intent = Intent(this, ReservesActivity::class.java)
                startActivity(intent)
            }
        }

    }

    private fun initUI() {

    }
}