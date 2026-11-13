package com.example.mealmatch

import android.content.Context
import com.google.gson.Gson

// Saves favorite recipes on the phone using SharedPreferences
object FavoritesManager {

    private const val PREFS_NAME = "mealmatch_prefs"
    private const val KEY_FAVORITES = "favorites"
    private val gson = Gson()

    private fun prefs(context: Context) =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getFavorites(context: Context): List<MealSummary> {
        val json = prefs(context).getString(KEY_FAVORITES, null) ?: return emptyList()
        return try {
            gson.fromJson(json, Array<MealSummary>::class.java).toList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun isFavorite(context: Context, mealId: String): Boolean =
        getFavorites(context).any { it.id == mealId }

    // Adds the recipe if it's not saved yet, removes it if it is.
    // Returns true if the recipe is now a favorite.
    fun toggle(context: Context, meal: MealSummary): Boolean {
        val favorites = getFavorites(context).toMutableList()
        val index = favorites.indexOfFirst { it.id == meal.id }
        val isNowFavorite = if (index >= 0) {
            favorites.removeAt(index)
            false
        } else {
            favorites.add(0, meal)
            true
        }
        prefs(context).edit().putString(KEY_FAVORITES, gson.toJson(favorites)).apply()
        return isNowFavorite
    }
}