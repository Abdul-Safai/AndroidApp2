package com.trios2025dej.androidapp2

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import com.trios2025dej.androidapp2.data.DrinkType
import com.trios2025dej.androidapp2.repo.CoffeeRepository
import com.trios2025dej.androidapp2.ui.MenuAdapter
import com.trios2025dej.androidapp2.cart.CartManager   // ✅ make sure this file exists
import java.math.RoundingMode

class MainActivity : AppCompatActivity() {

    private lateinit var recycler: RecyclerView
    private lateinit var btnHot: MaterialButton
    private lateinit var btnIced: MaterialButton
    private lateinit var btnSpecial: MaterialButton

    private lateinit var txtCartSummary: TextView
    private lateinit var btnViewCart: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setTheme(R.style.Theme_CoffeeApp) // your theme
        setContentView(R.layout.activity_main)

        // Toolbar
        val toolbar = findViewById<MaterialToolbar>(R.id.topAppBar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        // RecyclerView
        recycler = findViewById(R.id.menuList)
        recycler.layoutManager = LinearLayoutManager(this)

        // Filter buttons
        btnHot = findViewById(R.id.btnHot)
        btnIced = findViewById(R.id.btnIced)
        btnSpecial = findViewById(R.id.btnSpecial)

        // Cart bar
        txtCartSummary = findViewById(R.id.txtCartSummary)
        btnViewCart = findViewById(R.id.btnViewCart)

        // Default category: HOT
        setActiveFilter(DrinkType.HOT)
        loadCategory(DrinkType.HOT)

        // Button click listeners
        btnHot.setOnClickListener {
            setActiveFilter(DrinkType.HOT)
            loadCategory(DrinkType.HOT)
        }

        btnIced.setOnClickListener {
            setActiveFilter(DrinkType.ICED)
            loadCategory(DrinkType.ICED)
        }

        btnSpecial.setOnClickListener {
            setActiveFilter(DrinkType.SPECIAL)
            loadCategory(DrinkType.SPECIAL)
        }

        // View Cart button
        btnViewCart.setOnClickListener {
            val count = CartManager.getItems().size
            val total = CartManager.getTotal()
                .setScale(2, RoundingMode.HALF_UP)
                .toPlainString()

            if (count == 0) {
                Toast.makeText(this, "Your cart is empty", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(
                    this,
                    "Cart: $count item(s) • Total $$total",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        // Initial summary
        updateCartSummary()
    }

    private fun loadCategory(type: DrinkType) {
        val menu = CoffeeRepository.getMenu(type)

        recycler.adapter = MenuAdapter(menu) { item ->
            // 1) Add to cart
            CartManager.add(item)

            // 2) Build price text from BigDecimal
            val priceText = "$" + item.basePrice
                .setScale(2, RoundingMode.HALF_UP)
                .toPlainString()

            // 3) Show popup
            Toast.makeText(
                this,
                "Added to cart: ${item.displayName} – $priceText",
                Toast.LENGTH_SHORT
            ).show()

            // 4) Update bottom bar
            updateCartSummary()
        }
    }

    private fun updateCartSummary() {
        val count = CartManager.getItems().size
        val total = CartManager.getTotal()
            .setScale(2, RoundingMode.HALF_UP)
            .toPlainString()

        txtCartSummary.text =
            if (count == 0) {
                "No items selected"
            } else {
                "$count item(s) • Total $$total"
            }
    }

    private fun setActiveFilter(type: DrinkType) {
        // simple visual state: active = accent, others = chip background
        val accent = getColor(R.color.coffeeAccent)
        val chip = getColor(R.color.coffeeChipBg)

        when (type) {
            DrinkType.HOT -> {
                btnHot.setBackgroundColor(accent)
                btnIced.setBackgroundColor(chip)
                btnSpecial.setBackgroundColor(chip)
            }
            DrinkType.ICED -> {
                btnHot.setBackgroundColor(chip)
                btnIced.setBackgroundColor(accent)
                btnSpecial.setBackgroundColor(chip)
            }
            DrinkType.SPECIAL -> {
                btnHot.setBackgroundColor(chip)
                btnIced.setBackgroundColor(chip)
                btnSpecial.setBackgroundColor(accent)
            }
        }
    }
}
