package com.example.mealmatch

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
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
    }

    private lateinit var binding: ActivityResultsBinding
    private val client = OkHttpClient()
    private val meals = mutableListOf<MealSummary>()
    private lateinit var mealAdapter: MealAdapter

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

        val type = intent.getStringExtra(EXTRA_TYPE) ?: TYPE_NAME
        val query = intent.getStringExtra(EXTRA_QUERY) ?: ""

        binding.resultsTitle.text = when (type) {
            TYPE_CATEGORY -> "$query recipes"
            TYPE_INGREDIENT -> "Recipes with $query"
            else -> "Results: $query"
        }

        binding.backButton.setOnClickListener { finish() }

        // Tap a recipe to open its details
        mealAdapter = MealAdapter(meals) { meal ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra(DetailActivity.EXTRA_MEAL_ID, meal.id)
            startActivity(intent)
        }
        binding.mealsRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.mealsRecyclerView.adapter = mealAdapter

        loadMeals(type, query)
    }

    private fun loadMeals(type: String, query: String) {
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
                    binding.emptyText.visibility = if (meals.isEmpty()) View.VISIBLE else View.GONE
                }
            }
        })
    }
}