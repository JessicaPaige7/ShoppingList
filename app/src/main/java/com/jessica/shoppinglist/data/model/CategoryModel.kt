package com.jessica.shoppinglist.data.model

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Immutable
import com.jessica.shoppinglist.data.enums.CategoryEnum

@Immutable
data class CategoryItem(
    val category: CategoryEnum,
    val name: String,
    @DrawableRes val image: Int
)