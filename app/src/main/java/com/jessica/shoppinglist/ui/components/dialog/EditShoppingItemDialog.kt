package com.jessica.shoppinglist.ui.components.dialog

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.jessica.shoppinglist.R
import com.jessica.shoppinglist.data.model.CategoryItem
import com.jessica.shoppinglist.data.model.ShoppingItem

/**
 * EditShoppingItemDialog - allows a customer to edit their shopping list items
 */
@Composable
fun EditShoppingItemDialog(
    item: ShoppingItem,
    categoryList: List<CategoryItem>,
    onDismiss: () -> Unit,
    onConfirm: (ShoppingItem) -> Unit
) {
    var name by remember(item.id) { mutableStateOf(item.name) }
    var selectedCategory by remember(item.id) { mutableStateOf(item.category) }

    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(
                onClick = {
                    onConfirm(
                        item.copy(
                            name = name,
                            category = selectedCategory
                        )
                    )
                }
            ) {
                Text(text = stringResource(R.string.label_save))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(text = stringResource(R.string.label_cancel))
            }
        },
        title = { Text(text = stringResource(R.string.label_edit_item)) },
        text = {
            Column {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = {
                        Text(
                            text = stringResource(R.string.label_item_name),
                            style = MaterialTheme.typography.bodySmall
                        )
                    },
                    shape = RoundedCornerShape(16.dp),
                )

                Spacer(modifier = Modifier.height(8.dp))

                LazyRow {
                    items(categoryList) { category ->
                        val isSelected = selectedCategory == category.category

                        Card(
                            modifier = Modifier
                                .padding(4.dp)
                                .clickable {
                                    selectedCategory = category.category
                                },
                            colors = CardDefaults.cardColors(
                                containerColor = if (isSelected)
                                    MaterialTheme.colorScheme.primary
                                else
                                    MaterialTheme.colorScheme.surface
                            ),
                            shape = RoundedCornerShape(20.dp),
                        ) {
                            Text(
                                text = category.name,
                                modifier = Modifier.padding(vertical = 4.dp, horizontal = 16.dp),
                                color = if (isSelected)
                                    MaterialTheme.colorScheme.onPrimary
                                else
                                    MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }
    )
}
