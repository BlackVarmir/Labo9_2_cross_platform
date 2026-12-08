package ua.chnu.recipes.data.db

import android.content.Context
import androidx.room3.Room
import androidx.room3.RoomDatabase

fun getDatabaseBuilder(context: Context): RoomDatabase.Builder<RecipesDatabase> {
    val appContext = context.applicationContext
    return Room.databaseBuilder<RecipesDatabase>(
        context = appContext,
        name = appContext.getDatabasePath(DATABASE_NAME).absolutePath,
    )
}
