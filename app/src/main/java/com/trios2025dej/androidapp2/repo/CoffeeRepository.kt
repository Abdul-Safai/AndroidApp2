package com.trios2025dej.androidapp2.repo

import com.trios2025dej.androidapp2.data.CoffeeDrink
import com.trios2025dej.androidapp2.data.DrinkType

/** Hard-coded menu list for the RecyclerView. */
object CoffeeRepository {

    fun getAllDrinks(): List<CoffeeDrink> = listOf(
        CoffeeDrink(
            name = "Original Blend Coffee",
            description = "Classic hot brewed coffee.",
            price = 2.19,
            type = DrinkType.COFFEE
        ),
        CoffeeDrink(
            name = "Dark Roast Coffee",
            description = "Bold and rich roast.",
            price = 2.39,
            type = DrinkType.COFFEE
        ),
        CoffeeDrink(
            name = "French Vanilla",
            description = "Sweet and creamy specialty coffee.",
            price = 3.29,
            type = DrinkType.SPECIALTY
        ),
        CoffeeDrink(
            name = "Iced Capp",
            description = "Blended frozen coffee drink.",
            price = 3.99,
            type = DrinkType.SPECIALTY
        ),
        CoffeeDrink(
            name = "Steeped Tea",
            description = "Freshly steeped tea.",
            price = 2.09,
            type = DrinkType.TEA
        ),
        CoffeeDrink(
            name = "Green Tea",
            description = "Light and refreshing green tea.",
            price = 2.19,
            type = DrinkType.TEA
        )
    )
}
