package com.example.wishlist

sealed class Screen(val obj : String){
    object home: Screen(obj ="Home")
    object add: Screen(obj = "Add")
}