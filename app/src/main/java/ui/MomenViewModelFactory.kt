package com.example.geomomentdiary.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.geomomentdiary.data.MomenRepository

class MomenViewModelFactory(private val repository: MomenRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MomenViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MomenViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}