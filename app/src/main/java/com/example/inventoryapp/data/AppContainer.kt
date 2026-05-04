package com.example.inventoryapp.data

import android.content.Context

/**
 * App container for Dependency injection.
 */
interface AppContainer {
    val itemsRepository: ItemsRepository
}

/**
 * Lớp cung cấp instance của [OfflineItemsRepository] cho toàn bộ ứng dụng
 */
class AppDataContainer(private val context: Context) : AppContainer {

    // Khởi tạo itemsRepository một cách lười biếng (lazy)
    override val itemsRepository: ItemsRepository by lazy {
        OfflineItemsRepository(InventoryDatabase.getDatabase(context).itemDao())
    }
}