package com.example.mad

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class CheckoutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_check_out)

        val placeOrderButton = findViewById<MaterialButton>(R.id.placeOrderButton)

        placeOrderButton.setOnClickListener {
            // Handle order placement
            Toast.makeText(this, "Order Placed Successfully! 🎉", Toast.LENGTH_LONG).show()

            // Navigate back to home page after successful order
            val intent = Intent(this, HomeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }

    // Handle back button to go back to cart - CORRECTED


}