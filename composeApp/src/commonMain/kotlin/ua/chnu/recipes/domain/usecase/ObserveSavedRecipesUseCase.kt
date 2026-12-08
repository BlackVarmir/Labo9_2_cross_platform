package ua.chnu.recipes.domain.usecase

import kotlinx.coroutines.flow.Flow
import ua.chnu.recipes.data.Recipe
import ua.chnu.recipes.domain.repository.SavedRecipesRepository

/** The saved recipes: the result of the SQL query shown on the second page. */
class ObserveSavedRecipesUseCase(private val repository: SavedRecipesRepository) {
    operator fun invoke(): Flow<List<Recipe>> = repository.observeSaved()
}
