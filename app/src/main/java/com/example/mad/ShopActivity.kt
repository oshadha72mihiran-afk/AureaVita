package com.example.mad

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class ShopActivity : AppCompatActivity() {

    private lateinit var bottomNavigation: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_shop)

        bottomNavigation = findViewById(R.id.bottomNavigation)

        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    navigateTo(HomeActivity::class.java)
                    true
                }
                R.id.nav_shop -> {
                    // Already on shop
                    true
                }
                R.id.nav_meditate -> {
                    navigateTo(MeditationActivity::class.java)
                    true
                }
                R.id.nav_profile -> {
                    navigateTo(ProfileActivity::class.java)
                    true
                }
                else -> false
            }
        }

        bottomNavigation.selectedItemId = R.id.nav_shop

        // Add to Cart button functionality
        setupAddToCartButtons()
    }

    private fun setupAddToCartButtons() {
        val addButton1 = findViewById<Button>(R.id.addButton1)
        val addButton2 = findViewById<Button>(R.id.addButton2)
        val addButton3 = findViewById<Button>(R.id.addButton3)
        val addButton4 = findViewById<Button>(R.id.addButton4)

        listOf(addButton1, addButton2, addButton3, addButton4).forEach { button ->
            button.setOnClickListener {
                val intent = Intent(this, CartActivity::class.java)
                startActivity(intent)
            }
        }
    }

    private fun navigateTo(activityClass: Class<*>) {
        val intent = Intent(this, activityClass)
        startActivity(intent)
        finish()
    }


}