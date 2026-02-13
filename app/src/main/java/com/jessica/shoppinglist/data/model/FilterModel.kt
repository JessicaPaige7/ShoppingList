package com.jessica.shoppinglist.data.model

import com.jessica.shoppinglist.data.enums.CategoryEnum

data class ShoppingListFilterOptions(
    val filterByCategory: CategoryEnum? = null,
    val filterByName: Boolean = false,
    val filterByIsOutstanding: Boolean = false
)