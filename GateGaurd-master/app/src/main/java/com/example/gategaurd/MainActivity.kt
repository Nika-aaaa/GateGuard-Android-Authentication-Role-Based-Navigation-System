package com.example.gategaurd

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Redirect to LoginActivity on app launch
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
        finish() // Prevent going back to this activity
    }
}
