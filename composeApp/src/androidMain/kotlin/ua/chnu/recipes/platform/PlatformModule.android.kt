package ua.chnu.recipes.platform

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import eu.anifantakis.lib.ksafe.KSafe
import org.koin.core.module.Module
import org.koin.dsl.module
import ua.chnu.recipes.data.db.getDatabaseBuilder
import ua.chnu.recipes.data.db.getRoomDatabase

@Composable
actual fun rememberPlatformModule(): Module {
    val context = LocalContext.current.applicationContext
    return remember(context) {
        module {
            single { KSafe(context) }
            // the only instance of the database in the app
            single { getRoomDatabase(getDatabaseBuilder(context)) }
        }
    }
}
