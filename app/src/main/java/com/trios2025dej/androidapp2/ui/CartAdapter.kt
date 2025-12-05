package com.trios2025dej.androidapp2.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.trios2025dej.androidapp2.R
import com.trios2025dej.androidapp2.data.CartStore
import com.trios2025dej.androidapp2.data.Drink
import java.math.RoundingMode

class CartAdapter(
    private val items: MutableList<Drink>,
    private val onCartUpdated: () -> Unit     // notify total change
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.txtCartItemName)
        val details: TextView = view.findViewById(R.id.txtCartItemDetails)
        val btnRemove: Button = view.findViewById(R.id.btnRemoveItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.cart_item_row, parent, false)
        return CartViewHolder(view)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val drink = items[position]

        holder.name.text = drink.displayName

        val priceText = drink.basePrice
            .setScale(2, RoundingMode.HALF_UP)
            .toPlainString()

        holder.details.text = "Qty: 1   $$priceText"

        // Remove item button
        holder.btnRemove.setOnClickListener {
            CartStore.remove(drink)
            notifyItemRemoved(position)
            notifyItemRangeChanged(position, itemCount)
            onCartUpdated()
        }
    }
}
