🗺️ Country Searcher App - ApexPlanet Internship Task 3

Project Overview

This repository contains the source code for the Country Searcher, an Android application developed as part of the ApexPlanet App Development Internship (Task 3: Backend Integration and API Development).

The app allows users to search for a country by name and instantly retrieve key information, including its capital, region, population, and timezone, demonstrating core mobile development concepts around network communication and data presentation.

🎯 Task 3 Focus: Backend Integration

This project directly addresses the objectives of Task 3 by demonstrating proficiency in the following areas:

Task 3 Requirement

Implementation Details

Backend Service Integration

Uses Retrofit to establish a connection to the public REST Countries API.

API Call Setup

Uses Kotlin Coroutines (suspend fun) within a ViewModel to execute asynchronous network requests, ensuring the UI remains responsive.

Data Handling and Parsing

Defines Kotlin data class models (Country.kt) and uses Gson to automatically deserialize complex JSON structures from the API response.

Robust Error Handling

Implements try-catch blocks to manage IOException (network errors) and HttpException (server errors like 404 "Not Found"), providing clear feedback to the user.

Debugging / Logic Refinement

Implemented targeted search logic to resolve the "fuzzy match" issue (e.g., ensuring "India" returns the correct country, not "British Indian Ocean Territory").

🛠️ Technologies Used

Language: Kotlin

UI Framework: Jetpack Compose (Modern Android UI)

Network: Retrofit 2.9.0

Asynchronous Operations: Kotlin Coroutines

JSON Parsing: Gson

Image Loading: Coil (for fetching country flags from URL)

🚀 How to Run Locally

Clone the Repository:

git clone [YOUR-REPO-URL]


Open in Android Studio: Open the cloned folder as a new project in Android Studio.

Sync Gradle: Ensure Gradle syncs correctly to download all dependencies (Retrofit, Coil, etc.).

Add Internet Permission: Verify that android.permission.INTERNET is present in AndroidManifest.xml.

Run: Select an emulator or device and run the app.
