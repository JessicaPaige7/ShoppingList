package com.jessica.shoppinglist.ui.components.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.jessica.shoppinglist.R
import com.jessica.shoppinglist.data.enums.CategoryEnum
import com.jessica.shoppinglist.data.model.ShoppingItem
import com.jessica.shoppinglist.ui.components.dialog.EditShoppingItemDialog
import com.jessica.shoppinglist.ui.components.filter.ShoppingListFilterComposable
import com.jessica.shoppinglist.ui.components.list.CategoryListComposable
import com.jessica.shoppinglist.ui.components.list.ShoppingListComposable
import com.jessica.shoppinglist.viewModel.ShoppingViewModel
import org.koin.androidx.compose.koinViewModel
import java.util.Locale

/**
 * HomeComposable - main display of the application
 */
@Composable
fun HomeComposable(shoppingViewModel: ShoppingViewModel = koinViewModel()) {
    var itemName by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf<CategoryEnum?>(null) }
    val shoppingList by shoppingViewModel.filteredShoppingList.collectAsState()
    val filterList by shoppingViewModel.filter.collectAsState()
    var editingItem by remember { mutableStateOf<ShoppingItem?>(null) }
    val categoryList = shoppingViewModel.categoryList
    val screenHeight = LocalConfiguration.current.screenHeightDp.dp
    val density = LocalDensity.current
    val gradientHeightPx = with(density) {
        screenHeight.toPx() * 0.3f
    }
    val snackbarHostState = remember { SnackbarHostState() }

    // Display error message in a snackbar (if any)
    LaunchedEffect(Unit) {
        shoppingViewModel.event.collect { event ->
            when (event) {
                is ShoppingViewModel.UiEvent.ShowSnackbar -> {
                    snackbarHostState.showSnackbar(event.message)
                }
            }
        }
    }

    Scaffold(snackbarHost = { SnackbarHost(hostState = snackbarHostState) }) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            colorResource(R.color.blue_bell).copy(alpha = 0.2f),
                            colorResource(R.color.white)
                        ),
                        startY = 0f,
                        endY = gradientHeightPx
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()

            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 64.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.trolley),
                        contentDescription = null,
                        modifier = Modifier.size(56.dp)
                    )
                }

                Text(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp, top = 24.dp),
                    color = colorResource(R.color.black),
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.headlineLarge,
                    textAlign = TextAlign.Center
                )

                Text(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    color = colorResource(R.color.silver),
                    text = stringResource(R.string.description_add_item),
                    style = MaterialTheme.typography.bodySmall,
                    textAlign = TextAlign.Center
                )

                OutlinedTextField(
                    value = itemName,
                    onValueChange = {
                        itemName = it
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    label = {
                        Text(
                            text = stringResource(R.string.label_item_name),
                            style = MaterialTheme.typography.bodySmall
                        )
                    },
                    shape = RoundedCornerShape(16.dp),
                )

                CategoryListComposable(
                    categoryList = categoryList,
                    selectedCategory = selectedCategory,
                    onCategoryClick = { categoryItem ->
                        selectedCategory = categoryItem.category
                    }
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp)
                ) {
                    Button(
                        onClick = {
                            val category = selectedCategory ?: return@Button
                            shoppingViewModel.addItem(
                                name = itemName,
                                category = category
                            )
                            itemName = ""
                            selectedCategory = null
                        },
                        modifier = Modifier
                            .padding(horizontal = 16.dp)
                            .fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            // Colours when enabled
                            containerColor = colorResource(R.color.icy_blue),
                            contentColor = colorResource(R.color.blue_bell),
                            // Colours when disabled
                            disabledContainerColor = colorResource(R.color.white_smoke),
                            disabledContentColor = colorResource(R.color.silver),
                        ),
                        enabled = itemName.isNotBlank() && selectedCategory != null,
                    ) {
                        Text(
                            style = MaterialTheme.typography.labelSmall,
                            text = stringResource(R.string.label_add_item).uppercase(Locale.ENGLISH)
                        )
                    }
                }

                ShoppingListFilterComposable(
                    filterList = filterList,
                    categoryList = shoppingViewModel.categoryList,
                    onClear = { shoppingViewModel.clearFilters() },
                    onCategorySelected = { shoppingViewModel.filterByCategory(it) },
                    onToggleNameSort = { shoppingViewModel.filterByName() },
                    onToggleIsOutstanding = { shoppingViewModel.filterByIsOutstanding() }
                )

                ShoppingListComposable(
                    shoppingList = shoppingList,
                    onToggleCompleted = { id -> shoppingViewModel.toggleIsOutstanding(id) },
                    onDelete = { item ->
                        shoppingViewModel.deleteItem(item)
                    },
                    onEdit = { editingItem = it }
                )

                editingItem?.let { item ->
                    EditShoppingItemDialog(
                        item = item,
                        categoryList = shoppingViewModel.categoryList,
                        onDismiss = { editingItem = null },
                        onConfirm = { updated ->
                            shoppingViewModel.updateItem(updated)
                            editingItem = null
                        }
                    )
                }
            }
        }
    }
}