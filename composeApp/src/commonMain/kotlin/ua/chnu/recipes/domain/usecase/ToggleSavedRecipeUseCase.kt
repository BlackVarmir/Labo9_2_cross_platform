package ua.chnu.recipes.domain.usecase

import ua.chnu.recipes.data.Recipe
import ua.chnu.recipes.domain.repository.SavedRecipesRepository

/** Saves the recipe into the database, or deletes it when it is already there. */
class ToggleSavedRecipeUseCase(private val repository: SavedRecipesRepository) {
    suspend operator fun invoke(recipe: Recipe) = repository.toggle(recipe)
}
