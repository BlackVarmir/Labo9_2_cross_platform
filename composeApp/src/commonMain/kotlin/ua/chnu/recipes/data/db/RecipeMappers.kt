package ua.chnu.recipes.data.db

import ua.chnu.recipes.data.Recipe
import ua.chnu.recipes.data.db.entity.IngredientEntity
import ua.chnu.recipes.data.db.entity.RecipeEntity
import ua.chnu.recipes.data.db.entity.RecipeRatingEntity
import ua.chnu.recipes.data.db.relation.SavedRecipe

fun Recipe.toEntity() = RecipeEntity(
    id = id,
    name = name,
    prepTimeMinutes = prepTimeMinutes,
    cookTimeMinutes = cookTimeMinutes,
    servings = servings,
    difficulty = difficulty,
    cuisine = cuisine,
    caloriesPerServing = caloriesPerServing,
    image = image,
    instructions = instructions,
    tags = tags,
    mealType = mealType,
)

fun Recipe.toRatingEntity() = RecipeRatingEntity(recipeId = id, rating = rating)

fun Recipe.toIngredientEntities() = ingredients.mapIndexed { index, name ->
    IngredientEntity(recipeId = id, position = index, name = name)
}

/** `reviewCount` is not stored in schema version 1, so it is 0 here. */
fun SavedRecipe.toDomain() = Recipe(
    id = recipe.id,
    name = recipe.name,
    ingredients = ingredients.sortedBy { it.position }.map { it.name },
    instructions = recipe.instructions,
    prepTimeMinutes = recipe.prepTimeMinutes,
    cookTimeMinutes = recipe.cookTimeMinutes,
    servings = recipe.servings,
    difficulty = recipe.difficulty,
    cuisine = recipe.cuisine,
    caloriesPerServing = recipe.caloriesPerServing,
    tags = recipe.tags,
    image = recipe.image,
    rating = rating?.rating ?: 0.0,
    mealType = recipe.mealType,
)
