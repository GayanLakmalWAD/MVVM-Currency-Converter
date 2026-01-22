package com.gayan.mvvmcurrencyconverter.di

import com.gayan.mvvmcurrencyconverter.data.models.CurrencyAPI
import com.gayan.mvvmcurrencyconverter.util.Constants.Companion.API_KEY
import com.gayan.mvvmcurrencyconverter.util.Constants.Companion.BASE_URL
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ApplicationComponent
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
}