package com.example.inventoryapp.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.inventoryapp.data.Item
import com.example.inventoryapp.data.ItemDao

/**
 * Lớp Database với một đối tượng Instance duy nhất (Singleton).
 */
@Database(entities = [Item::class], version = 1, exportSchema = false)
abstract class InventoryDatabase : RoomDatabase() {

    // Cho phép Database biết về DAO của bạn
    abstract fun itemDao(): ItemDao

    companion object {
        @Volatile
        private var Instance: InventoryDatabase? = null

        fun getDatabase(context: Context): InventoryDatabase {
            // Nếu Instance không null thì trả về nó, ngược lại thì tạo một database instance mới.
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context,
                    InventoryDatabase::class.java,
                    "item_database"
                )
                    .build()
                    .also { Instance = it }
            }
        }
    }
}