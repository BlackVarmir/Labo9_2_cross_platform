package ua.chnu.recipes.domain.usecase

import kotlinx.coroutines.flow.Flow
import ua.chnu.recipes.domain.repository.SavedRecipesRepository

/** Ids of the recipes that are in the database (for the state of the save buttons). */
class ObserveSavedRecipeIdsUseCase(private val repository: SavedRecipesRepository) {
    operator fun invoke(): Flow<Set<Int>> = repository.observeSavedIds()
}
