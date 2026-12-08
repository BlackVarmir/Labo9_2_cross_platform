package ua.chnu.recipes.platform

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import eu.anifantakis.lib.ksafe.KSafe
import org.koin.core.module.Module
import org.koin.dsl.module
import ua.chnu.recipes.data.db.getDatabaseBuilder
import ua.chnu.recipes.data.db.getRoomDatabase

@Composable
actual fun rememberPlatformModule(): Module = remember { module {
    single { KSafe() }
    // the only instance of the database in the app
    single { getRoomDatabase(getDatabaseBuilder()) }
} }
