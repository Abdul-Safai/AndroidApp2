package com.trios2025dej.androidapp2.repo

import com.trios2025dej.androidapp2.R
import com.trios2025dej.androidapp2.data.DrinkType
import com.trios2025dej.androidapp2.data.MenuItem
import java.math.BigDecimal

object CoffeeRepository {

    // One master list with all drinks
    private val allMenu = listOf(
        // HOT
        MenuItem(
            id = 1,
            displayName = "Americano",
            basePrice = BigDecimal("2.49"),
            type = DrinkType.HOT,
            iconRes = R.drawable.ic_coffee   // use any icon that EXISTS
        ),
        MenuItem(
            id = 2,
            displayName = "Cappuccino",
            basePrice = BigDecimal("3.49"),
            type = DrinkType.HOT,
            iconRes = R.drawable.ic_coffee
        ),
        MenuItem(
            id = 3,
            displayName = "Latte",
            basePrice = BigDecimal("3.29"),
            type = DrinkType.HOT,
            iconRes = R.drawable.ic_coffee
        ),

        // ICED
        MenuItem(
            id = 4,
            displayName = "Iced Coffee",
            basePrice = BigDecimal("2.99"),
            type = DrinkType.ICED,
            iconRes = R.drawable.ic_coffee
        ),
        MenuItem(
            id = 5,
            displayName = "Iced Latte",
            basePrice = BigDecimal("3.59"),
            type = DrinkType.ICED,
            iconRes = R.drawable.ic_coffee
        ),
        MenuItem(
            id = 6,
            displayName = "Iced Caramel Macchiato",
            basePrice = BigDecimal("3.99"),
            type = DrinkType.ICED,
            iconRes = R.drawable.ic_coffee
        ),

        // SPECIAL
        MenuItem(
            id = 7,
            displayName = "Mocha Deluxe",
            basePrice = BigDecimal("4.29"),
            type = DrinkType.SPECIAL,
            iconRes = R.drawable.ic_coffee
        ),
        MenuItem(
            id = 8,
            displayName = "Hazelnut Dream",
            basePrice = BigDecimal("4.49"),
            type = DrinkType.SPECIAL,
            iconRes = R.drawable.ic_coffee
        ),
        MenuItem(
            id = 9,
            displayName = "Vanilla Cloud",
            basePrice = BigDecimal("4.19"),
            type = DrinkType.SPECIAL,
            iconRes = R.drawable.ic_coffee
        )
    )

    // Filter by DrinkType
    fun getMenu(type: DrinkType): List<MenuItem> {
        return allMenu.filter { it.type == type }
    }
}
