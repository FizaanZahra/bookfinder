package com.example.bookfinder

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import okhttp3.*
import org.json.JSONObject
import java.io.IOException

class MainActivity : AppCompatActivity() {

    private lateinit var searchEditText: EditText
    private lateinit var searchButton: Button
    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar

    private val bookList = mutableListOf<Book>()
    private lateinit var adapter: BookAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        // ❌ REMOVE ACTION BAR (VERY IMPORTANT)
        supportActionBar?.hide()

        // UI connections
        searchEditText = findViewById(R.id.searchEditText)
        searchButton = findViewById(R.id.searchButton)
        recyclerView = findViewById(R.id.recyclerView)
        progressBar = findViewById(R.id.progressBar)

        // RecyclerView setup
        adapter = BookAdapter(bookList)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        // Button click
        searchButton.setOnClickListener {
            val query = searchEditText.text.toString().trim()

            if (query.isNotEmpty()) {
                searchBooks(query)
            } else {
                Toast.makeText(this, "Enter book name", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun searchBooks(query: String) {

        progressBar.visibility = View.VISIBLE

        val url = "https://www.googleapis.com/books/v1/volumes?q=intitle:$query&maxResults=20"

        val client = OkHttpClient()
        val request = Request.Builder().url(url).build()

        client.newCall(request).enqueue(object : Callback {

            override fun onFailure(call: Call, e: IOException) {
                runOnUiThread {
                    progressBar.visibility = View.GONE
                    Toast.makeText(this@MainActivity, "Network Error", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onResponse(call: Call, response: Response) {

                val data = response.body?.string()

                if (data.isNullOrEmpty()) {
                    runOnUiThread {
                        progressBar.visibility = View.GONE
                        Toast.makeText(this@MainActivity, "No data received", Toast.LENGTH_SHORT).show()
                    }
                    return
                }

                try {
                    val json = JSONObject(data)

                    if (!json.has("items")) {
                        runOnUiThread {
                            progressBar.visibility = View.GONE
                            Toast.makeText(this@MainActivity, "No books found", Toast.LENGTH_SHORT).show()
                        }
                        return
                    }

                    val items = json.getJSONArray("items")
                    val tempList = mutableListOf<Book>()

                    for (i in 0 until items.length()) {

                        val volumeInfo = items.getJSONObject(i).getJSONObject("volumeInfo")

                        val title = volumeInfo.optString("title", "No Title")

                        val author = volumeInfo
                            .optJSONArray("authors")
                            ?.optString(0) ?: "Unknown"

                        val description = volumeInfo
                            .optString("description", "No description available")

                        var imageUrl = volumeInfo
                            .optJSONObject("imageLinks")
                            ?.optString("thumbnail") ?: ""

                        imageUrl = imageUrl.replace("http://", "https://")

                        tempList.add(
                            Book(
                                title = title,
                                author = author,
                                imageUrl = imageUrl,
                                description = description
                            )
                        )
                    }

                    runOnUiThread {
                        progressBar.visibility = View.GONE
                        bookList.clear()
                        bookList.addAll(tempList)
                        adapter.notifyDataSetChanged()
                    }

                } catch (e: Exception) {
                    runOnUiThread {
                        progressBar.visibility = View.GONE
                        Toast.makeText(this@MainActivity, "Error parsing data", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        })
    }
}