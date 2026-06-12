package com.gdg.pomodorotec.model

data class ClothingItem(
    val id: Int,
    val name: String,
    val category: String,
    val storeName: String,
    val storeType: String,
    val price: Double,
    val location: String,
    val description: String,
    val url: String,
    val isFavorite: Boolean = false
)
