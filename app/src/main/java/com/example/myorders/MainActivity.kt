package com.example.myorders

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myorders.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Status bar configuration
        window.apply {
            clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS)
            addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)
            statusBarColor = Color.parseColor("#FFD600")
        }

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Close Banner Action
        binding.btnCloseBanner.setOnClickListener {
            binding.bannerInfo.visibility = View.GONE
        }

        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        val dummyData = listOf(
            OrderModel("#ORD12345", "Four Wheeler", "05 Feb, 4:46 PM", "741, Gumanwara", "00, Main Rd, Shivaji Nagar, Jhansi,\nUttar Pradesh 284001, India", "₹ 229.0", "CANCELLED"),
            OrderModel("#ORD12346", "Four Wheeler", "05 Feb, 4:46 PM", "741, Gumanwara", "00, Main Rd, Shivaji Nagar, Jhansi,\nUttar Pradesh 284001, India", "₹ 229.0", "CANCELLED"),
            OrderModel("#ORD12347", "Four Wheeler", "05 Feb, 4:46 PM", "332, Gumanwara", "GC72+GGV, Kamrari, Madhya Pradesh\n475661, India", "₹ 1515.0", "CANCELLED"),
            OrderModel("#ORD12348", "Four Wheeler", "05 Feb, 4:46 PM", "332, Gumanwara", "GC72+GGV, Kamrari, Madhya Pradesh\n475661, India", "₹ 1634.0", "CANCELLED")
        )

        binding.rvOrders.layoutManager = LinearLayoutManager(this)
        binding.rvOrders.adapter = OrderAdapter(dummyData)
    }
}
