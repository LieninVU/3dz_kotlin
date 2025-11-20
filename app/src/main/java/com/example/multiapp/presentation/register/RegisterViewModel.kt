package com.example.multiapp.presentation.register

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.multiapp.domain.usecase.RegisterUserUseCase
import kotlinx.coroutines.launch

class RegisterViewModel(private val registerUserUseCase: RegisterUserUseCase) : ViewModel() {

    private val _registrationState = MutableLiveData<Result<Unit>>()
    val registrationState: LiveData<Result<Unit>> = _registrationState

    fun onRegisterClicked(email: String, password: String) {
        viewModelScope.launch {
            val result = registerUserUseCase(email, password)
            _registrationState.postValue(result)
        }
    }
}
