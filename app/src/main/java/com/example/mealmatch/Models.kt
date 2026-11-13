package com.example.mealmatch

import com.google.gson.annotations.SerializedName

// From /categories.php
data class Category(
    @SerializedName("idCategory") val id: String,
    @SerializedName("strCategory") val name: String,
    @SerializedName("strCategoryThumb") val thumbnail: String
)

data class CategoriesResponse(
    val categories: List<Category>?
)

// From /search.php and /filter.php
data class MealSummary(
    @SerializedName("idMeal") val id: String,
    @SerializedName("strMeal") val name: String,
    @SerializedName("strMealThumb") val thumbnail: String
)

data class MealsResponse(
    val meals: List<MealSummary>?
)