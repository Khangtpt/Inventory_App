package com.example.inventoryapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Lớp Entity đại diện cho một bảng trong cơ sở dữ liệu.
 */
@Entity(tableName = "items")
data class Item(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val price: Double,
    val quantity: Int
)