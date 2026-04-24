package com.example.davaleba_1


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class CarDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_car_detail)

        val title = intent.getStringExtra("title")
        val price = intent.getStringExtra("price")
        val imageRes = intent.getIntExtra("imageRes", 0)

        val titleText = findViewById<TextView>(R.id.detailTitle)
        val priceText = findViewById<TextView>(R.id.detailPrice)
        val imageView = findViewById<ImageView>(R.id.detailImage)
        val buyButton = findViewById<Button>(R.id.buyButton)

        titleText.text = title
        priceText.text = price
        imageView.setImageDrawable(ContextCompat.getDrawable(this, imageRes))

        // Button click opens PaymentActivity
        buyButton.setOnClickListener {
            val intent = Intent(this, PaymentActivity::class.java)
            intent.putExtra("title", title)
            intent.putExtra("price", price)
            intent.putExtra("imageRes", imageRes)
            startActivity(intent)
        }
    }
}