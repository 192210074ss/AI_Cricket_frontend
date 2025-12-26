package com.example.aisports.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aisports.api.ApiClient
import com.example.aisports.api.UserRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class AuthState(
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val error: String? = null,
    val userId: Int? = null,
    val userEmail: String? = null
)

class AuthViewModel : ViewModel() {
    private val _authState = MutableStateFlow(AuthState())
    val authState: StateFlow<AuthState> = _authState
    
    fun createUser(name: String, email: String, phone: String, password: String) {
        viewModelScope.launch {
            _authState.value = _authState.value.copy(isLoading = true, error = null)
            
            try {
                val response = ApiClient.service.createUser(
                    UserRequest(
                        email = email,
                        name = name,
                        phone = phone,
                        role = "player"
                    )
                )
                
                if (response.isSuccessful && response.body()?.success == true) {
                    val userData = response.body()?.data
                    _authState.value = _authState.value.copy(
                        isLoading = false,
                        isSuccess = true,
                        userId = userData?.id,
                        userEmail = userData?.email ?: email
                    )
                } else {
                    val errorMsg = response.body()?.message ?: response.message() ?: "Failed to create account"
                    _authState.value = _authState.value.copy(
                        isLoading = false,
                        error = errorMsg
                    )
                }
            } catch (e: Exception) {
                // If network fails, allow user to skip and continue
                _authState.value = _authState.value.copy(
                    isLoading = false,
                    error = "Network error: ${e.message}. You can skip and continue.",
                    isSuccess = false // Don't auto-navigate on error
                )
            }
        }
    }
    
    fun resetState() {
        _authState.value = AuthState()
    }
}

