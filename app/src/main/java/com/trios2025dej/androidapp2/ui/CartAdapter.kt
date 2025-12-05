package com.trios2025dej.androidapp2.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.trios2025dej.androidapp2.R
import com.trios2025dej.androidapp2.data.CartItem
import com.trios2025dej.androidapp2.data.CartStore
import java.math.RoundingMode

class CartAdapter(
    private val items: MutableList<CartItem>,
    private val onCartChanged: () -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    inner class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val imgIcon: ImageView = itemView.findViewById(R.id.imgCartIcon)
        private val txtName: TextView = itemView.findViewById(R.id.txtCartName)
        private val txtQty: TextView = itemView.findViewById(R.id.txtCartQty)
        private val txtLineTotal: TextView = itemView.findViewById(R.id.txtCartLineTotal)
        private val btnMinus: ImageButton = itemView.findViewById(R.id.btnCartMinus)
        private val btnPlus: ImageButton = itemView.findViewById(R.id.btnCartPlus)

        fun bind(cartItem: CartItem) {
            val drink = cartItem.drink

            imgIcon.setImageResource(drink.iconResId)
            txtName.text = drink.displayName
            txtQty.text = cartItem.quantity.toString()

            val priceText = "$" + cartItem.lineTotal
                .setScale(2, RoundingMode.HALF_UP)
                .toPlainString()
            txtLineTotal.text = priceText

            btnPlus.setOnClickListener {
                CartStore.add(drink)
                refreshFromStore()
            }

            btnMinus.setOnClickListener {
                CartStore.remove(drink)
                refreshFromStore()
            }
        }
    }

    private fun refreshFromStore() {
        val latestItems = CartStore.getItems()
        items.clear()
        items.addAll(latestItems)
        notifyDataSetChanged()
        onCartChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.cart_item_row, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}
