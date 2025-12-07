package com.example.pizza

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView

class PizzaDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pizza_detail)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        val ivPizza = findViewById<ImageView>(R.id.iv_pizza)
        val tvPizzaName = findViewById<TextView>(R.id.tv_pizza_name)
        val tvPizzaPrice = findViewById<TextView>(R.id.tv_pizza_price)
        val btnAddToCart = findViewById<Button>(R.id.btn_add_to_cart)

        // Get pizza data from intent
        val pizzaName = intent.getStringExtra("pizza_name") ?: "Pizza"
        val pizzaPrice = intent.getStringExtra("pizza_price") ?: "$0.00"
        val pizzaDescription = intent.getStringExtra("pizza_description") ?: ""
        val pizzaImage = intent.getIntExtra("pizza_image", R.drawable.pizza_margherita)

        // Set data to views
        ivPizza.setImageResource(pizzaImage)
        tvPizzaName.text = pizzaName
        tvPizzaPrice.text = pizzaPrice

        // Setup toolbar
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        toolbar.setNavigationOnClickListener {
            onBackPressed()
        }

        btnAddToCart.setOnClickListener {
            // For demo purposes, navigate to cart
            val intent = Intent(this, CartActivity::class.java)
            startActivity(intent)
        }
    }
}







