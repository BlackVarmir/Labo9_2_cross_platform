package ua.chnu.recipes.ui.saved

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import ua.chnu.recipes.data.Recipe
import ua.chnu.recipes.domain.usecase.ObserveSavedRecipesUseCase
import ua.chnu.recipes.domain.usecase.ToggleSavedRecipeUseCase

/** State holder of the second page: the recipes read from the database. */
class SavedRecipesViewModel(
    observeSaved: ObserveSavedRecipesUseCase,
    private val toggleSaved: ToggleSavedRecipeUseCase,
) : ViewModel() {
    private val log = Logger.withTag("SavedRecipesViewModel")

    /** `null` until the first result of the query is read, then the (maybe empty) list. */
    val recipes: StateFlow<List<Recipe>?> = observeSaved()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    /** The recipes on this page are saved, so the second click on the heart deletes the row. */
    fun onToggleSaved(recipe: Recipe) {
        viewModelScope.launch {
            try {
                toggleSaved(recipe)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                log.e(e) { "Failed to remove recipe ${recipe.id}" }
            }
        }
    }
}
