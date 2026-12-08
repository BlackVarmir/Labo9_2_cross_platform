package ua.chnu.recipes.data.db.relation

import androidx.room3.Embedded
import androidx.room3.Relation
import ua.chnu.recipes.data.db.entity.RecipeEntity
import ua.chnu.recipes.data.db.entity.RecipeRatingEntity

/** 1:1 — a recipe and its rating (the rating may be missing). */
data class RecipeWithRating(
    @Embedded val recipe: RecipeEntity,
    @Relation(parentColumns = ["id"], entityColumns = ["recipeId"])
    val rating: RecipeRatingEntity?,
)
