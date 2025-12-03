package com.trios2025dej.androidapp2.data

/** Simple model for one drink item. */
data class CoffeeDrink(
    val name: String,
    val description: String,
    val price: Double,
    val type: DrinkType
)
