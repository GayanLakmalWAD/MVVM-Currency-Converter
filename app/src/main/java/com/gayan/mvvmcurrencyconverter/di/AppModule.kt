package com.gayan.mvvmcurrencyconverter.di

import com.gayan.mvvmcurrencyconverter.data.models.CurrencyAPI
import com.gayan.mvvmcurrencyconverter.main.DefaultMainRepository
import com.gayan.mvvmcurrencyconverter.main.MainRepository
import com.gayan.mvvmcurrencyconverter.util.Constants.Companion.API_KEY
import com.gayan.mvvmcurrencyconverter.util.Constants.Companion.BASE_URL
import com.gayan.mvvmcurrencyconverter.util.DispatcherProvider
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ApplicationComponent
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(ApplicationComponent::class)
object AppModule {

    @Singleton
    @Provides
    fun provideCurrencyApi() : CurrencyAPI = Retrofit.Builder()
        .baseUrl("$BASE_URL?access_key=$API_KEY")
        .build()
        .create(CurrencyAPI::class.java)

    @Singleton
    @Provides
    fun providesMainRepository(api : CurrencyAPI) : MainRepository = DefaultMainRepository(api)

    @Singleton
    @Provides
    fun providesDispatcher() : DispatcherProvider = object : DispatcherProvider{
        override val main: CoroutineDispatcher
            get() = Dispatchers.Main
        override val io: CoroutineDispatcher
            get() = Dispatchers.IO
        override val default: CoroutineDispatcher
            get() = Dispatchers.Default
        override val unconfined: CoroutineDispatcher
            get() = Dispatchers.Unconfined
    }
}