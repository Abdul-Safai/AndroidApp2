package com.trios2025dej.androidapp2.data

import java.math.BigDecimal

// Category of drink (teacher style)
enum class DrinkType {
    HOT,
    ICED,
    SPECIAL
}

// You can keep these if teacher uses them later
enum class Size {
    SMALL, MEDIUM, LARGE
}

enum class Extra {
    EXTRA_SHOT, OAT_MILK, SYRUP
}

// Main model used by adapter + repository
data class MenuItem(
    val id: Int,
    val displayName: String,
    val basePrice: BigDecimal,
    val type: DrinkType,
    val iconRes: Int
)
