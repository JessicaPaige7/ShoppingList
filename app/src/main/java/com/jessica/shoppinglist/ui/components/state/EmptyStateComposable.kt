package com.jessica.shoppinglist.ui.components.state

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.jessica.shoppinglist.R

/**
 * EmptyStateComposable - displays an empty state when the shopping list is empty
 */
@Composable
fun EmptyStateComposable() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 64.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.empty_trolley),
            contentDescription = null,
            modifier = Modifier.size(64.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = stringResource(R.string.description_empty_shopping_list),
            style = MaterialTheme.typography.bodyLarge,
            color = colorResource(R.color.grey),
        )

        Text(
            text = stringResource(R.string.description_get_started),
            style = MaterialTheme.typography.bodySmall,
            color = colorResource(R.color.silver),
        )
    }
}
