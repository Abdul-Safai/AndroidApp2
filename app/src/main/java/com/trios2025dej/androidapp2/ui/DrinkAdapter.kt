package com.trios2025dej.androidapp2.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.trios2025dej.androidapp2.R
import com.trios2025dej.androidapp2.data.CoffeeDrink
import com.trios2025dej.androidapp2.data.DrinkType

class DrinkAdapter(
    drinks: List<CoffeeDrink>
) : ListAdapter<CoffeeDrink, DrinkAdapter.DrinkViewHolder>(DrinkDiffCallback) {

    init {
        submitList(drinks)
    }

    class DrinkViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val txtName: TextView = itemView.findViewById(R.id.txtDrinkName)
        private val txtType: TextView = itemView.findViewById(R.id.txtDrinkType)
        private val txtPrice: TextView = itemView.findViewById(R.id.txtDrinkPrice)

        fun bind(drink: CoffeeDrink) {
            txtName.text = drink.name
            txtType.text = when (drink.type) {
                DrinkType.COFFEE -> "Coffee"
                DrinkType.TEA -> "Tea"
                DrinkType.SPECIALTY -> "Specialty"
            }
            txtPrice.text = String.format("$%.2f", drink.price)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DrinkViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_coffee_drink, parent, false)
        return DrinkViewHolder(view)
    }

    override fun onBindViewHolder(holder: DrinkViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    private object DrinkDiffCallback : DiffUtil.ItemCallback<CoffeeDrink>() {
        override fun areItemsTheSame(oldItem: CoffeeDrink, newItem: CoffeeDrink): Boolean =
            oldItem.name == newItem.name

        override fun areContentsTheSame(oldItem: CoffeeDrink, newItem: CoffeeDrink): Boolean =
            oldItem == newItem
    }
}
