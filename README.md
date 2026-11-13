<!-- (This is a comment) INSTRUCTIONS: Go through this page and fill out any **bolded** entries with their correct values.-->

# AND101 Milestone 2 - MealMatch

Submitted by:
- Kenny Benton Jr
- Layla Love
- Jordan Williams

Time spent: 12 hours spent in total

## Summary

This document provides a summary of our project building process for our app, MealMatch

## Milestone Requirements

<!-- Please be sure to change the [ ] to [x] for any features you completed.  If a feature is not checked [x], you might miss the points for that item! -->

The following REQUIRED features are completed:

- [x] Assign features to each member of your group
- [x] Establish a goal time for completing each feature

The following REQUIRED files are included:

- [ ] Updated 📄 `project_spec.md`, which contains:
  - [X] App Overview (Milestone 1)
  - [X] App Spec (Milestone 1)
  - [x] Checked off 2+ completed features
  - [ ] 2+ Videos/GIFs of build progress

- [ ] Our 🎥 Demo Video
  - [ ] We have also added the Demo Video Link to the Group Info Form on the course portal.

The following EXTRA features are implemented:

- [x] Favorites: long-press any recipe to save it with a ♥, view saved recipes on a Favorites screen, and they stay saved after the app closes (SharedPreferences, from the Unit 9 lab)
- [x] Share button that opens the phone's share sheet with the recipe name, ingredients, and a link
- [x] "Watch video" button that opens the recipe's YouTube tutorial
- [x] Name/Ingredient search toggle and keyboard search key support
- [x] Loading spinners plus "No recipes found" and connection error messages
- [x] Consistent custom orange theme with Material cards, chips, and buttons across all three screens

## Feature Assignments & Goal Times

| Feature / Task | Assigned To | Goal Date |
|---|---|---|
| Project setup, GitHub repo, dependencies | Kenny Benton Jr | Nov 13 |
| Home screen + category grid (API) | Kenny Benton Jr | Nov 13 |
| Search by name and ingredient | Kenny Benton Jr | Nov 13 |
| Results list (RecyclerView) | Kenny Benton Jr | Nov 13 |
| Recipe detail screen + Surprise Me | Kenny Benton Jr | Nov 13 |
| Favorites, Share, Watch video (stretch) | Kenny Benton Jr | Nov 13 |
| Build progress GIFs for project_spec.md | Layla Love | Nov 20 |
| Demo video (2–4 min) | Layla Love | Nov 25 |
| App testing + Demo Day presentation prep | Jordan Williams | Nov 27 |

## 🎥 Demo Video

Here's a video that demos all of the app's implemented features:

<!-- Replace VIDEO_ID with the YouTube video's ID once it's uploaded -->
[![Video Demo](https://img.youtube.com/vi/VIDEO_ID/0.jpg)](https://www.youtube.com/watch?v=VIDEO_ID)

VIDEO created with **your chosen video tool**

## Notes

All six required features from our Milestone 1 spec are working, plus four stretch features (Favorites list, Favorites screen, Watch video, and Share). The app pulls live data from TheMealDB using OkHttp and Gson, displays recipe lists in RecyclerViews, and loads images with Glide.

Our biggest challenge was setting up the project. Android Studio wouldn't generate the app inside our already-cloned GitHub folder, so we created the project in a fresh folder and moved the repo's git history into it. We also learned that TheMealDB's name search only matches recipe titles, so searching by category or ingredient usually returns more results.