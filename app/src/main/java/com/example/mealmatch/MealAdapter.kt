package com.example.mealmatch

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.mealmatch.databinding.ItemMealBinding

class MealAdapter(
    private val meals: List<MealSummary>,
    private val onMealClick: (MealSummary) -> Unit,
    private val onMealLongClick: (MealSummary, Int) -> Unit
) : RecyclerView.Adapter<MealAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemMealBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemMealBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val meal = meals[position]
        val context = holder.binding.root.context

        holder.binding.mealName.text = meal.name
        Glide.with(holder.binding.root)
            .load(meal.thumbnail)
            .centerCrop()
            .into(holder.binding.mealImage)

        // Show a heart on saved recipes
        holder.binding.favoriteIcon.visibility =
            if (FavoritesManager.isFavorite(context, meal.id)) View.VISIBLE else View.GONE

        holder.binding.root.setOnClickListener { onMealClick(meal) }
        holder.binding.root.setOnLongClickListener {
            onMealLongClick(meal, holder.bindingAdapterPosition)
            true
        }
    }

    override fun getItemCount() = meals.size
}