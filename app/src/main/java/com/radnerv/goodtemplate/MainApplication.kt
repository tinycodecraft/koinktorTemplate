package com.radnerv.goodtemplate

import android.app.Application
import com.radnerv.goodtemplate.config.domain.DomainModule

import com.radnerv.goodtemplate.data.impl.NetworkModule
import com.radnerv.goodtemplate.data.impl.datamodule
import com.radnerv.goodtemplate.ui.modelw.viewmodule
import org.koin.android.ext.koin.androidContext
import org.koin.core.annotation.KoinApplication
import org.koin.core.context.startKoin
import org.koin.ksp.generated.module

@KoinApplication
class MainApplication: Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@MainApplication)
            modules(
                NetworkModule().module,
                datamodule,
                DomainModule().module,
                viewmodule
            )
        }
    }

}