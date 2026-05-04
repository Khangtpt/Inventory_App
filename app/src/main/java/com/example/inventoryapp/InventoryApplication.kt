package com.example.inventoryapp

import android.app.Application
import com.example.inventoryapp.data.AppContainer
import com.example.inventoryapp.data.AppDataContainer

class InventoryApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        // Khởi tạo container khi ứng dụng vừa chạy
        container = AppDataContainer(this)
    }
}