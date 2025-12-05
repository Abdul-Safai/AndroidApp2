package com.trios2025dej.androidapp2.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.trios2025dej.androidapp2.R
import com.trios2025dej.androidapp2.data.Drink
import java.math.RoundingMode

class MenuAdapter(
    private val items: List<Drink>,
    private val onItemClick: (Drink) -> Unit
) : RecyclerView.Adapter<MenuAdapter.MenuViewHolder>() {

    inner class MenuViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val imgIcon: ImageView = itemView.findViewById(R.id.imgIcon)
        private val txtName: TextView = itemView.findViewById(R.id.txtName)
        private val txtPrice: TextView = itemView.findViewById(R.id.txtPrice)

        fun bind(drink: Drink) {
            imgIcon.setImageResource(drink.iconResId)
            txtName.text = drink.displayName

            val priceText = "$" + drink.basePrice
                .setScale(2, RoundingMode.HALF_UP)
                .toPlainString()
            txtPrice.text = priceText

            itemView.setOnClickListener {
                onItemClick(drink)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MenuViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.menu_item, parent, false)
        return MenuViewHolder(view)
    }

    override fun onBindViewHolder(holder: MenuViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}
