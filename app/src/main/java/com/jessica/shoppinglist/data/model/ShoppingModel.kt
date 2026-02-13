package com.jessica.shoppinglist.data.model

import com.jessica.shoppinglist.data.enums.CategoryEnum
import kotlinx.serialization.Serializable
import java.util.UUID

@Serializable
data class ShoppingItem(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val category: CategoryEnum,
    val isOutstanding: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
