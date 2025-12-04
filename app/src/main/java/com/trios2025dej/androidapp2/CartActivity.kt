package com.trios2025dej.androidapp2

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.widget.TextView
import com.trios2025dej.androidapp2.cart.CartManager
import com.trios2025dej.androidapp2.ui.CartAdapter
import java.math.RoundingMode

class CartActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        val recycler = findViewById<RecyclerView>(R.id.cartList)
        val totalText = findViewById<TextView>(R.id.txtTotal)

        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = CartAdapter(CartManager.getItems())

        val total = CartManager.getTotal()
            .setScale(2, RoundingMode.HALF_UP)
            .toPlainString()

        totalText.text = "Total: $$total"
    }
}
