package com.trios2025dej.androidapp2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.trios2025dej.androidapp2.data.CartStore
import com.trios2025dej.androidapp2.ui.CartAdapter
import java.math.RoundingMode

class CartActivity : AppCompatActivity() {

    private lateinit var recycler: RecyclerView
    private lateinit var txtTotal: TextView
    private lateinit var btnCheckout: Button
    private lateinit var btnClearCart: Button
    private lateinit var btnAddMore: Button
    private lateinit var cartAdapter: CartAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        recycler = findViewById(R.id.cartList)
        txtTotal = findViewById(R.id.txtCartTotal)
        btnCheckout = findViewById(R.id.btnCheckout)
        btnClearCart = findViewById(R.id.btnClearCart)
        btnAddMore = findViewById(R.id.btnAddMore)

        recycler.layoutManager = LinearLayoutManager(this)

        cartAdapter = CartAdapter(CartStore.getItems()) {
            updateTotal()
        }
        recycler.adapter = cartAdapter

        updateTotal()

        // ✅ Checkout → PaymentActivity
        btnCheckout.setOnClickListener {
            val totalText = txtTotal.text.toString()
            val intent = Intent(this, PaymentActivity::class.java)
            intent.putExtra("cart_total", totalText)
            startActivity(intent)
        }

        // ✅ Clear cart & go back to main
        btnClearCart.setOnClickListener {
            CartStore.clear()              // empty the cart data
            cartAdapter.notifyDataSetChanged()  // tell adapter data changed (optional since we finish)
            finish()                       // back to MainActivity
        }

        // ✅ Just go back to main to add more items
        btnAddMore.setOnClickListener {
            finish()
        }
    }

    private fun updateTotal() {
        val total = CartStore.getTotal()
        val totalText = "$" + total
            .setScale(2, RoundingMode.HALF_UP)
            .toPlainString()

        txtTotal.text = "Total: $totalText"
    }
}
