package com.jessica.shoppinglist.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jessica.shoppinglist.data.enums.CategoryEnum
import com.jessica.shoppinglist.data.model.CategoryItem
import com.jessica.shoppinglist.data.model.ShoppingItem
import com.jessica.shoppinglist.data.model.ShoppingListFilterOptions
import com.jessica.shoppinglist.data.`object`.CategoryObject
import com.jessica.shoppinglist.repository.ShoppingRepo
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ShoppingViewModel(private val repository: ShoppingRepo) : ViewModel() {
    var categoryList: List<CategoryItem> = CategoryObject.categories
    private var recentlyDeletedItem: ShoppingItem? = null
    private val filterList = MutableStateFlow(ShoppingListFilterOptions())
    val filter = filterList.asStateFlow()
    private val uiEvent = MutableSharedFlow<UiEvent>()
    val event = uiEvent.asSharedFlow()

    /**
     * Allow customer to filter their shopping list by selected category, name ascending and is outstanding - in that priority order
     * Default order is date created descending
     */
    val filteredShoppingList = combine(
        repository.shoppingList,
        filter
    ) { items, filter ->

        var result = items

        // Category filter (FIRST PRIORITY)
        filter.filterByCategory?.let { category ->
            result = result.filter { it.category == category }
        }

        // Name filter (SECOND PRIORITY)
        if (filter.filterByName) {
            result = result.sortedBy { it.name.lowercase() }
        }

        // Is Outstanding filter (THIRD PRIORITY)
        if (filter.filterByIsOutstanding) {
            result = result.sortedBy { it.isOutstanding }
            // false (not purchased) comes before true (purchased)
        }

        // Order list by date created descending (DEFAULT)
        if (!filter.filterByName && !filter.filterByIsOutstanding) {
            result = result.sortedByDescending { it.createdAt }
        }

        result
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )


    fun addItem(name: String, category: CategoryEnum) {
        viewModelScope.launch {
            safeCall("Failed to add item.") {
                repository.addShoppingItem(
                    ShoppingItem(name = name, category = category)
                )
            }
        }
    }

    fun updateItem(item: ShoppingItem) {
        viewModelScope.launch {
            safeCall("Failed to update item.") {
                repository.updateShoppingItem(item)
            }
        }
    }

    fun deleteItem(item: ShoppingItem) {
        viewModelScope.launch {
            recentlyDeletedItem = item
            safeCall("Failed to delete item.") {
                repository.deleteShoppingItem(item.id)
            }
        }
    }

    fun toggleIsOutstanding(id: String) {
        viewModelScope.launch {
            safeCall("Failed to update item.") {
                repository.toggleIsOutstanding(id)
            }
        }
    }

    fun filterByCategory(category: CategoryEnum?) {
        filterList.update { it.copy(filterByCategory = category) }
    }

    fun filterByName() {
        filterList.update { it.copy(filterByName = !it.filterByName) }
    }

    fun filterByIsOutstanding() {
        filterList.update { it.copy(filterByIsOutstanding = !it.filterByIsOutstanding) }
    }

    fun clearFilters() {
        filterList.value = ShoppingListFilterOptions()
    }

    private suspend fun safeCall(
        errorMessage: String = "Something went wrong",
        block: suspend () -> Unit
    ) {
        try {
            block()
        } catch (e: Exception) {
            Log.e("ShoppingViewModel", errorMessage, e)

            uiEvent.emit(UiEvent.ShowSnackbar(errorMessage))
        }
    }

    sealed class UiEvent {
        data class ShowSnackbar(val message: String) : UiEvent()
    }
}