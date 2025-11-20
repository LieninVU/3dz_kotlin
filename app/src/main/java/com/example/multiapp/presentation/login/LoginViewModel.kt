package com.example.multiapp.presentation.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.multiapp.domain.usecase.LoginUserUseCase
import kotlinx.coroutines.launch

class LoginViewModel(private val loginUserUseCase: LoginUserUseCase) : ViewModel() {

    private val _loginState = MutableLiveData<Result<Unit>>()
    val loginState: LiveData<Result<Unit>> = _loginState

    fun onLoginClicked(email: String, password: String) {
        viewModelScope.launch {
            val result = loginUserUseCase(email, password)
            _loginState.postValue(result)
        }
    }
}