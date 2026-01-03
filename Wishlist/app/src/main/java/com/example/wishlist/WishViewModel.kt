package com.example.wishlist

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wishlist.Graph.wishRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class WishViewModel(private val WishRepository: WishRepository = Graph.wishRepository) : ViewModel() {

    var titleState by mutableStateOf("")
    var descriptionState by mutableStateOf("")

    fun onTitleChange(newStr: String) {
        titleState = newStr
    }

    fun onDescriptionChange(newStr: String) {
        descriptionState = newStr
    }

    var getAllWishes: Flow<List<WishItem>> = WishRepository.getWishes()

    fun loadWish(id: Long) {
        if (id == 0L) {
            // New item: reset fields
            titleState = ""
            descriptionState = ""
        } else {
            // Existing item: load from repository
            viewModelScope.launch {
                wishRepository.getAWishById(id).collect { wish ->
                    titleState = wish.title
                    descriptionState = wish.description
                }
            }
        }
    }


    init {
        viewModelScope.launch {
            getAllWishes = WishRepository.getWishes()
        }
    }

    fun addWish(wish: WishItem) {
        viewModelScope.launch(Dispatchers.IO) {
            WishRepository.addAWish(wish)

        }
    }

    fun updateAWish(wish: WishItem) {
        viewModelScope.launch(Dispatchers.IO) {
            WishRepository.updateAWish(wish)
        }
    }

    fun deleteAWish(wish: WishItem) {
        viewModelScope.launch(Dispatchers.IO) {
            WishRepository.deleteAWish(wish)
        }
    }
}
