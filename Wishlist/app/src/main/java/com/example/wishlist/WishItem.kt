package com.example.wishlist

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "wish-table")
data class WishItem(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    @ColumnInfo(name = "title")
    var title: String = "",
    @ColumnInfo(name = "description")
    var description: String = ""
)


object DummyWish{
    val wishList = listOf(
        WishItem(title="Google Watch 2",
            description =  "An android Watch"),
        WishItem(title = "Oculus Quest 2",
            description = "A VR headset for playing games"),
        WishItem(title = "A Sci-fi, Book",
            description= "A science friction book from any best seller"),
        WishItem(title = "Bean bag",
            description = "A comfy bean bag to substitute for a chair")
    )
}
