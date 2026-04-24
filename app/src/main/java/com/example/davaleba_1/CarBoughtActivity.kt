package com.example.davaleba_1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class CarBoughtActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_car_bought)

        val goBackButton = findViewById<Button>(R.id.goBackButton)

        goBackButton.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            // Clear back stack so user can't go back to payment
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }
    }
}