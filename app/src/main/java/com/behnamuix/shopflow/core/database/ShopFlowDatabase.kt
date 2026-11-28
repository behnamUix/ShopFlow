package com.behnamuix.shopflow.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.behnamuix.shopflow.core.database.dao.CartDao
import com.behnamuix.shopflow.core.database.entity.CartEntity

@Database(entities = [CartEntity::class], version = 1, exportSchema = false)
abstract class ShopFlowDatabase : RoomDatabase() {
    abstract fun cartDao(): CartDao
}
