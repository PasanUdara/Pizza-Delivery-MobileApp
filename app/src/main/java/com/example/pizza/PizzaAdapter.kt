package com.example.pizza

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PizzaAdapter(
    private val pizzas: List<Pizza>,
    private val onPizzaClick: (Pizza) -> Unit
) : RecyclerView.Adapter<PizzaAdapter.PizzaViewHolder>() {

    private val likedPositions = mutableSetOf<Int>()

    class PizzaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivPizza: ImageView = itemView.findViewById(R.id.iv_pizza)
        val tvPizzaName: TextView = itemView.findViewById(R.id.tv_pizza_name)
        val tvPizzaDescription: TextView = itemView.findViewById(R.id.tv_pizza_description)
        val tvPizzaPrice: TextView = itemView.findViewById(R.id.tv_pizza_price)
        val btnAddToCart: Button = itemView.findViewById(R.id.btn_add_to_cart)
        val btnLike: ImageButton = itemView.findViewById(R.id.btn_like)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PizzaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pizza, parent, false)
        return PizzaViewHolder(view)
    }

    override fun onBindViewHolder(holder: PizzaViewHolder, position: Int) {
        val pizza = pizzas[position]

        holder.ivPizza.setImageResource(pizza.imageResId)
        holder.tvPizzaName.text = pizza.name
        holder.tvPizzaDescription.text = pizza.description
        holder.tvPizzaPrice.text = pizza.price

        val liked = likedPositions.contains(position)
        holder.btnLike.setImageResource(if (liked) R.drawable.ic_favorite_filled else R.drawable.ic_favorite_border)

        holder.itemView.setOnClickListener { onPizzaClick(pizza) }
        holder.btnAddToCart.setOnClickListener { onPizzaClick(pizza) }
        holder.btnLike.setOnClickListener {
            if (likedPositions.contains(position)) likedPositions.remove(position) else likedPositions.add(position)
            notifyItemChanged(position)
        }
    }

    override fun getItemCount(): Int = pizzas.size
}





