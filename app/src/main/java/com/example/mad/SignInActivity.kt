package com.example.mad

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class SignInActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_in)

        // Add click listener for the SIGN UP button
        val signUpButton = findViewById<com.google.android.material.button.MaterialButton>(R.id.signUpButton)
        signUpButton.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        }
    }
}