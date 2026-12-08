package ua.chnu.recipes.data.db.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Transaction
import kotlinx.coroutines.flow.Flow
import ua.chnu.recipes.data.db.entity.RecipeEntity
import ua.chnu.recipes.data.db.relation.RecipeWithIngredients
import ua.chnu.recipes.data.db.relation.RecipeWithRating
import ua.chnu.recipes.data.db.relation.SavedRecipe

@Dao
interface RecipeDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(recipe: RecipeEntity)

    @Delete
    suspend fun delete(recipe: RecipeEntity)

    @Query("DELETE FROM recipes WHERE id = :id")
    suspend fun deleteById(id: Int)

    @Query("SELECT COUNT(*) FROM recipes WHERE id = :id")
    suspend fun count(id: Int): Int

    @Query("SELECT * FROM recipes ORDER BY name")
    fun observeAll(): Flow<List<RecipeEntity>>

    /** Ids of the saved recipes: the list from the network uses them to draw the state of the save button. */
    @Query("SELECT id FROM recipes")
    fun observeIds(): Flow<List<Int>>

    /** 1:1 */
    @Transaction
    @Query("SELECT * FROM recipes ORDER BY name")
    fun observeRecipeWithRating(): Flow<List<RecipeWithRating>>

    /** 1:N */
    @Transaction
    @Query("SELECT * FROM recipes ORDER BY name")
    fun observeRecipeWithIngredientsList(): Flow<List<RecipeWithIngredients>>

    /** Recipe + rating + ingredients: the data of the "Saved" page. */
    @Transaction
    @Query("SELECT * FROM recipes ORDER BY name")
    fun observeSavedRecipes(): Flow<List<SavedRecipe>>
}
