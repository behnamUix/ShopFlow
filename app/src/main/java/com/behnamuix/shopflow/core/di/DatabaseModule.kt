package com.behnamuix.shopflow.core.di

import android.content.Context
import androidx.room.Room
import com.behnamuix.shopflow.core.database.ShopFlowDatabase
import com.behnamuix.shopflow.core.database.dao.CartDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideShopFlowDatabase(
        @ApplicationContext context: Context
    ): ShopFlowDatabase {
        return Room.databaseBuilder(
            context,
            ShopFlowDatabase::class.java,
            "shopflow_db"
        ).fallbackToDestructiveMigration().build()
    }

    @Provides
    @Singleton
    fun provideCartDao(database: ShopFlowDatabase): CartDao {
        return database.cartDao()
    }
}
