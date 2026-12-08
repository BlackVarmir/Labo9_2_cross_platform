package ua.chnu.recipes.data.db

import androidx.room3.ColumnTypeConverter
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.json.Json

/** Room cannot store a `List<String>` in a column, so it is converted to a JSON text and back. */
class Converters {
    private val serializer = ListSerializer(String.serializer())

    @ColumnTypeConverter
    fun fromList(value: List<String>): String = Json.encodeToString(serializer, value)

    @ColumnTypeConverter
    fun toList(value: String): List<String> = Json.decodeFromString(serializer, value)
}
