package com.example.mad

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class HomeActivity : AppCompatActivity() {

    private lateinit var bottomNavigation: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        bottomNavigation = findViewById(R.id.bottomNavigation)

        // Set up navigation
        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    // Already on home, do nothing or refresh
                    true
                }
                R.id.nav_shop -> {
                    val intent = Intent(this, ShopActivity::class.java)
                    startActivity(intent)
                    finish() // Close current activity
                    true
                }
                R.id.nav_meditate -> {
                    val intent = Intent(this, MeditationActivity::class.java)
                    startActivity(intent)
                    finish() // Close current activity
                    true
                }
                R.id.nav_profile -> {
                    val intent = Intent(this, ProfileActivity::class.java)
                    startActivity(intent)
                    finish() // Close current activity
                    true
                }
                else -> false
            }
        }

        // Set the home item as selected
        bottomNavigation.selectedItemId = R.id.nav_home
    }
}