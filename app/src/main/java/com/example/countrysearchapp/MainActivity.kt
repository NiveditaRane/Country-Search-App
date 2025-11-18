@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.countrysearchapp


import CountryViewModel
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.countrysearchapp.data.Country
import com.example.countrysearchapp.data.formatPopulation
import com.example.countrysearchapp.ui.theme.CountrySearchAppTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CountrySearchAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CountrySearchScreen()
                }
            }
        }
    }
}

@Composable
fun CountrySearchScreen(viewModel: CountryViewModel = viewModel()) {
    var searchText by remember { mutableStateOf("") }
    val uiState = viewModel.uiState

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Task 3: Country Searcher", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            )
        },
        content = { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Search Form
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = searchText,
                        onValueChange = { searchText = it },
                        label = { Text("Enter Country Name") },
                        modifier = Modifier.weight(1f),
                        singleLine = true,
                        enabled = uiState != CountryUiState.Loading // Disable while loading
                    )
                    Button(
                        onClick = { viewModel.searchCountry(searchText) },
                        modifier = Modifier
                            .width(100.dp)
                            .height(56.dp)
                            .align(Alignment.CenterVertically),
                        enabled = uiState != CountryUiState.Loading
                    ) {
                        Text(if (uiState == CountryUiState.Loading) "..." else "Search")
                    }
                }

                Spacer(Modifier.height(24.dp))

                // Result Display Area
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    when (uiState) {
                        is CountryUiState.Idle -> StatusMessage("Enter a country name and hit Search.", Color.Gray)
                        is CountryUiState.Loading -> CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                        is CountryUiState.Error -> StatusMessage(uiState.message, MaterialTheme.colorScheme.error)
                        is CountryUiState.Success -> CountryResultCard(uiState.country)
                    }
                }
            }
        }
    )
}

@Composable
fun StatusMessage(message: String, color: Color) {
    Text(
        text = message,
        color = color,
        style = MaterialTheme.typography.bodyLarge,
        modifier = Modifier.padding(16.dp)
    )
}

@Composable
fun CountryResultCard(country: Country) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Flag and Name Header
            Row(verticalAlignment = Alignment.CenterVertically) {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(country.flags?.svg)
                        .crossfade(true)
                        .build(),
                    contentDescription = "Flag of ${country.name.common}",
                    modifier = Modifier
                        .size(80.dp, 60.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Crop
                )
                Spacer(Modifier.width(16.dp))
                Column {
                    Text(
                        text = "Country Found:",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = country.name.common,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            // Details Grid
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                DetailRow(label = "Capital", value = country.capital?.firstOrNull() ?: "N/A")
                DetailRow(label = "Region", value = country.region ?: "N/A")
                DetailRow(label = "Population", value = formatPopulation(country.population))
                DetailRow(label = "Timezone", value = country.timezones?.firstOrNull() ?: "N/A")
            }
        }
    }
}

@Composable
fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.SemiBold
        )
    }
}