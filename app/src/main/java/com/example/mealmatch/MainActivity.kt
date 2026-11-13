package com.example.mealmatch

import android.content.Intent
import android.os.Bundle
import android.view.inputmethod.EditorInfo
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import com.example.mealmatch.databinding.ActivityMainBinding
import com.google.gson.Gson
import okhttp3.Call
import okhttp3.Callback
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import java.io.IOException

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val client = OkHttpClient()
    private val categories = mutableListOf<Category>()
    private lateinit var categoryAdapter: CategoryAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Category grid (2 columns): tap a category to see its recipes
        categoryAdapter = CategoryAdapter(categories) { category ->
            openResults(ResultsActivity.TYPE_CATEGORY, category.name)
        }
        binding.categoriesRecyclerView.layoutManager = GridLayoutManager(this, 2)
        binding.categoriesRecyclerView.adapter = categoryAdapter

        // Search button + keyboard search key
        binding.goButton.setOnClickListener { search() }
        binding.searchInput.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                search()
                true
            } else {
                false
            }
        }

        // Surprise me: open the detail screen with no ID, so it loads a random recipe
        binding.surpriseButton.setOnClickListener {
            startActivity(Intent(this, DetailActivity::class.java))
        }

        // Favorites: reuse the results screen in "favorites" mode
        binding.favoritesButton.setOnClickListener {
            openResults(ResultsActivity.TYPE_FAVORITES, "")
        }

        loadCategories()
    }

    private fun search() {
        val query = binding.searchInput.text.toString().trim()
        if (query.isEmpty()) {
            Toast.makeText(this, "Type something to search", Toast.LENGTH_SHORT).show()
            return
        }
        val byIngredient = binding.searchTypeToggle.checkedButtonId == R.id.ingredientToggle
        val type = if (byIngredient) ResultsActivity.TYPE_INGREDIENT else ResultsActivity.TYPE_NAME
        openResults(type, query)
    }

    private fun openResults(type: String, query: String) {
        val intent = Intent(this, ResultsActivity::class.java)
        intent.putExtra(ResultsActivity.EXTRA_TYPE, type)
        intent.putExtra(ResultsActivity.EXTRA_QUERY, query)
        startActivity(intent)
    }

    private fun loadCategories() {
        val request = Request.Builder()
            .url("https://www.themealdb.com/api/json/v1/1/categories.php")
            .build()

        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                runOnUiThread {
                    Toast.makeText(this@MainActivity, "Couldn't load categories. Check your connection.", Toast.LENGTH_LONG).show()
                }
            }

            override fun onResponse(call: Call, response: Response) {
                val body = response.body?.string()
                val result = Gson().fromJson(body, CategoriesResponse::class.java)
                runOnUiThread {
                    categories.clear()
                    categories.addAll(result?.categories ?: emptyList())
                    categoryAdapter.notifyDataSetChanged()
                }
            }
        })
    }
}