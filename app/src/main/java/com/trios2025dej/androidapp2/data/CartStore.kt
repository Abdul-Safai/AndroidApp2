// app/src/main/java/com/trios2025dej/androidapp2/data/CartStore.kt
package com.trios2025dej.androidapp2.data

import java.math.BigDecimal

object CartStore {

    // internal list of cart items
    private val items = mutableListOf<CartItem>()

    fun add(drink: Drink) {
        val existing = items.firstOrNull { it.drink.id == drink.id }
        if (existing != null) {
            existing.quantity++
        } else {
            items.add(CartItem(drink, 1))
        }
    }

    fun remove(drink: Drink) {
        val existing = items.firstOrNull { it.drink.id == drink.id }
        if (existing != null) {
            existing.quantity--
            if (existing.quantity <= 0) {
                items.remove(existing)
            }
        }
    }

    // ✅ This is what CartAdapter.refreshFromStore() uses
    fun getItems(): MutableList<CartItem> = items

    fun clear() {
        items.clear()
    }

    fun total(): BigDecimal =
        items.fold(BigDecimal.ZERO) { acc, item -> acc + item.lineTotal }
}
