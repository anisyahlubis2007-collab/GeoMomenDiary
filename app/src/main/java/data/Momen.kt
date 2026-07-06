package com.example.geomomentdiary.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "momen_table")
data class Momen(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val judul: String,
    val isiCatatan: String,
    val tanggal: Long,
    val fotoPath: String,
    val latitude: Double,
    val longitude: Double
)