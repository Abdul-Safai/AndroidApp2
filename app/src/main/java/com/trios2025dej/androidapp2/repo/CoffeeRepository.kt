package com.trios2025dej.androidapp2.repo

import com.trios2025dej.androidapp2.R
import com.trios2025dej.androidapp2.data.Drink
import com.trios2025dej.androidapp2.data.DrinkType
import java.math.BigDecimal

object CoffeeRepository {

    // Simple menu – all using ic_coffee so we don’t create missing drawables
    private val allDrinks = listOf(
        // HOT
        Drink(
            id = 1,
            displayName = "Americano",
            basePrice = BigDecimal("2.49"),
            iconResId = R.drawable.ic_coffee,
            type = DrinkType.HOT
        ),
        Drink(
            id = 2,
            displayName = "Cappuccino",
            basePrice = BigDecimal("3.29"),
            iconResId = R.drawable.ic_coffee,
            type = DrinkType.HOT
        ),
        Drink(
            id = 3,
            displayName = "Latte",
            basePrice = BigDecimal("3.49"),
            iconResId = R.drawable.ic_coffee,
            type = DrinkType.HOT
        ),

        // ICED
        Drink(
            id = 4,
            displayName = "Iced Coffee",
            basePrice = BigDecimal("2.99"),
            iconResId = R.drawable.ic_coffee,
            type = DrinkType.ICED
        ),
        Drink(
            id = 5,
            displayName = "Iced Latte",
            basePrice = BigDecimal("3.79"),
            iconResId = R.drawable.ic_coffee,
            type = DrinkType.ICED
        ),
        Drink(
            id = 6,
            displayName = "Iced Caramel",
            basePrice = BigDecimal("3.99"),
            iconResId = R.drawable.ic_coffee,
            type = DrinkType.ICED
        ),

        // SPECIALS
        Drink(
            id = 7,
            displayName = "Mocha Deluxe",
            basePrice = BigDecimal("4.29"),
            iconResId = R.drawable.ic_coffee,
            type = DrinkType.SPECIAL
        ),
        Drink(
            id = 8,
            displayName = "Hazelnut Dream",
            basePrice = BigDecimal("4.49"),
            iconResId = R.drawable.ic_coffee,
            type = DrinkType.SPECIAL
        ),
        Drink(
            id = 9,
            displayName = "Vanilla Cloud",
            basePrice = BigDecimal("4.39"),
            iconResId = R.drawable.ic_coffee,
            type = DrinkType.SPECIAL
        )
    )

    fun getMenu(type: DrinkType? = null): List<Drink> {
        return if (type == null) {
            allDrinks
        } else {
            allDrinks.filter { it.type == type }
        }
    }
}
