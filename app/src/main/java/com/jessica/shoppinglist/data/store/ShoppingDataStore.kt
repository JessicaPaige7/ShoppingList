package com.jessica.shoppinglist.data.store

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.jessica.shoppinglist.data.model.ShoppingItem
import com.jessica.shoppinglist.repository.ShoppingRepo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.json.Json

class ShoppingDataStore(private val dataStore: DataStore<Preferences>) : ShoppingRepo {

    companion object {
        val SHOPPING_LIST = stringPreferencesKey("shopping_list")
    }

    override val shoppingList: Flow<List<ShoppingItem>> =
        dataStore.data.map { preferences ->
            preferences[SHOPPING_LIST]
                ?.let { Json.decodeFromString(it) }
                ?: emptyList()
        }

    override suspend fun addShoppingItem(item: ShoppingItem) {
        updateList { it + item }
    }

    override suspend fun updateShoppingItem(item: ShoppingItem) {
        updateList { list ->
            list.map {
                if (it.id == item.id) item else it
            }
        }
    }

    override suspend fun deleteShoppingItem(id: String) {
        updateList { list ->
            list.filterNot { it.id == id }
        }
    }

    override suspend fun toggleIsOutstanding(id: String) {
        updateList { list ->
            list.map {
                if (it.id == id) it.copy(isOutstanding = !it.isOutstanding)
                else it
            }
        }
    }

    private suspend fun updateList(
        transform: (List<ShoppingItem>) -> List<ShoppingItem>
    ) {
        dataStore.edit { preferences ->
            val current = preferences[SHOPPING_LIST]
                ?.let { Json.decodeFromString<List<ShoppingItem>>(it) }
                ?: emptyList()

            val updated = transform(current)

            preferences[SHOPPING_LIST] = Json.encodeToString(updated)
        }
    }
}
