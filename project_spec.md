# **MealMatch**

## Table of Contents

1. [App Overview](#App-Overview)
1. [Product Spec](#Product-Spec)
1. [Wireframes](#Wireframes)
1. [Build Notes](#Build-Notes)

## App Overview

### Description 

MealMatch helps users figure out what to cook. Users can search for recipes by name or by an ingredient they already have, browse recipes by category, and open any recipe to see a photo, the ingredient list, and step-by-step instructions. When they can't decide, a "Surprise Me" button pulls up a random recipe for inspiration. Users can also long-press any recipe to save it to their Favorites and share recipes with friends.

### App Evaluation

- **Category:** Lifestyle / Food
- **Mobile:** Very mobile-friendly. People usually look up recipes on their phone while they're in the kitchen, and a scrolling list of recipe photos works great on a small screen. Quick actions like tapping a recipe, long-pressing to save it, sharing it, or hitting "Surprise Me" make it faster than searching on a website.
- **Story:** The value is easy to understand. Everyone has had the "what am I eating tonight?" moment, and college students especially want quick ideas using what's already in the fridge. Our peers liked the idea right away.
- **Market:** Large. Anyone who cooks, from students on a budget to busy families planning dinner.
- **Habit:** Users would likely open it a few times a week when planning meals. Saving favorites gives them a reason to come back to recipes they liked.
- **Scope:** Very doable by the deadline. TheMealDB API is free and gives us recipe names, photos, ingredients, instructions, categories, and random meals. A stripped-down version (search, results list, and detail screen) is still a complete and useful app, and it builds on what we already learned with APIs, Glide, and RecyclerView.

## Product Spec

### 1. User Features (Required and Optional)

Required Features:

- [x] **User can search for recipes by name**
- [x] **User can search for recipes by a main ingredient**
- [x] **User can view search results in a scrolling list showing each recipe's photo and name**
- [x] **User can tap a recipe to view its details (photo, category, cuisine, ingredients, and instructions)**
- [x] **User can browse recipes by category (e.g., Chicken, Dessert, Vegetarian)**
- [x] **User can tap a "Surprise Me" button to get a random recipe**

Stretch Features:

- [x] **User can long-press a recipe to save it to a Favorites list**
- [x] **User can view their saved Favorites on a separate screen**
- [ ] **User can filter recipes by cuisine (e.g., Italian, Mexican, Jamaican)**
- [x] **User can tap a link to watch the recipe's video tutorial**
- [x] **User can share a recipe with friends**
- [ ] **User can switch between light and dark mode**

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
  - User can tap a link to watch the recipe's video tutorial
  - User can share a recipe with friends
- **TheMealDB API: Random meal** (`/random.php`)
  - User can tap a "Surprise Me" button to get a random recipe

### 3. User Interaction

Required Feature

- **User types a recipe name into the search bar and taps Go (or the keyboard's search key)**
  - => A scrolling list of matching recipes appears, each showing a photo and name
  - => If nothing matches, a "No recipes found" message is shown
- **User switches the search toggle to "Ingredient," types an ingredient (e.g., chicken), and taps Go**
  - => A scrolling list of recipes that use that ingredient appears
- **User taps a category (e.g., Dessert) from the category grid on the home screen**
  - => A scrolling list of recipes in that category appears
- **User taps a recipe in any list**
  - => The app opens the recipe detail screen showing the photo, category, cuisine, ingredients with measurements, and instructions
- **User taps the "Surprise Me" button**
  - => The app opens the detail screen for a random recipe
- **User taps the Back button**
  - => The app returns to the previous screen

Stretch Feature

- **User long-presses a recipe in any list**
  - => The recipe is saved to Favorites and a ♥ appears on it (long-pressing again removes it)
- **User taps the "♥ Favorites" button on the home screen**
  - => A list of their saved recipes appears, and it stays saved after the app is closed
- **User taps "Watch video" on a recipe's detail screen**
  - => The recipe's YouTube tutorial opens
- **User taps "Share" on a recipe's detail screen**
  - => The phone's share sheet opens with the recipe name, ingredients, and a link

## Wireframes

<!-- Add picture of your hand sketched wireframes in this section -->
<img src="wireframe.png" width=600>

### [BONUS] Digital Wireframes & Mockups

### [BONUS] Interactive Prototype

## Build Notes

For Milestone 1, our team focused on planning: brainstorming ideas, choosing MealMatch, writing out the product spec, and sketching wireframes. We picked TheMealDB because it's free, doesn't require a paid key, and returns recipe photos we can load with Glide into a RecyclerView, which ties directly into what we learned in earlier units.

For Milestone 2, we built out the app across three screens:

- **Home:** search bar with a Name/Ingredient toggle, "Surprise Me" and "♥ Favorites" buttons, and a 2-column grid of categories loaded from TheMealDB
- **Results:** a RecyclerView list of recipes for a search, category, or the user's Favorites
- **Recipe detail:** photo, category and cuisine tags, full ingredient list, instructions, and "Watch video" and "Share" buttons

Networking uses OkHttp with Gson to parse TheMealDB's JSON, images load with Glide, and Favorites are saved on the device with SharedPreferences (from the Unit 9 lab). The app uses a consistent custom orange theme across every screen.

### Build Progress

Browsing a category and opening a recipe:

<img src="browse_flow.gif" width=300>

Searching for a recipe and viewing its details:

<img src="search_flow.gif" width=300>

## License

Copyright **2026** **Kenny Benton Jr, Jordan Williams**

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.
