package ua.chnu.recipes.data.db.relation

import androidx.room3.Embedded
import androidx.room3.Relation
import ua.chnu.recipes.data.db.entity.IngredientEntity
import ua.chnu.recipes.data.db.entity.RecipeEntity
import ua.chnu.recipes.data.db.entity.RecipeRatingEntity

/** Everything stored about one recipe: the recipe itself + 1:1 rating + 1:N ingredients. */
data class SavedRecipe(
    @Embedded val recipe: RecipeEntity,
    @Relation(parentColumns = ["id"], entityColumns = ["recipeId"])
    val rating: RecipeRatingEntity?,
    @Relation(parentColumns = ["id"], entityColumns = ["recipeId"])
    val ingredients: List<IngredientEntity>,
)
