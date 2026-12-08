package ua.chnu.recipes.data.db

import androidx.room3.Room
import androidx.room3.RoomDatabase
import java.io.File

/** The file lives in the user's home folder (not in the temp folder) so the data survives restarts. */
fun getDatabaseBuilder(): RoomDatabase.Builder<RecipesDatabase> {
    val dir = File(System.getProperty("user.home"), ".recipes-app").apply { mkdirs() }
    return Room.databaseBuilder<RecipesDatabase>(
        name = File(dir, DATABASE_NAME).absolutePath,
    )
}
