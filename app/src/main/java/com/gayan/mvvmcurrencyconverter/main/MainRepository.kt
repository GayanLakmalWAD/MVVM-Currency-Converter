package com.gayan.mvvmcurrencyconverter.main

import com.gayan.mvvmcurrencyconverter.data.models.CurrencyResponse
import com.gayan.mvvmcurrencyconverter.util.Resource

interface MainRepository {
    suspend fun getRates(base : String): Resource<CurrencyResponse>
}