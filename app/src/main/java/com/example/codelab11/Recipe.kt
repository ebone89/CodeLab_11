package com.example.codelab11

/**
 * Recipe data class representing a single recipe entry.
 * [id] is a unique identifier used for navigation and DataStore persistence.
 * [thumbnail] holds an emoji to visually represent the recipe in the grid.
 */
data class Recipe(
    val id: Int,
    val name: String,
    val ingredients: List<String>,
    val instructions: String,
    val thumbnail: String // emoji used as a visual thumbnail
)

/**
 * Hard-coded sample recipes used throughout the app.
 * In a production app this would come from a database or API.
 */
val sampleRecipes = listOf(
    Recipe(
        id = 1,
        name = "Spaghetti Bolognese",
        ingredients = listOf("Spaghetti", "Ground beef", "Tomato sauce", "Onion", "Garlic", "Olive oil", "Parmesan"),
        instructions = "1. Cook spaghetti according to package directions.\n2. Saut\u00e9 onion and garlic in olive oil.\n3. Add ground beef and cook until browned.\n4. Pour in tomato sauce and simmer for 20 minutes.\n5. Serve sauce over spaghetti and top with Parmesan.",
        thumbnail = "\uD83C\uDF5D" // 🍝
    ),
    Recipe(
        id = 2,
        name = "Chicken Caesar Salad",
        ingredients = listOf("Romaine lettuce", "Chicken breast", "Caesar dressing", "Croutons", "Parmesan"),
        instructions = "1. Grill chicken breast and slice.\n2. Chop romaine lettuce.\n3. Toss lettuce with Caesar dressing.\n4. Top with chicken, croutons, and Parmesan.",
        thumbnail = "\uD83E\uDD57" // 🥗
    ),
    Recipe(
        id = 3,
        name = "Beef Tacos",
        ingredients = listOf("Tortillas", "Ground beef", "Lettuce", "Cheese", "Salsa", "Sour cream"),
        instructions = "1. Brown ground beef with taco seasoning.\n2. Warm tortillas.\n3. Fill tortillas with beef, lettuce, cheese, salsa, and sour cream.",
        thumbnail = "\uD83C\uDF2E" // 🌮
    ),
    Recipe(
        id = 4,
        name = "Margherita Pizza",
        ingredients = listOf("Pizza dough", "Tomato sauce", "Mozzarella", "Fresh basil", "Olive oil"),
        instructions = "1. Preheat oven to 475\u00b0F (245\u00b0C).\n2. Roll out dough and spread tomato sauce.\n3. Add mozzarella slices.\n4. Bake for 10-12 minutes.\n5. Top with fresh basil and a drizzle of olive oil.",
        thumbnail = "\uD83C\uDF55" // 🍕
    ),
    Recipe(
        id = 5,
        name = "Pancakes",
        ingredients = listOf("Flour", "Eggs", "Milk", "Butter", "Sugar", "Baking powder", "Maple syrup"),
        instructions = "1. Mix flour, sugar, and baking powder.\n2. Whisk in eggs, milk, and melted butter.\n3. Pour batter onto a hot griddle.\n4. Flip when bubbles form on the surface.\n5. Serve with maple syrup.",
        thumbnail = "\uD83E\uDD5E" // 🥞
    ),
    Recipe(
        id = 6,
        name = "Tomato Soup",
        ingredients = listOf("Tomatoes", "Onion", "Garlic", "Vegetable broth", "Cream", "Basil"),
        instructions = "1. Saut\u00e9 onion and garlic.\n2. Add chopped tomatoes and broth.\n3. Simmer for 20 minutes.\n4. Blend until smooth.\n5. Stir in cream and garnish with basil.",
        thumbnail = "\uD83C\uDF72" // 🍲
    ),
    Recipe(
        id = 7,
        name = "Grilled Salmon",
        ingredients = listOf("Salmon fillet", "Lemon", "Garlic", "Dill", "Olive oil", "Salt", "Pepper"),
        instructions = "1. Marinate salmon with lemon juice, garlic, dill, and olive oil.\n2. Preheat grill to medium-high.\n3. Grill salmon for 4-5 minutes per side.\n4. Serve with lemon wedges.",
        thumbnail = "\uD83C\uDF63" // 🍣
    ),
    Recipe(
        id = 8,
        name = "Chocolate Brownies",
        ingredients = listOf("Dark chocolate", "Butter", "Sugar", "Eggs", "Flour", "Vanilla extract", "Cocoa powder"),
        instructions = "1. Preheat oven to 350\u00b0F (175\u00b0C).\n2. Melt chocolate and butter together.\n3. Whisk in sugar, eggs, and vanilla.\n4. Fold in flour and cocoa powder.\n5. Pour into a greased pan and bake for 25 minutes.",
        thumbnail = "\uD83C\uDF6B" // 🍫
    )
)
