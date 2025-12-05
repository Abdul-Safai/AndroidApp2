package com.trios2025dej.androidapp2.data

import java.math.BigDecimal

data class CartItem(
    val drink: Drink,
    var quantity: Int = 1
) {
    val lineTotal: BigDecimal
        get() = drink.basePrice * BigDecimal(quantity)
}
