# Group Brainstorming

## New App Ideas - List

### Kenny Benton
1. **MealMatch** - Search for recipes by name or ingredient and see a photo, ingredients, and step-by-step instructions. Includes a "surprise me" button for a random meal when you can't decide what to cook.
2. **WeatherFit** - Checks today's forecast and suggests what to wear (jacket, umbrella, shorts, etc.) so you're never caught off guard walking to class.
3. **GameDay** - Shows upcoming games and scores for your favorite college and pro teams in one place.

### Layla Love
1. **BookNook** - Search for books, view the cover, author, and description, and save titles to a personal reading list.
2. **StudyBuddy** - A focus timer that tracks how long you studied each day and shows a motivational quote when you start a session.
3. **CampusEats** - Shows restaurants near campus with hours and ratings so students can decide where to eat fast.

### Jordan Williams
1. **MovieNight** - Browse popular movies, see ratings and summaries, and build a watchlist to share with friends.
2. **BeatBox** - Search for songs and artists and preview track info and album art.
3. **WorkoutWheel** - Generates a random workout based on the muscle group you pick, with instructions for each exercise.

## Top 3 New App Ideas
1. MealMatch
2. BookNook
3. WeatherFit

## New App Ideas - Evaluate and Categorize

### 1. MealMatch
- **Description:** Users search recipes by name or ingredient, view a recipe's photo, ingredients, and instructions, and can get a random recipe for inspiration.
- **Category:** Lifestyle / Food
- **Mobile:** Very mobile-friendly. People usually look up recipes on their phone while they're in the kitchen, and a scrolling list with photos works great on a small screen.
- **Story:** Clear value. Everyone has had the "what am I eating tonight?" moment, and college students especially want quick ideas with what they already have.
- **Market:** Huge. Anyone who cooks, from students on a budget to families planning dinner.
- **Habit:** Users would open it a few times a week when planning meals. Mostly consuming content, with room to save favorites later.
- **Scope:** Very doable. A free recipe API (TheMealDB) gives us names, images, ingredients, and instructions without needing a paid key. A stripped-down version (search + detail screen) is still a complete, useful app.

### 2. BookNook
- **Description:** Users search for books, see the cover, author, and summary, and save books to a reading list.
- **Category:** Education / Entertainment
- **Mobile:** Works well on mobile, but it's similar to just using a website or Goodreads.
- **Story:** Clear for readers, but less exciting for people who don't read regularly.
- **Market:** Medium. Mostly students and book lovers.
- **Habit:** Low to medium. Users would open it when they finish a book or look for a new one.
- **Scope:** Doable with the Open Library API, but saving a reading list would need local storage, which adds work.

### 3. WeatherFit
- **Description:** Shows the current forecast and suggests an outfit based on temperature and rain.
- **Category:** Lifestyle / Weather
- **Mobile:** Very mobile. It's something you check right before leaving the house.
- **Story:** Fun and easy to explain, but phones already have weather apps built in.
- **Market:** Large, since everyone deals with weather.
- **Habit:** High. Could be opened every morning.
- **Scope:** The API part is simple, but the outfit logic is mostly hard-coded rules, so there's less to build on the data side and it may feel thin.

## Final Decision
After voting, we chose **MealMatch**. It scored the strongest overall: it's naturally mobile, the value is easy to understand, the audience is huge, and the scope fits our timeline. TheMealDB API is free and gives us everything we need (photos, ingredients, instructions, and a random meal option), and it builds directly on what we learned using APIs, Glide, and RecyclerView in earlier projects.
