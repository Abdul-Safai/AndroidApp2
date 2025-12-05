package com.trios2025dej.androidapp2

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.trios2025dej.androidapp2.data.CartStore
import com.trios2025dej.androidapp2.data.Drink
import com.trios2025dej.androidapp2.data.DrinkType
import com.trios2025dej.androidapp2.repo.CoffeeRepository
import com.trios2025dej.androidapp2.ui.MenuAdapter
import java.math.RoundingMode

class MainActivity : AppCompatActivity() {

    private lateinit var recycler: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setTheme(R.style.Theme_CoffeeApp)
        setContentView(R.layout.activity_main)

        // Toolbar
        val toolbar = findViewById<MaterialToolbar>(R.id.topAppBar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        // RecyclerView
        recycler = findViewById(R.id.menuList)
        recycler.layoutManager = LinearLayoutManager(this)

        // Filter buttons
        val btnHot = findViewById<MaterialButton>(R.id.btnHot)
        val btnIced = findViewById<MaterialButton>(R.id.btnIced)
        val btnSpecial = findViewById<MaterialButton>(R.id.btnSpecial)

        // View Cart FAB
        val btnViewCart = findViewById<FloatingActionButton>(R.id.btnViewCart)

        // Default category: HOT
        loadCategory(DrinkType.HOT)

        btnHot.setOnClickListener {
            loadCategory(DrinkType.HOT)
        }

        btnIced.setOnClickListener {
            loadCategory(DrinkType.ICED)
        }

        btnSpecial.setOnClickListener {
            loadCategory(DrinkType.SPECIAL)
        }

        btnViewCart.setOnClickListener {
            val intent = Intent(this, CartActivity::class.java)
            startActivity(intent)
        }
    }

    private fun loadCategory(type: DrinkType) {
        val menu = CoffeeRepository.getMenu(type)

        recycler.adapter = MenuAdapter(menu) { drink: Drink ->
            // Add to cart
            CartStore.add(drink)

            val priceText = "$" + drink.basePrice
                .setScale(2, RoundingMode.HALF_UP)
                .toPlainString()

            Toast.makeText(
                this,
                "Added to cart: ${drink.displayName} – $priceText",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
