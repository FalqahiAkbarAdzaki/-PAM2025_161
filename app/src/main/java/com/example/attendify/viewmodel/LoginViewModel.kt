package com.example.attendify.viewmodel

import androidx.lifecycle.*
import com.example.attendify.repository.AuthRepository
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {

    private val repository = AuthRepository()

    private val _loginResult = MutableLiveData<Result<String>>()
    val loginResult: LiveData<Result<String>> = _loginResult

    fun login(email: String, password: String) {
        viewModelScope.launch {
            try {
                val response = repository.login(email, password)

                if (response.isSuccessful && response.body()?.token != null) {
                    _loginResult.postValue(
                        Result.success(response.body()!!.token)
                    )
                } else {
                    _loginResult.postValue(
                        Result.failure(Exception("Email atau password salah"))
                    )
                }
            } catch (e: Exception) {
                _loginResult.postValue(Result.failure(e))
            }
        }
    }
}
