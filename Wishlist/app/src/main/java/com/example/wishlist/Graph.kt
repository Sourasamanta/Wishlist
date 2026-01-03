package com.example.wishlist

import android.content.Context
import androidx.room.Room

object Graph {
    lateinit var db: WishDb
    val wishRepository by lazy {
        WishRepository(wishDao = db.WishDAO())
    }

    fun provide(context: Context){
        db = Room.databaseBuilder(context, WishDb::class.java, "wishlist.db").build()
    }
}