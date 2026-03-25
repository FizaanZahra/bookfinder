package com.example.bookfinder

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class BookDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book_details)

        // 🔙 Back button
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "📖 Book Details"

        // Get data from intent
        val title = intent.getStringExtra("title") ?: "No Title"
        val author = intent.getStringExtra("author") ?: "Unknown"
        val image = intent.getStringExtra("image") ?: ""
        val description = intent.getStringExtra("description") ?: "No description available"

        // UI elements
        val imageView = findViewById<ImageView>(R.id.detailImage)
        val titleView = findViewById<TextView>(R.id.detailTitle)
        val authorView = findViewById<TextView>(R.id.detailAuthor)
        val descView = findViewById<TextView>(R.id.detailDescription)

        // Set data
        titleView.text = title
        authorView.text = author
        descView.text = description

        // Load image safely
        Glide.with(this)
            .load(image)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_report_image)
            .into(imageView)
    }

    // 🔙 Back button action
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}