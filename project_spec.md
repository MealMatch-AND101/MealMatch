# **MealMatch**

## Table of Contents

1. [App Overview](#App-Overview)
1. [Product Spec](#Product-Spec)
1. [Wireframes](#Wireframes)
1. [Build Notes](#Build-Notes)

## App Overview

### Description 

MealMatch helps users figure out what to cook. Users can search for recipes by name or by an ingredient they already have, browse recipes by category, and open any recipe to see a photo, the ingredient list, and step-by-step instructions. When they can't decide, a "Surprise Me" button pulls up a random recipe for inspiration.

### App Evaluation

- **Category:** Lifestyle / Food
- **Mobile:** Very mobile-friendly. People usually look up recipes on their phone while they're in the kitchen, and a scrolling list of recipe photos works great on a small screen. Quick actions like tapping a recipe or hitting "Surprise Me" make it faster than searching on a website.
- **Story:** The value is easy to understand. Everyone has had the "what am I eating tonight?" moment, and college students especially want quick ideas using what's already in the fridge. Our peers liked the idea right away.
- **Market:** Large. Anyone who cooks, from students on a budget to busy families planning dinner.
- **Habit:** Users would likely open it a few times a week when planning meals. It's mostly for browsing and discovering recipes, with room to add saving favorites later.
- **Scope:** Very doable by the deadline. TheMealDB API is free and gives us recipe names, photos, ingredients, instructions, categories, and random meals. A stripped-down version (search, results list, and detail screen) is still a complete and useful app, and it builds on what we already learned with APIs, Glide, and RecyclerView.

## Product Spec

### 1. User Features (Required and Optional)

Required Features:

- **User can search for recipes by name**
- **User can search for recipes by a main ingredient**
- **User can view search results in a scrolling list showing each recipe's photo and name**
- **User can tap a recipe to view its details (photo, category, cuisine, ingredients, and instructions)**
- **User can browse recipes by category (e.g., Chicken, Dessert, Vegetarian)**
- **User can tap a "Surprise Me" button to get a random recipe**

Stretch Features:

- **User can long-press a recipe to save it to a Favorites list**
- **User can view their saved Favorites on a separate screen**
- **User can filter recipes by cuisine (e.g., Italian, Mexican, Jamaican)**
- **User can tap a link to watch the recipe's video tutorial**
- **User can share a recipe with friends**
- **User can switch between light and dark mode**

### 2. Chosen API(s)

- **TheMealDB API: Search meal by name** (`/search.php?s={name}`)
  - User can search for recipes by name
  - User can view search results in a scrolling list showing each recipe's photo and name
- **TheMealDB API: Filter by main ingredient** (`/filter.php?i={ingredient}`)
  - User can search for recipes by a main ingredient
- **TheMealDB API: List all categories** (`/categories.php`)
  - User can browse recipes by category
- **TheMealDB API: Filter by category** (`/filter.php?c={category}`)
  - User can browse recipes by category
- **TheMealDB API: Look up meal details by ID** (`/lookup.php?i={id}`)
  - User can tap a recipe to view its details
- **TheMealDB API: Random meal** (`/random.php`)
  - User can tap a "Surprise Me" button to get a random recipe

### 3. User Interaction

Required Feature

- **User types a recipe name into the search bar and taps Search**
  - => A scrolling list of matching recipes appears, each showing a photo and name
  - => If nothing matches, a "No recipes found" message is shown
- **User switches the search toggle to "Ingredient," types an ingredient (e.g., chicken), and taps Search**
  - => A scrolling list of recipes that use that ingredient appears
- **User taps a category (e.g., Dessert) from the category list on the home screen**
  - => A scrolling list of recipes in that category appears
- **User taps a recipe in any list**
  - => The app opens the recipe detail screen showing the photo, category, cuisine, ingredients with measurements, and instructions
- **User taps the "Surprise Me" button**
  - => The app opens the detail screen for a random recipe
- **User taps the back button on the detail screen**
  - => The app returns to the previous list

## Wireframes

<!-- Add picture of your hand sketched wireframes in this section -->
<img src="YOUR_WIREFRAME_IMAGE_URL" width=600>

### [BONUS] Digital Wireframes & Mockups

### [BONUS] Interactive Prototype

## Build Notes

For Milestone 1, our team focused on planning: brainstorming ideas, choosing MealMatch, writing out the product spec, and sketching wireframes. We picked TheMealDB because it's free, doesn't require a paid key, and returns recipe photos we can load with Glide into a RecyclerView, which ties directly into what we learned in earlier units.

For Milestone 2, include **2+ Videos/GIFs** of the build process here!

## License

Copyright **2026** **Kenny Benton, Layla Love, Jordan Williams**

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.
