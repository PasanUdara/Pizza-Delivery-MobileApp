package com.example.pizza

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CartAdapter(
    private val cartItems: List<CartItem>,
    private val onCartItemAction: (CartItem) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivPizza: ImageView = itemView.findViewById(R.id.iv_pizza)
        val tvPizzaName: TextView = itemView.findViewById(R.id.tv_pizza_name)
        val tvPizzaPrice: TextView = itemView.findViewById(R.id.tv_pizza_price)
        val tvQuantity: TextView = itemView.findViewById(R.id.tv_quantity)
        val btnDecrease: ImageButton = itemView.findViewById(R.id.btn_decrease)
        val btnIncrease: ImageButton = itemView.findViewById(R.id.btn_increase)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val cartItem = cartItems[position]
        
        holder.ivPizza.setImageResource(cartItem.imageResId)
        holder.tvPizzaName.text = cartItem.name
        holder.tvPizzaPrice.text = cartItem.price
        holder.tvQuantity.text = cartItem.quantity.toString()
        
        holder.btnDecrease.setOnClickListener {
            // Handle decrease quantity
            onCartItemAction(cartItem)
        }
        
        holder.btnIncrease.setOnClickListener {
            // Handle increase quantity
            onCartItemAction(cartItem)
        }
        
    }

    override fun getItemCount(): Int = cartItems.size
}







