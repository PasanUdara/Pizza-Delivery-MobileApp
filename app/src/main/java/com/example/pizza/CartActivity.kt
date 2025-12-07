package com.example.pizza

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.widget.Button
import android.widget.TextView

class CartActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        val rvCartItems = findViewById<RecyclerView>(R.id.rv_cart_items)
        val tvSubtotal = findViewById<TextView>(R.id.tv_subtotal)
        val tvTotal = findViewById<TextView>(R.id.tv_total)
        val btnCheckout = findViewById<Button>(R.id.btn_checkout)

        // Setup toolbar
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        toolbar.setNavigationOnClickListener {
            onBackPressed()
        }

        // Setup RecyclerView
        rvCartItems.layoutManager = LinearLayoutManager(this)
        val cartAdapter = CartAdapter(getCartItems()) { cartItem ->
            // Handle cart item actions
        }
        rvCartItems.adapter = cartAdapter

        // Set totals
        val subtotal = 24.0
        val deliveryFee = 2.0
        val total = subtotal + deliveryFee

        tvSubtotal.text = "$${subtotal.toInt()}.00"
        tvTotal.text = "$${total.toInt()}.00"

        btnCheckout.setOnClickListener {
            val intent = Intent(this, CheckoutActivity::class.java)
            startActivity(intent)
        }
    }

    private fun getCartItems(): List<CartItem> {
        return listOf(
            CartItem("Margherita", "Rs8000.00", R.drawable.p2, 1),
            CartItem("Pepperoni", "Rs1000.00", R.drawable.p3, 1),
            CartItem("Veggie Supreme", "Rs9000.00", R.drawable.p4, 1)
        )
    }
}

data class CartItem(
    val name: String,
    val price: String,
    val imageResId: Int,
    val quantity: Int
)







