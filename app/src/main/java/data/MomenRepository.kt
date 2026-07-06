package com.example.geomomentdiary.data

import androidx.lifecycle.LiveData

class MomenRepository(private val momenDao: MomenDao) {

    val allMomen: LiveData<List<Momen>> = momenDao.getAllMomen()

    suspend fun insert(momen: Momen): Long = momenDao.insert(momen)
    suspend fun update(momen: Momen) = momenDao.update(momen)
    suspend fun delete(momen: Momen) = momenDao.delete(momen)
    fun getMomenById(id: Int): LiveData<Momen> = momenDao.getMomenById(id)
}