package com.example.quoteapp

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class FavoritesActivity : AppCompatActivity() {
    private lateinit var adapter: QuoteAdapter
    private lateinit var emptyText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_favourites)

        emptyText = findViewById(R.id.tvEmpty)
        val recycler = findViewById<RecyclerView>(R.id.recyclerFavourites)
        recycler.layoutManager = LinearLayoutManager(this)
        adapter = QuoteAdapter(mutableListOf()) { quote ->
            FavoritesStore.remove(this, quote)
            loadFavourites()
        }
        recycler.adapter = adapter

        findViewById<TextView>(R.id.btnBack).setOnClickListener { finish() }
        loadFavourites()
    }

    override fun onResume() {
        super.onResume()
        if (::adapter.isInitialized) loadFavourites()
    }

    private fun loadFavourites() {
        val list = FavoritesStore.getAll(this)
        adapter.updateData(list)
        emptyText.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
    }
}
