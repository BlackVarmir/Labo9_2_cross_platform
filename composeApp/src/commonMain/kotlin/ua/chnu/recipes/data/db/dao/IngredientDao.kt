package ua.chnu.recipes.data.db.dao

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Update
import kotlinx.coroutines.flow.Flow
import ua.chnu.recipes.data.db.entity.IngredientEntity

@Dao
interface IngredientDao {
    @Insert
    suspend fun insert(ingredients: List<IngredientEntity>)

    @Update
    suspend fun update(ingredient: IngredientEntity)

    @Query("DELETE FROM ingredients WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM ingredients WHERE recipeId = :recipeId")
    suspend fun deleteByRecipeId(recipeId: Int)

    @Query("SELECT * FROM ingredients ORDER BY recipeId, position")
    fun observeAll(): Flow<List<IngredientEntity>>
}
