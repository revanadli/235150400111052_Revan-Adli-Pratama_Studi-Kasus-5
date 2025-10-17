package com.filkom.mycv2

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class AuthViewModel : ViewModel() {
    var nim by mutableStateOf("")
        private set

    var nama by mutableStateOf("")
        private set

    var email by mutableStateOf("")
        private set

    var alamat by mutableStateOf("")
        private set

    fun onNimChange(newNim: String) {
        nim = newNim
    }

    fun onNamaChange(newNama: String) {
        nama = newNama
    }

    fun onEmailChange(newEmail: String) {
        email = newEmail
    }

    fun onAlamatChange(newAlamat: String) {
        alamat = newAlamat
    }
}