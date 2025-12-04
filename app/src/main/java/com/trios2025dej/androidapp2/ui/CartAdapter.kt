package com.trios2025dej.androidapp2.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.trios2025dej.androidapp2.R
import com.trios2025dej.androidapp2.data.MenuItem
import java.math.RoundingMode

class CartAdapter(private val items: List<MenuItem>) :
    RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.cartImg)
        val name: TextView = view.findViewById(R.id.cartName)
        val price: TextView = view.findViewById(R.id.cartPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.cart_item_row, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = items[position]

        // 🔥 FIX HERE — use iconRes instead of imageRes
        holder.img.setImageResource(item.iconRes)

        holder.name.text = item.displayName
        holder.price.text = "$" + item.basePrice
            .setScale(2, RoundingMode.HALF_UP)
            .toPlainString()
    }

    override fun getItemCount(): Int = items.size
}
