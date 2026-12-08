package ua.chnu.recipes.data.repository

import androidx.room3.withWriteTransaction
import co.touchlab.kermit.Logger
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ua.chnu.recipes.data.Recipe
import ua.chnu.recipes.data.db.RecipesDatabase
import ua.chnu.recipes.data.db.toDomain
import ua.chnu.recipes.data.db.toEntity
import ua.chnu.recipes.data.db.toIngredientEntities
import ua.chnu.recipes.data.db.toRatingEntity
import ua.chnu.recipes.domain.repository.SavedRecipesRepository

class SavedRecipesRepositoryImpl(
    private val database: RecipesDatabase,
) : SavedRecipesRepository {
    private val log = Logger.withTag("SavedRecipesRepository")
    private val recipeDao = database.recipeDao()
    private val ratingDao = database.ratingDao()
    private val ingredientDao = database.ingredientDao()

    override fun observeSavedIds(): Flow<Set<Int>> = recipeDao.observeIds().map { it.toSet() }

    override fun observeSaved(): Flow<List<Recipe>> =
        recipeDao.observeSavedRecipes().map { list -> list.map { it.toDomain() } }

    override suspend fun toggle(recipe: Recipe) {
        // one transaction: the recipe and its rating/ingredients are saved or removed together
        database.withWriteTransaction {
            if (recipeDao.count(recipe.id) > 0) {
                log.d { "remove ${recipe.id}" }
                recipeDao.deleteById(recipe.id) // the rating and the ingredients are removed by ON DELETE CASCADE
            } else {
                log.d { "save ${recipe.id}" }
                recipeDao.insert(recipe.toEntity())
                ratingDao.insert(recipe.toRatingEntity())
                ingredientDao.insert(recipe.toIngredientEntities())
            }
        }
    }
}
