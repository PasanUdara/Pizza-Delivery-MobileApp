package com.example.pizza

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        val rv = findViewById<RecyclerView>(R.id.rv_menu)
        rv.layoutManager = GridLayoutManager(this, 2)
        rv.adapter = PizzaAdapter(getPizzaList()) { pizza ->
            val intent = Intent(this, PizzaDetailActivity::class.java)
            intent.putExtra("pizza_name", pizza.name)
            intent.putExtra("pizza_price", pizza.price)
            intent.putExtra("pizza_description", pizza.description)
            intent.putExtra("pizza_image", pizza.imageResId)
            startActivity(intent)
        }
    }

    private fun getPizzaList(): List<Pizza> {
        return listOf(
            Pizza("Margherita", "Rs.8000.00", "Classic tomato sauce with mozzarella cheese and fresh basil", R.drawable.p2, 8),
            Pizza("Pepperoni", "Rs.1000.00", "Spicy pepperoni with melted cheese and tomato sauce", R.drawable.p7, 10),
            Pizza("Veggie Supreme", "Rs.9000.00", "Fresh vegetables with mushrooms, bell peppers, and olives", R.drawable.p3, 9),
            Pizza("BBQ Chicken", "Rs.1100.00", "BBQ sauce with grilled chicken, red onions, and cilantro", R.drawable.p4, 11)
        )
    }
}


