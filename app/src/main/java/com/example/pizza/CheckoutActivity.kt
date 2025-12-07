package com.example.pizza

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import android.widget.Button
import android.widget.Toast

class CheckoutActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checkout)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        val btnPlaceOrder = findViewById<Button>(R.id.btn_place_order)

        // Setup toolbar
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        toolbar.setNavigationOnClickListener {
            onBackPressed()
        }

        btnPlaceOrder.setOnClickListener {
            // For demo purposes, show success message and navigate back
            Toast.makeText(this, "Order placed successfully!", Toast.LENGTH_LONG).show()
            
            // Navigate back to home
            startActivity(Intent(this, OrderSuccessActivity::class.java))
            finish()
        }
    }
}





