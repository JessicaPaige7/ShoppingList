package com.jessica.shoppinglist

import android.app.Application
import com.jessica.shoppinglist.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class ShoppingApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@ShoppingApplication)
            modules(appModule)
        }
    }
}
