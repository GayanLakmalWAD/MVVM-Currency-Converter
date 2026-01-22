package com.gayan.mvvmcurrencyconverter.main

import com.gayan.mvvmcurrencyconverter.data.models.CurrencyAPI
import com.gayan.mvvmcurrencyconverter.data.models.CurrencyResponse
import com.gayan.mvvmcurrencyconverter.util.Resource
import javax.inject.Inject

class DefaultMainRepository @Inject constructor(
    private val api: CurrencyAPI
) : MainRepository{
    override suspend fun getRates(base: String): Resource<CurrencyResponse> {
        return  try {
            val response = api.getRates(base)
            val result = response.body()
            if(response.isSuccessful && result != null) {
                Resource.Success(result)
            } else {
                Resource.Error(response.message())
            }
        }catch (e : Exception){
            Resource.Error(e.message?: "Unhadled Error")
        }
    }
}