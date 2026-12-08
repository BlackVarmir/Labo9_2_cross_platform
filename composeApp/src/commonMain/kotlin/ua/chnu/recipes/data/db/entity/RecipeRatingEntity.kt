package ua.chnu.recipes.data.db.entity

import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.PrimaryKey

/**
 * Entity 2: rating of a recipe. One row per recipe (1:1) — the primary key is the foreign key.
 *
 * NOTE (on purpose, for the migration in the next lab): the JSON has `reviewCount` too,
 * but the column is NOT created in version 1 of the schema.
 */
@Entity(
    tableName = "recipe_ratings",
    foreignKeys = [
        ForeignKey(
            entity = RecipeEntity::class,
            parentColumns = ["id"],
            childColumns = ["recipeId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
)
data class RecipeRatingEntity(
    @PrimaryKey val recipeId: Int,
    val rating: Double,
)
