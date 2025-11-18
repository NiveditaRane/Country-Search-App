package com.example.countrysearchapp.network

import com.example.countrysearchapp.data.Country
import retrofit2.http.GET
import retrofit2.http.Path

// Base URL: https://restcountries.com/v3.1/
interface CountryApiService {

    // Define the endpoint: v3.1/name/{name}
    @GET("name/{name}")
    suspend fun getCountryByName(@Path("name") countryName: String): List<Country>
}