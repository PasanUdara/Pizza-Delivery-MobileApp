package com.example.pizza

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.textfield.TextInputEditText
import android.widget.Button

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val rvPizzas = findViewById<RecyclerView>(R.id.rv_pizzas)
        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        val etSearch = findViewById<TextInputEditText>(R.id.et_search)
        val btnOrderNow = findViewById<Button>(R.id.btn_order_now)

        // Grid list
        rvPizzas.layoutManager = GridLayoutManager(this, 2)
        val pizzaAdapter = PizzaAdapter(getPizzaList()) { pizza ->
            val intent = Intent(this, PizzaDetailActivity::class.java)
            intent.putExtra("pizza_name", pizza.name)
            intent.putExtra("pizza_price", pizza.price)
            intent.putExtra("pizza_description", pizza.description)
            intent.putExtra("pizza_image", pizza.imageResId)
            startActivity(intent)
        }
        rvPizzas.adapter = pizzaAdapter

        btnOrderNow.setOnClickListener {
            startActivity(Intent(this, MenuActivity::class.java))
        }

        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_home -> {
                    true
                }
                R.id.navigation_menu -> {
                    startActivity(Intent(this, MenuActivity::class.java))
                    true
                }
                R.id.navigation_cart -> {
                    startActivity(Intent(this, CartActivity::class.java))
                    true
                }
                R.id.navigation_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                else -> false
            }
        }

    }

    private fun getPizzaList(): List<Pizza> {
        return listOf(
            Pizza("Margherita", "Rs.8000.00", "Classic tomato sauce with mozzarella cheese and fresh basil", R.drawable.p2, 8),
            Pizza("Pepperoni", "Rs.1000.00", "Spicy pepperoni with melted cheese and tomato sauce", R.drawable.p3, 10),
            Pizza("Veggie Supreme", "Rs.1200.00", "Fresh vegetables with mushrooms, bell peppers, and olives", R.drawable.p10, 9),
            Pizza("BBQ Chicken", "Rs.1100.00", "BBQ sauce with grilled chicken, red onions, and cilantro", R.drawable.p7, 11),
            Pizza("Hawaiian", "Rs.9000.50", "Ham and pineapple with mozzarella cheese", R.drawable.p7, 9),
            Pizza("Meat Lovers", "Rs.1200.00", "Pepperoni, sausage, bacon, and ham with extra cheese", R.drawable.p2, 12)
        )
    }
}

data class Pizza(
    val name: String,
    val price: String,
    val description: String,
    val imageResId: Int,
    val priceValue: Int
)





