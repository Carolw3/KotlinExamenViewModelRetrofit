package com.jorlina.exmkt2carolinams.ViewModel

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.lifecycleScope
import com.jorlina.exmkt2carolinams.Model.Usuari
import com.jorlina.exmkt2carolinams.R
import com.jorlina.exmkt2carolinams.Retrofit.UsuariApi
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {

    private val _loginResult = MutableLiveData<Boolean>()
    var loginResult: LiveData<Boolean> = _loginResult

    private val _errorMessage = MutableLiveData<String>()
    var errorMessage: LiveData<String> = _errorMessage


    fun login (username :String, password: String){
        val response = getCorreu(username, password)
        if(response != "correcte"){
            _errorMessage.value = "El correu no coincideix amb cap registrat"
            return
        }
        val pass = "1357924680"
        if(password != pass){
            _errorMessage.value = "La contrasenya no es correcte"
            return
        }

        _errorMessage.value = null
        _loginResult.value = true

    }

    fun getCorreu (username :String, password: String){
        lifecycleScope.launch {
            try {
                val response = UsuariApi.API().enviaUsuari(username, password)
                if (response.isSuccessful) {
                    return "correcte"
                }else{return "incorrecte"}
            } catch (e: Exception) {
                e.printStackTrace()
                Log.i("Error", e.message.toString())
            }
        }
    }

}