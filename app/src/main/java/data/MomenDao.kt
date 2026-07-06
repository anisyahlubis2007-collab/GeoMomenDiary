package com.example.geomomentdiary.data

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface MomenDao {

    @Insert
    suspend fun insert(momen: Momen): Long

    @Update
    suspend fun update(momen: Momen)

    @Delete
    suspend fun delete(momen: Momen)

    @Query("SELECT * FROM momen_table ORDER BY tanggal DESC")
    fun getAllMomen(): LiveData<List<Momen>>

    @Query("SELECT * FROM momen_table WHERE id = :id")
    fun getMomenById(id: Int): LiveData<Momen>
}