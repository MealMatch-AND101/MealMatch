package com.example.mealmatch

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mealmatch.databinding.ActivityResultsBinding
import com.google.gson.Gson
import okhttp3.Call
import okhttp3.Callback
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import java.io.IOException

class ResultsActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_TYPE = "extra_type"
        const val EXTRA_QUERY = "extra_query"
        const val TYPE_NAME = "name"
        const val TYPE_INGREDIENT = "ingredient"
        const val TYPE_CATEGORY = "category"
        const val TYPE_FAVORITES = "favorites"
    }

    private lateinit var binding: ActivityResultsBinding
    private val client = OkHttpClient()
    private val meals = mutableListOf<MealSummary>()
    private lateinit var mealAdapter: MealAdapter
    private var type = TYPE_NAME

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityResultsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        type = intent.getStringExtra(EXTRA_TYPE) ?: TYPE_NAME
        val query = intent.getStringExtra(EXTRA_QUERY) ?: ""

        binding.resultsTitle.text = when (type) {
            TYPE_FAVORITES -> "My favorites"
            TYPE_CATEGORY -> "$query recipes"
            TYPE_INGREDIENT -> "Recipes with $query"
            else -> "Results: $query"
        }
        if (type == TYPE_FAVORITES) {
            binding.hintText.text = "Long-press a recipe to remove it"
            binding.emptyText.text = "No favorites yet. Long-press any recipe to save it ♥"
        }

        binding.backButton.setOnClickListener { finish() }

        mealAdapter = MealAdapter(
            meals,
            onMealClick = { meal ->
                // Tap a recipe to open its details
                val intent = Intent(this, DetailActivity::class.java)
                intent.putExtra(DetailActivity.EXTRA_MEAL_ID, meal.id)
                startActivity(intent)
            },
            onMealLongClick = { meal, position -> toggleFavorite(meal, position) }
        )
        binding.mealsRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.mealsRecyclerView.adapter = mealAdapter

        if (type != TYPE_FAVORITES) {
            loadMeals(query)
        }
    }

    override fun onResume() {
        super.onResume()
        // Favorites can change while you're on another screen, so reload them every time
        if (type == TYPE_FAVORITES) {
            loadFavorites()
        } else {
            mealAdapter.notifyDataSetChanged()
        }
    }

    private fun toggleFavorite(meal: MealSummary, position: Int) {
        if (position == RecyclerView.NO_POSITION) return
        val isNowFavorite = FavoritesManager.toggle(this, meal)
        val message = if (isNowFavorite) "Saved to favorites ♥" else "Removed from favorites"
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()

        if (type == TYPE_FAVORITES && !isNowFavorite) {
            meals.removeAt(position)
            mealAdapter.notifyItemRemoved(position)
            updateEmptyState()
        } else {
            mealAdapter.notifyItemChanged(position)
        }
    }

    private fun loadFavorites() {
        binding.progressBar.visibility = View.GONE
        meals.clear()
        meals.addAll(FavoritesManager.getFavorites(this))
        mealAdapter.notifyDataSetChanged()
        updateEmptyState()
    }

    private fun updateEmptyState() {
        binding.emptyText.visibility = if (meals.isEmpty()) View.VISIBLE else View.GONE
    }

    private fun loadMeals(query: String) {
        val baseUrl = "https://www.themealdb.com/api/json/v1/1/"
        val url = when (type) {
            TYPE_CATEGORY -> baseUrl + "filter.php?c=" + Uri.encode(query)
            TYPE_INGREDIENT -> baseUrl + "filter.php?i=" + Uri.encode(query.replace(" ", "_"))
            else -> baseUrl + "search.php?s=" + Uri.encode(query)
        }
        val request = Request.Builder().url(url).build()

        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                runOnUiThread {
                    binding.progressBar.visibility = View.GONE
                    binding.emptyText.text = "Couldn't load recipes. Check your connection."
                    binding.emptyText.visibility = View.VISIBLE
                }
            }

            override fun onResponse(call: Call, response: Response) {
                val body = response.body?.string()
                val result = Gson().fromJson(body, MealsResponse::class.java)
                runOnUiThread {
                    binding.progressBar.visibility = View.GONE
                    meals.clear()
                    meals.addAll(result?.meals ?: emptyList())
                    mealAdapter.notifyDataSetChanged()
                    updateEmptyState()
                }
            }
        })
    }
}