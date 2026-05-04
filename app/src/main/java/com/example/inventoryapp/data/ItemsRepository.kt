package com.example.inventoryapp.data

import kotlinx.coroutines.flow.Flow

/**
 * Repository cung cấp các phương thức insert, update, delete, và retrieve [Item] từ một nguồn dữ liệu.
 */
interface ItemsRepository {
    fun getAllItemsStream(): Flow<List<Item>>
    fun getItemStream(id: Int): Flow<Item?>
    suspend fun insertItem(item: Item)
    suspend fun deleteItem(item: Item)
    suspend fun updateItem(item: Item)
}