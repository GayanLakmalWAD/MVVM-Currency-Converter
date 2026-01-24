# MVVM Currency Converter

A modern, robust Android application built with Kotlin that provides real-time currency conversion. This project demonstrates the implementation of the **MVVM (Model-View-ViewModel)** architectural pattern, leveraging the latest Android development practices and libraries.

## 🚀 Features

- **Real-time Conversion:** Fetches the latest exchange rates from a REST API.
- **Dynamic Selection:** Supports conversion between a wide variety of global currencies.
- **Error Handling:** Robust validation for user inputs and network failures.
- **Clean UI:** Simple and intuitive interface built with Material Design and View Binding.
- **State Management:** Uses Kotlin Coroutines and StateFlow for reactive UI updates.

## 🛠 Tech Stack

- **Language:** [Kotlin](https://kotlinlang.org/)
- **Architecture:** MVVM (Model-View-ViewModel)
- **Dependency Injection:** [Hilt](https://dagger.dev/hilt/)
- **Networking:** [Retrofit](https://square.github.io/retrofit/) & [Gson](https://github.com/google/gson)
- **Concurrency:** [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)
- **Reactive UI:** [StateFlow](https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-core/kotlinx.coroutines.flow/-state-flow/)
- **View Binding:** For safe and easy interaction with UI components.

## 🏗 Project Structure

The project follows a clean directory structure organized by feature and layer:

- **`data/`**: Contains the API service definitions, data models (POJOs), and remote data source logic.
- **`di/`**: Hilt modules for providing dependencies like Retrofit instances and repositories.
- **`main/`**: The core feature logic, including the `ViewModel`, `Repository` interfaces, and implementations.
- **`util/`**: Utility classes for handling network resources (`Resource.kt`), Constants, and Dispatchers.
- **`MainActivity.kt`**: The View layer that interacts with the user and observes the ViewModel.

## ⚙️ Setup & Installation

1. **Clone the repository:**
   ```bash
   git clone https://github.com/GayanLakmalWAD/MVVM-Currency-Converter.git
   ```
2. **Setup API Key:**
   - This app uses a currency API (like `exchangeratesapi.io`). 
   - Ensure your API key is correctly configured in the `Constants` or passed through the Repository.
3. **Build the project:**
   - Open the project in Android Studio.
   - Sync the Gradle files.
   - Run the app on an emulator or a physical device.

## 🔄 App Flow

1. **Interaction:** User enters an amount and selects currencies in `MainActivity`.
2. **Processing:** `MainViewModel` validates the input and requests data through the `MainRepository`.
3. **Networking:** `MainRepository` fetches the latest rates using `Retrofit`.
4. **Update:** The ViewModel calculates the conversion and updates a `StateFlow`.
5. **Display:** `MainActivity` observes the `StateFlow` and updates the UI (Success/Error/Loading).

---
