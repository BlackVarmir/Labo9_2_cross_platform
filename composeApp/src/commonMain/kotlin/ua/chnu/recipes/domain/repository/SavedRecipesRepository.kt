package ua.chnu.recipes.domain.repository

import kotlinx.coroutines.flow.Flow
import ua.chnu.recipes.data.Recipe

/** Recipes the user saved into the local database. */
interface SavedRecipesRepository {
    /** Ids of the saved recipes (updates when a recipe is saved or removed). */
    fun observeSavedIds(): Flow<Set<Int>>

    /** The saved recipes with all their data (result of the SQL query). */
    fun observeSaved(): Flow<List<Recipe>>

    /** Saves the recipe, or removes it from the database when it is already saved. */
    suspend fun toggle(recipe: Recipe)
}
