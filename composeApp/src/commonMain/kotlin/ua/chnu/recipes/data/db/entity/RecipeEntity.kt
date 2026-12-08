package ua.chnu.recipes.data.db.entity

import androidx.room3.Entity
import androidx.room3.PrimaryKey

/**
 * Entity 1: a recipe saved by the user (the parent table).
 * The id is the dummyjson id, so the same recipe can never be saved twice.
 * Lists (instructions, tags, mealType) are stored as JSON text, see [ua.chnu.recipes.data.db.Converters].
 */
@Entity(tableName = "recipes")
data class RecipeEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val prepTimeMinutes: Int,
    val cookTimeMinutes: Int,
    val servings: Int,
    val difficulty: String,
    val cuisine: String,
    val caloriesPerServing: Int,
    val image: String,
    val instructions: List<String>,
    val tags: List<String>,
    val mealType: List<String>,
)
