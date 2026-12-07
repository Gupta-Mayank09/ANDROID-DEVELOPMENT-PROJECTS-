package com.example.quoteapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var quoteText: TextView
    private lateinit var authorText: TextView
    private lateinit var favouriteButton: Button
    private var currentIndex = 0

    private val quotes = listOf(
        Quote("The only way to do great work is to love what you do.", "Steve Jobs"),
        Quote("Life is what happens when you're busy making other plans.", "John Lennon"),
        Quote("Be yourself; everyone else is already taken.", "Oscar Wilde"),
        Quote("Dream big and dare to fail.", "Norman Vaughan"),
        Quote("The future depends on what you do today.", "Mahatma Gandhi"),
        Quote("It always seems impossible until it's done.", "Nelson Mandela")
    )

    private val currentQuote: Quote get() = quotes[currentIndex]

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        quoteText = findViewById(R.id.tvQuote)
        authorText = findViewById(R.id.tvAuthor)
        favouriteButton = findViewById(R.id.btnFavourite)

        findViewById<Button>(R.id.btnRefresh).setOnClickListener { showNextQuote() }
        favouriteButton.setOnClickListener { toggleFavourite() }
        findViewById<Button>(R.id.btnShare).setOnClickListener { shareQuote() }
        findViewById<Button>(R.id.btnViewFavourites).setOnClickListener {
            startActivity(Intent(this, FavoritesActivity::class.java))
        }
        displayQuote()
    }

    private fun showNextQuote() {
        currentIndex = (currentIndex + 1) % quotes.size
        displayQuote()
        Toast.makeText(this, "New quote fetched!", Toast.LENGTH_SHORT).show()
    }

    private fun displayQuote() {
        quoteText.text = currentQuote.text
        authorText.text = "– ${currentQuote.author}"
        updateFavouriteButton()
    }

    private fun toggleFavourite() {
        if (FavoritesStore.contains(this, currentQuote)) {
            FavoritesStore.remove(this, currentQuote)
            Toast.makeText(this, "Removed from favourites", Toast.LENGTH_SHORT).show()
        } else {
            FavoritesStore.add(this, currentQuote)
            Toast.makeText(this, "Added to favourites", Toast.LENGTH_SHORT).show()
        }
        updateFavouriteButton()
    }

    private fun updateFavouriteButton() {
        favouriteButton.text = if (FavoritesStore.contains(this, currentQuote))
            "♥  FAVOURITED" else "♡  FAVOURITE"
    }

    private fun shareQuote() {
        val message = ""${currentQuote.text}"\n— ${currentQuote.author}"
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, message)
        }
        startActivity(Intent.createChooser(intent, "Share Quote"))
    }
}
