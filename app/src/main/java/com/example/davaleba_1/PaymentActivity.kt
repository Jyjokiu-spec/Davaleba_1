package com.example.davaleba_1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class PaymentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        // Get data from previous activity
        val title = intent.getStringExtra("title") ?: "Unknown Car"
        val priceString = intent.getStringExtra("price") ?: "$0"
        val imageRes = intent.getIntExtra("imageRes", 0)

        // UI elements
        val imageView = findViewById<ImageView>(R.id.imageView)
        val titleText = findViewById<TextView>(R.id.titleText)
        val priceText = findViewById<TextView>(R.id.priceText)
        val standardOption = findViewById<RadioButton>(R.id.standardOption)
        val expressOption = findViewById<RadioButton>(R.id.expressOption)
        val totalText = findViewById<TextView>(R.id.totalText)
        val payButton = findViewById<Button>(R.id.payButton)

        imageView.setImageDrawable(ContextCompat.getDrawable(this, imageRes))
        titleText.text = title

        val basePrice = priceString.replace("[^\\d]".toRegex(), "").toIntOrNull() ?: 0
        val discountedPrice = (basePrice * 0.95).toInt()
        priceText.text = "$${discountedPrice}"

        fun updateTotal() {
            val total = if (expressOption.isChecked) discountedPrice + 1700 else discountedPrice
            totalText.text = "Total: $${total}"
        }

        standardOption.setOnClickListener {
            standardOption.isChecked = true
            expressOption.isChecked = false
            updateTotal()
        }
        expressOption.setOnClickListener {
            expressOption.isChecked = true
            standardOption.isChecked = false
            updateTotal()
        }

        standardOption.isChecked = true
        expressOption.isChecked = false
        updateTotal()

        // PAY button navigates to CarBoughtActivity
        payButton.setOnClickListener {
            val shipping = if (expressOption.isChecked) "Express" else "Standard"
            val totalAmount = totalText.text.toString()

            val intent = Intent(this, CarBoughtActivity::class.java)
            intent.putExtra("title", title)
            intent.putExtra("total", totalAmount)
            intent.putExtra("shipping", shipping)
            startActivity(intent) }
    }
}