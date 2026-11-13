package com.example.mealmatch

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.example.mealmatch.databinding.ActivityDetailBinding
import com.google.gson.JsonObject
import com.google.gson.JsonParser
import okhttp3.Call
import okhttp3.Callback
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import java.io.IOException

class DetailActivity : AppCompatActivity() {

    companion object {
        // If no meal ID is passed in, this screen shows a random recipe ("Surprise me")
        const val EXTRA_MEAL_ID = "extra_meal_id"
    }

    private lateinit var binding: ActivityDetailBinding
    private val client = OkHttpClient()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.backButton.setOnClickListener { finish() }

        val baseUrl = "https://www.themealdb.com/api/json/v1/1/"
        val mealId = intent.getStringExtra(EXTRA_MEAL_ID)
        val url = if (mealId == null) {
            baseUrl + "random.php"
        } else {
            baseUrl + "lookup.php?i=" + Uri.encode(mealId)
        }
        loadMeal(url)
    }

    private fun loadMeal(url: String) {
        val request = Request.Builder().url(url).build()

        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                runOnUiThread { showError("Couldn't load this recipe. Check your connection.") }
            }

            override fun onResponse(call: Call, response: Response) {
                val meal = parseMeal(response.body?.string())
                runOnUiThread {
                    if (meal == null) showError("Recipe not found") else showMeal(meal)
                }
            }
        })
    }

    private fun parseMeal(body: String?): JsonObject? {
        if (body == null) return null
        return try {
            val meals = JsonParser.parseString(body).asJsonObject.get("meals")
            if (meals == null || !meals.isJsonArray || meals.asJsonArray.size() == 0) {
                null
            } else {
                meals.asJsonArray[0].asJsonObject
            }
        } catch (e: Exception) {
            null
        }
    }

    private fun showMeal(meal: JsonObject) {
        binding.progressBar.visibility = View.GONE
        binding.contentLayout.visibility = View.VISIBLE

        val name = meal.str("strMeal")
        binding.mealName.text = name

        // "Dessert · British"
        val tags = listOf(meal.str("strCategory"), meal.str("strArea"))
            .filter { it.isNotEmpty() }
            .joinToString(" · ")
        binding.mealTags.text = tags
        binding.mealTags.visibility = if (tags.isEmpty()) View.GONE else View.VISIBLE

        Glide.with(this)
            .load(meal.str("strMealThumb"))
            .centerCrop()
            .into(binding.mealImage)

        // TheMealDB stores up to 20 ingredients as strIngredient1..20 + strMeasure1..20
        val ingredientLines = (1..20).mapNotNull { i ->
            val ingredient = meal.str("strIngredient$i")
            val measure = meal.str("strMeasure$i")
            when {
                ingredient.isEmpty() -> null
                measure.isEmpty() -> "• $ingredient"
                else -> "• $measure $ingredient"
            }
        }
        binding.ingredientsText.text = ingredientLines.joinToString("\n")

        binding.instructionsText.text = meal.str("strInstructions")

        val youtubeLink = meal.str("strYoutube")
        if (youtubeLink.isEmpty()) {
            binding.watchVideoButton.visibility = View.GONE
        } else {
            binding.watchVideoButton.visibility = View.VISIBLE
            binding.watchVideoButton.setOnClickListener {
                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(youtubeLink)))
            }
        }

        // Share: opens the phone's share sheet (Messages, email, etc.)
        binding.shareButton.setOnClickListener {
            shareRecipe(name, ingredientLines, meal.str("strSource"), youtubeLink)
        }
    }

    private fun shareRecipe(name: String, ingredientLines: List<String>, sourceLink: String, youtubeLink: String) {
        val message = buildString {
            append("Check out this recipe I found on MealMatch: $name\n\n")
            append("Ingredients:\n")
            append(ingredientLines.joinToString("\n"))
            val link = sourceLink.ifEmpty { youtubeLink }
            if (link.isNotEmpty()) {
                append("\n\nFull recipe: $link")
            }
        }
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, name)
            putExtra(Intent.EXTRA_TEXT, message)
        }
        startActivity(Intent.createChooser(sendIntent, "Share recipe"))
    }

    private fun showError(message: String) {
        binding.progressBar.visibility = View.GONE
        binding.errorText.text = message
        binding.errorText.visibility = View.VISIBLE
    }

    // Safely reads a text field from the recipe (returns "" if it's missing or null)
    private fun JsonObject.str(key: String): String {
        val value = get(key)
        return if (value == null || value.isJsonNull) "" else value.asString.trim()
    }
}