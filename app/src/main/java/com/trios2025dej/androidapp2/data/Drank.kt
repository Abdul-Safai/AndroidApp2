package com.trios2025dej.androidapp2.data

import java.math.BigDecimal

data class Drink(
    val id: Int,
    val displayName: String,
    val basePrice: BigDecimal,
    val iconResId: Int,
    val type: DrinkType
)
