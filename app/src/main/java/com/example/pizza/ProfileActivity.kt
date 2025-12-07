package com.example.pizza

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Toast

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        val btnLogout = findViewById<Button>(R.id.btn_logout)
        val llEditProfile = findViewById<LinearLayout>(R.id.ll_edit_profile)
        val llOrderHistory = findViewById<LinearLayout>(R.id.ll_order_history)
        val llSettings = findViewById<LinearLayout>(R.id.ll_settings)
        val llHelpSupport = findViewById<LinearLayout>(R.id.ll_help_support)

        // Setup toolbar
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        toolbar.setNavigationOnClickListener {
            onBackPressed()
        }

        // Profile actions
        llEditProfile.setOnClickListener {
            Toast.makeText(this, "Edit Profile clicked", Toast.LENGTH_SHORT).show()
        }

        llOrderHistory.setOnClickListener {
            Toast.makeText(this, "Order History clicked", Toast.LENGTH_SHORT).show()
        }

        llSettings.setOnClickListener {
            Toast.makeText(this, "Settings clicked", Toast.LENGTH_SHORT).show()
        }

        llHelpSupport.setOnClickListener {
            Toast.makeText(this, "Help & Support clicked", Toast.LENGTH_SHORT).show()
        }

        btnLogout.setOnClickListener {
            // For demo purposes, navigate back to login
            Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show()
            
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}







