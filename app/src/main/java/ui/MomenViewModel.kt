package com.example.geomomentdiary.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.geomomentdiary.data.Momen
import com.example.geomomentdiary.data.MomenRepository
import kotlinx.coroutines.launch

class MomenViewModel(private val repository: MomenRepository) : ViewModel() {

    val allMomen: LiveData<List<Momen>> = repository.allMomen

    fun insert(momen: Momen) = viewModelScope.launch { repository.insert(momen) }
    fun update(momen: Momen) = viewModelScope.launch { repository.update(momen) }
    fun delete(momen: Momen) = viewModelScope.launch { repository.delete(momen) }
    fun getMomenById(id: Int): LiveData<Momen> = repository.getMomenById(id)
}