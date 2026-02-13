package com.jessica.shoppinglist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.jessica.shoppinglist.ui.components.home.HomeComposable
import com.jessica.shoppinglist.ui.theme.ShoppingListTheme
import com.jessica.shoppinglist.viewModel.ShoppingViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : ComponentActivity() {
    private val shoppingViewModel: ShoppingViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ShoppingListTheme {
                HomeComposable(shoppingViewModel = shoppingViewModel)
            }
        }
    }
}

