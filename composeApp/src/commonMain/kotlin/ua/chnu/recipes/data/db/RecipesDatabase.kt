package ua.chnu.recipes.data.db

import androidx.room3.ConstructedBy
import androidx.room3.Database
import androidx.room3.RoomDatabase
import androidx.room3.RoomDatabaseConstructor
import androidx.room3.ColumnTypeConverters
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import kotlinx.coroutines.Dispatchers
import ua.chnu.recipes.data.db.dao.IngredientDao
import ua.chnu.recipes.data.db.dao.RatingDao
import ua.chnu.recipes.data.db.dao.RecipeDao
import ua.chnu.recipes.data.db.entity.IngredientEntity
import ua.chnu.recipes.data.db.entity.RecipeEntity
import ua.chnu.recipes.data.db.entity.RecipeRatingEntity

/** File name of the database on every platform. */
const val DATABASE_NAME = "recipes.db"

@Database(
    entities = [RecipeEntity::class, RecipeRatingEntity::class, IngredientEntity::class],
    version = 1,
)
@ColumnTypeConverters(Converters::class)
@ConstructedBy(RecipesDatabaseConstructor::class)
abstract class RecipesDatabase : RoomDatabase() {
    abstract fun recipeDao(): RecipeDao
    abstract fun ratingDao(): RatingDao
    abstract fun ingredientDao(): IngredientDao
}

// The Room compiler generates the `actual` implementation of this object on every platform.
@Suppress("KotlinNoActualForExpect")
expect object RecipesDatabaseConstructor : RoomDatabaseConstructor<RecipesDatabase> {
    override fun initialize(): RecipesDatabase
}

/** Builds the database from the platform builder: bundled SQLite driver, queries run on [Dispatchers.IO]. */
fun getRoomDatabase(builder: RoomDatabase.Builder<RecipesDatabase>): RecipesDatabase =
    builder
        .setDriver(BundledSQLiteDriver())
        .setQueryCoroutineContext(Dispatchers.IO)
        .build()
