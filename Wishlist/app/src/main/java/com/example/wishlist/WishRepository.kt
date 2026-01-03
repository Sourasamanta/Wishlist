package com.example.wishlist

import kotlinx.coroutines.flow.Flow

class WishRepository(private val wishDao: WishDAO) {

    suspend fun addAWish(wish: WishItem) = wishDao.addAWish(wish)
    suspend fun updateAWish(wish: WishItem) = wishDao.updateWish(wish)
    suspend fun deleteAWish(wish: WishItem) = wishDao.deleteWish(wish)
    fun getWishes(): Flow<List<WishItem>> = wishDao.getAllWishes()
    fun getAWishById(id: Long): Flow<WishItem> = wishDao.getAWish(id)
}
