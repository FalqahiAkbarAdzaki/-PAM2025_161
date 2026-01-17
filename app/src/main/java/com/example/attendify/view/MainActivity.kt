package com.example.attendify.view

import android.os.Bundle
import android.util.Log
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.attendify.R
import com.example.attendify.viewmodel.LoginViewModel

class MainActivity : AppCompatActivity() {

    private val loginViewModel: LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Contoh test login
        loginViewModel.login("test@gmail.com", "123456")

        loginViewModel.loginResult.observe(this) { result ->
            result.onSuccess { token ->
                Log.d("LOGIN", "Berhasil: $token")
            }

            result.onFailure {
                Log.e("LOGIN", "Gagal: ${it.message}")
            }
        }
    }
}
