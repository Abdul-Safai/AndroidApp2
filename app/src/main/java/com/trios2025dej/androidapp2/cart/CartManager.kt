package com.trios2025dej.androidapp2.cart

import com.trios2025dej.androidapp2.data.MenuItem   // or DrinkItem, match your actual data class
import java.math.BigDecimal

object CartManager {

    private val items = mutableListOf<MenuItem>()

    fun add(item: MenuItem) {
        items.add(item)
    }

    fun clear() {
        items.clear()
    }

    fun getItems(): List<MenuItem> = items.toList()

    fun getTotal(): BigDecimal {
        return items.fold(BigDecimal.ZERO) { acc, item ->
            acc + item.basePrice
        }
    }
}
