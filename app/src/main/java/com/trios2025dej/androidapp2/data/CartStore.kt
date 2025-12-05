package com.trios2025dej.androidapp2.data

import java.math.BigDecimal

object CartStore {

    private val items = mutableListOf<Drink>()

    fun add(drink: Drink) {
        items.add(drink)
    }

    fun getItems(): MutableList<Drink> = items

    fun remove(drink: Drink) {
        items.remove(drink)
    }

    fun clear() {
        items.clear()
    }

    fun getTotal(): BigDecimal {
        return items.fold(BigDecimal.ZERO) { acc, drink ->
            acc + drink.basePrice  // ⬅️ uses your real price field
        }
    }
}
