package com.trios2025dej.androidapp2

import android.app.Activity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.trios2025dej.androidapp2.repo.CoffeeRepository
import com.trios2025dej.androidapp2.ui.DrinkAdapter

class MainActivity : Activity() {

    private lateinit var recyclerViewDrinks: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerViewDrinks = findViewById(R.id.recyclerViewDrinks)

        val drinks = CoffeeRepository.getAllDrinks()
        val adapter = DrinkAdapter(drinks)

        recyclerViewDrinks.layoutManager = LinearLayoutManager(this)
        recyclerViewDrinks.adapter = adapter
        recyclerViewDrinks.setHasFixedSize(true)
    }
}
