import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.countrysearchapp.data.Country
import com.example.countrysearchapp.network.CountryApiService
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.io.IOException

// Represents the possible states of the UI
sealed interface CountryUiState {
    object Idle : CountryUiState // Initial state
    object Loading : CountryUiState // While fetching data
    data class Success(val country: Country) : CountryUiState // Data found
    data class Error(val message: String) : CountryUiState // Error occurred
}

class CountryViewModel : ViewModel() {

    // State exposed to the UI
    var uiState: CountryUiState by mutableStateOf(CountryUiState.Idle)
        private set

    // Retrofit setup (done only once)
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://restcountries.com/v3.1/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val countryApiService = retrofit.create(CountryApiService::class.java)

    /**
     * Executes the API call and handles all states (Task 3, Step 2 & 3).
     */
    fun searchCountry(name: String) {
        val searchName = name.trim() // Use a trimmed name for cleanliness

        if (searchName.isBlank()) {
            uiState = CountryUiState.Error("Please enter a country name.")
            return
        }

        uiState = CountryUiState.Loading

        viewModelScope.launch {
            try {
                // Fetch the list of results from the API
                val results = countryApiService.getCountryByName(searchName)

                if (results.isNotEmpty()) {

                    // --- THE FIX ---
                    // 1. Try to find an exact match first (case-insensitive for robustness)
                    val exactMatch = results.firstOrNull {
                        it.name.common.equals(searchName, ignoreCase = true)
                    }

                    // 2. Select the exact match if found, otherwise fall back to the first result
                    val foundCountry = exactMatch ?: results.first()

                    // Update the UI state with the selected country
                    uiState = CountryUiState.Success(foundCountry)
                    // -------------
                } else {
                    // Fallback for an empty result set
                    uiState = CountryUiState.Error("No results found for \"$searchName\".")
                }
            } catch (e: IOException) {
                // Handle network errors (e.g., no internet)
                uiState = CountryUiState.Error("Network Error: Could not connect to API.")
            } catch (e: retrofit2.HttpException) {
                // Handle 4xx/5xx errors
                if (e.code() == 404) {
                    uiState = CountryUiState.Error("Country \"$searchName\" not found. Check spelling.")
                } else {
                    uiState = CountryUiState.Error("Server Error: HTTP ${e.code()}.")
                }
            } catch (e: Exception) {
                // Catch all other unexpected errors
                uiState = CountryUiState.Error("An unexpected error occurred: ${e.message}")
            }
        }
    }
}