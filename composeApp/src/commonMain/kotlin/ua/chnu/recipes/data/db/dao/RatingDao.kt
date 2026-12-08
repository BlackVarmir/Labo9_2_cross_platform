package ua.chnu.recipes.data.db.dao

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Update
import kotlinx.coroutines.flow.Flow
import ua.chnu.recipes.data.db.entity.RecipeRatingEntity

@Dao
interface RatingDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(rating: RecipeRatingEntity)

    @Update
    suspend fun update(rating: RecipeRatingEntity)

    @Query("DELETE FROM recipe_ratings WHERE recipeId = :recipeId")
    suspend fun deleteById(recipeId: Int)

    @Query("SELECT * FROM recipe_ratings")
    fun observeAll(): Flow<List<RecipeRatingEntity>>
}
