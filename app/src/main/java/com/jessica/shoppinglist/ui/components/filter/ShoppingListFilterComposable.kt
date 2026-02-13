package com.jessica.shoppinglist.ui.components.filter

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.jessica.shoppinglist.R
import com.jessica.shoppinglist.data.enums.CategoryEnum
import com.jessica.shoppinglist.data.model.CategoryItem
import com.jessica.shoppinglist.data.model.ShoppingListFilterOptions

/**
 * ShoppingListFilterComposable - displays a list of filters that can be applied to the customer's shopping list
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShoppingListFilterComposable(
    filterList: ShoppingListFilterOptions,
    categoryList: List<CategoryItem>,
    onClear: () -> Unit,
    onCategorySelected: (CategoryEnum?) -> Unit,
    onToggleNameSort: () -> Unit,
    onToggleIsOutstanding: () -> Unit
) {
    var showCategoryMenu by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(vertical = 8.dp, horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        // Clear Chip
        AssistChip(
            shape = RoundedCornerShape(20.dp),
            onClick = onClear,
            label = {
                Text(
                    text = stringResource(R.string.label_clear),
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 1,
                    modifier = Modifier.padding(
                        horizontal = 8.dp,
                        vertical = 4.dp,
                    ),
                )
            },
            border = BorderStroke(
                width = 1.5.dp,
                color = colorResource(R.color.teal_200)
            )
        )

        // Category Chip
        Box {
            FilterChip(
                shape = RoundedCornerShape(20.dp),
                selected = filterList.filterByCategory != null,
                onClick = { showCategoryMenu = true },
                label = {
                    Text(
                        text = stringResource(R.string.label_category),
                        style = MaterialTheme.typography.bodySmall,
                        maxLines = 1,
                        modifier = Modifier.padding(
                            horizontal = 8.dp,
                            vertical = 4.dp,
                        ),
                    )
                },
                border = BorderStroke(
                    width = 1.5.dp,
                    color = colorResource(R.color.teal_200)
                ),
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = colorResource(R.color.teal_200).copy(alpha = 0.1f),
                    selectedLabelColor = colorResource(R.color.black)
                ),
            )

            DropdownMenu(
                expanded = showCategoryMenu,
                onDismissRequest = { showCategoryMenu = false }
            ) {
                categoryList.forEach { category ->
                    DropdownMenuItem(
                        text = { Text(category.name) },
                        onClick = {
                            onCategorySelected(category.category)
                            showCategoryMenu = false
                        }
                    )
                }
            }
        }

        // Item Chip
        FilterChip(
            shape = RoundedCornerShape(20.dp),
            selected = filterList.filterByName,
            onClick = onToggleNameSort,
            label = {
                Text(
                    text = stringResource(R.string.label_item_name),
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 1,
                    modifier = Modifier.padding(
                        horizontal = 8.dp,
                        vertical = 4.dp,
                    ),
                )
            },
            border = BorderStroke(
                width = 1.5.dp,
                color = colorResource(R.color.teal_200)
            ),
            colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = colorResource(R.color.teal_200).copy(alpha = 0.1f),
                selectedLabelColor = colorResource(R.color.black)
            ),
        )

        // Is Outstanding Chip
        FilterChip(
            shape = RoundedCornerShape(20.dp),
            selected = filterList.filterByIsOutstanding,
            onClick = onToggleIsOutstanding,
            label = {
                Text(
                    text = stringResource(R.string.label_outstanding_items),
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 1,
                    modifier = Modifier.padding(
                        horizontal = 8.dp,
                        vertical = 4.dp,
                    ),
                )
            },
            border = BorderStroke(
                width = 1.5.dp,
                color = colorResource(R.color.teal_200)
            ),
            colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = colorResource(R.color.teal_200).copy(alpha = 0.1f),
                selectedLabelColor = colorResource(R.color.black)
            ),
        )
    }
}
