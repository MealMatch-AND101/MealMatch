package com.example.mealmatch

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.mealmatch.databinding.ItemMealBinding

class MealAdapter(
    private val meals: List<MealSummary>,
    private val onMealClick: (MealSummary) -> Unit
) : RecyclerView.Adapter<MealAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemMealBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemMealBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val meal = meals[position]
        holder.binding.mealName.text = meal.name
        Glide.with(holder.binding.root)
            .load(meal.thumbnail)
            .centerCrop()
            .into(holder.binding.mealImage)
        holder.binding.root.setOnClickListener { onMealClick(meal) }
    }

    override fun getItemCount() = meals.size
}