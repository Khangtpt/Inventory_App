package com.example.inventoryapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.inventoryapp.data.Item
import com.example.inventoryapp.data.ItemsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class InventoryViewModel(private val itemsRepository: ItemsRepository) : ViewModel() {

    // Lấy danh sách Item từ database và tự động cập nhật lên UI
    val itemList: StateFlow<List<Item>> =
        itemsRepository.getAllItemsStream().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
            initialValue = listOf()
        )

    // Hàm gọi khi nhấn nút "Lưu"
    fun saveItem(name: String, price: Double, quantity: Int) {
        viewModelScope.launch {
            val newItem = Item(name = name, price = price, quantity = quantity)
            itemsRepository.insertItem(newItem)
        }
    }

    companion object {
        private const val TIMEOUT_MILLIS = 5_000L

        // Factory để khởi tạo ViewModel và truyền Repository vào
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as InventoryApplication)
                InventoryViewModel(application.container.itemsRepository)
            }
        }
    }
}