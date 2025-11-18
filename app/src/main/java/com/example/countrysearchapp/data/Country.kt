package com.example.countrysearchapp.data

import com.google.gson.annotations.SerializedName

// Top-level structure for the API response (an array of Country objects)
data class Country(
    @SerializedName("name") val name: Name,
    @SerializedName("capital") val capital: List<String>?,
    @SerializedName("region") val region: String?,
    @SerializedName("population") val population: Long?,
    @SerializedName("flags") val flags: Flags?,
    @SerializedName("timezones") val timezones: List<String>?
)

data class Name(
    @SerializedName("common") val common: String
)

data class Flags(
    @SerializedName("svg") val svg: String // URL for the flag image
)

// Simple helper function for population formatting
fun formatPopulation(population: Long?): String {
    return population?.let {
        java.text.NumberFormat.getIntegerInstance().format(it)
    } ?: "N/A"
}