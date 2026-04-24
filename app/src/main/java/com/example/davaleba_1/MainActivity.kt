package com.example.davaleba_1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = GridLayoutManager(this, 2)

        val items = listOf(
            CarItem("Car 1", "$38,000", R.drawable.car_1),
            CarItem("Car 2", "$46,400", R.drawable.car_2),
            CarItem("Car 3", "$189,000", R.drawable.car_3),
            CarItem("Car 4", "$260,000", R.drawable.car_4),
        )

        recyclerView.adapter = CarAdapter(items)
    }
}