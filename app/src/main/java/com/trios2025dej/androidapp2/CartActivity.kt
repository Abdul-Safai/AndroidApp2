// app/src/main/java/com/trios2025dej/androidapp2/CartActivity.kt
package com.trios2025dej.androidapp2

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.trios2025dej.androidapp2.data.CartStore
import com.trios2025dej.androidapp2.ui.CartAdapter
import java.math.RoundingMode

class CartActivity : AppCompatActivity() {

    private lateinit var txtCartTotal: TextView
    private lateinit var recycler: RecyclerView
    private lateinit var adapter: CartAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        txtCartTotal = findViewById(R.id.txtCartTotal)
        recycler = findViewById(R.id.cartList)
        recycler.layoutManager = LinearLayoutManager(this)

        // ✅ use CartStore.getItems(), not CartStore.items
        val items = CartStore.getItems()

        adapter = CartAdapter(items) {
            updateTotal()
        }
        recycler.adapter = adapter

        updateTotal()

        val btnCheckout = findViewById<MaterialButton>(R.id.btnCheckout)
        val btnClear = findViewById<MaterialButton>(R.id.btnClearCart)

        btnCheckout.setOnClickListener {
            // Later you can navigate to a confirmation screen.
            // For now, just close the cart screen:
            finish()
        }

        btnClear.setOnClickListener {
            CartStore.clear()
            adapter.notifyDataSetChanged()
            updateTotal()
        }
    }

    private fun updateTotal() {
        val totalText = CartStore.total()
            .setScale(2, RoundingMode.HALF_UP)
            .toPlainString()

        txtCartTotal.text = "Total: $$totalText"
    }
}
