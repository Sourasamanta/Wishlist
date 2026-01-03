package com.example.wishlist

import androidx.room.Database
import androidx.room.RoomDatabase
@Database(
    entities = [WishItem::class],
    version = 1,
    exportSchema = false
)

abstract class WishDb : RoomDatabase() {
    abstract fun WishDAO(): WishDAO
}