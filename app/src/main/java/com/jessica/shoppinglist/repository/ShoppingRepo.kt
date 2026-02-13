package com.jessica.shoppinglist.repository

import com.jessica.shoppinglist.data.model.ShoppingItem
import kotlinx.coroutines.flow.Flow

interface ShoppingRepo {

    val shoppingList: Flow<List<ShoppingItem>>

    suspend fun addShoppingItem(item: ShoppingItem)

    suspend fun updateShoppingItem(item: ShoppingItem)

    suspend fun deleteShoppingItem(id: String)

    suspend fun toggleIsOutstanding(id: String)
}
