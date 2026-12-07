package com.example.quoteapp

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

object FavoritesStore {
    private const val PREFS = "quote_app_prefs"
    private const val KEY = "favourite_quotes"

    fun getAll(context: Context): MutableList<Quote> {
        val raw = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString(KEY, "[]") ?: "[]"
        val result = mutableListOf<Quote>()
        try {
            val array = JSONArray(raw)
            for (i in 0 until array.length()) {
                val item = array.getJSONObject(i)
                result.add(Quote(item.getString("text"), item.getString("author")))
            }
        } catch (_: Exception) { }
        return result
    }

    fun contains(context: Context, quote: Quote): Boolean =
        getAll(context).any { it.text == quote.text && it.author == quote.author }

    fun add(context: Context, quote: Quote) {
        val list = getAll(context)
        if (list.none { it.text == quote.text && it.author == quote.author }) {
            list.add(quote)
            save(context, list)
        }
    }

    fun remove(context: Context, quote: Quote) {
        val list = getAll(context)
        list.removeAll { it.text == quote.text && it.author == quote.author }
        save(context, list)
    }

    private fun save(context: Context, quotes: List<Quote>) {
        val array = JSONArray()
        quotes.forEach {
            array.put(JSONObject().put("text", it.text).put("author", it.author))
        }
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit().putString(KEY, array.toString()).apply()
    }
}
