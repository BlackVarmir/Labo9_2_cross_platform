package ua.chnu.recipes.data.db.relation

import androidx.room3.Embedded
import androidx.room3.Relation
import ua.chnu.recipes.data.db.entity.IngredientEntity
import ua.chnu.recipes.data.db.entity.RecipeEntity

/** 1:N — a recipe and all its ingredients. */
data class RecipeWithIngredients(
    @Embedded val recipe: RecipeEntity,
    @Relation(parentColumns = ["id"], entityColumns = ["recipeId"])
    val ingredients: List<IngredientEntity>,
)
