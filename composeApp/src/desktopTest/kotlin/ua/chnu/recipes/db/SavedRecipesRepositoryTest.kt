package ua.chnu.recipes.db

import androidx.room3.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import ua.chnu.recipes.data.Recipe
import ua.chnu.recipes.data.db.RecipesDatabase
import ua.chnu.recipes.data.repository.SavedRecipesRepositoryImpl
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

/** Runs the real Room + bundled SQLite on the JVM (in-memory database). */
class SavedRecipesRepositoryTest {
    private lateinit var db: RecipesDatabase
    private lateinit var repo: SavedRecipesRepositoryImpl

    private val pasta = Recipe(
        id = 1,
        name = "Pasta",
        ingredients = listOf("Pasta", "Tomato", "Basil"),
        instructions = listOf("Boil, then mix.", "Serve, with \"quotes\" and commas, ok"),
        prepTimeMinutes = 10,
        cookTimeMinutes = 15,
        servings = 2,
        difficulty = "Easy",
        cuisine = "Italian",
        caloriesPerServing = 400,
        tags = listOf("Pasta", "Italian"),
        image = "https://example.com/1.webp",
        rating = 4.5,
        reviewCount = 99,
        mealType = listOf("Dinner"),
    )
    private val soup = pasta.copy(id = 2, name = "Soup", ingredients = listOf("Water"), rating = 3.0)

    @BeforeTest
    fun setUp() {
        db = Room.inMemoryDatabaseBuilder<RecipesDatabase>()
            .setDriver(BundledSQLiteDriver())
            .setQueryCoroutineContext(Dispatchers.IO)
            .build()
        repo = SavedRecipesRepositoryImpl(db)
    }

    @AfterTest
    fun tearDown() = db.close()

    @Test
    fun savedRecipeIsReadBackWithRatingAndIngredients() = runBlocking<Unit> {
        repo.toggle(pasta)

        val saved = repo.observeSaved().first().single()
        assertEquals(pasta.copy(reviewCount = 0), saved) // reviewCount is not in schema v1
        assertEquals(setOf(1), repo.observeSavedIds().first())
    }

    @Test
    fun secondToggleDeletesTheRecipeAndItsChildRows() = runBlocking<Unit> {
        repo.toggle(pasta)
        repo.toggle(soup)
        repo.toggle(pasta)

        assertEquals(setOf(2), repo.observeSavedIds().first())
        // ON DELETE CASCADE: nothing is left of the removed recipe
        assertTrue(db.ratingDao().observeAll().first().none { it.recipeId == 1 })
        assertTrue(db.ingredientDao().observeAll().first().none { it.recipeId == 1 })
    }

    @Test
    fun oneToOneAndOneToManyQueries() = runBlocking<Unit> {
        repo.toggle(pasta)

        val withRating = db.recipeDao().observeRecipeWithRating().first().single()
        assertEquals(4.5, withRating.rating?.rating)

        val withIngredients = db.recipeDao().observeRecipeWithIngredientsList().first().single()
        assertEquals(3, withIngredients.ingredients.size)
        assertNotNull(withIngredients.recipe.instructions.firstOrNull())
    }

    @Test
    fun emptyDatabaseHasNothingSaved() = runBlocking<Unit> {
        assertEquals(emptyList(), repo.observeSaved().first())
        assertNull(db.recipeDao().observeAll().first().firstOrNull())
    }
}
