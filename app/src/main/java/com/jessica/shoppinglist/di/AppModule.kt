package com.jessica.shoppinglist.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.preferencesDataStore
import com.jessica.shoppinglist.data.store.ShoppingDataStore
import com.jessica.shoppinglist.repository.ShoppingRepo
import com.jessica.shoppinglist.viewModel.ShoppingViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import androidx.datastore.preferences.core.Preferences

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "shopping_list_store")

val appModule = module {

    single<DataStore<Preferences>> {
        androidContext().dataStore
    }

    single<ShoppingRepo> {
        ShoppingDataStore(get())
    }

    viewModel {
        ShoppingViewModel(get())
    }
}
