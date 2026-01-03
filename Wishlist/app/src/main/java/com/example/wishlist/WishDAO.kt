package com.example.wishlist

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
abstract class WishDAO {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    abstract fun addAWish(wish: WishItem)

    @Update
    abstract fun updateWish(wish: WishItem)

    @Delete
    abstract fun deleteWish(wish: WishItem)

    @Query("SELECT * FROM `wish-table`")
    abstract fun getAllWishes(): Flow<List<WishItem>>

    @Query("SELECT * FROM `wish-table` WHERE id = :id")
    abstract fun getAWish(id: Long): Flow<WishItem>
}
