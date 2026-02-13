package com.jessica.shoppinglist.data.`object`

import com.jessica.shoppinglist.R
import com.jessica.shoppinglist.data.enums.CategoryEnum
import com.jessica.shoppinglist.data.model.CategoryItem

object CategoryObject {
    val categories = listOf(
        CategoryItem(category = CategoryEnum.MILK, name = "Milk", image = R.drawable.milk),
        CategoryItem(
            category = CategoryEnum.VEGETABLE,
            name = "Vegetables",
            image = R.drawable.vegetable
        ),
        CategoryItem(category = CategoryEnum.FRUIT, name = "Fruits", image = R.drawable.fruit),
        CategoryItem(category = CategoryEnum.BREAD, name = "Breads", image = R.drawable.bread),
        CategoryItem(category = CategoryEnum.MEAT, name = "Meats", image = R.drawable.meat)
    )
}
