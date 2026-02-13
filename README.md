# Shopping List App 🛒

A modern Android application built with **Jetpack Compose** following Clean Architecture principles.

## Features

* **CRUD Operations:** Add, edit, and delete shopping items.
* **Swipe-to-Action:** Swipe left to delete items with a smooth red background reveal.
* **Persistent Storage:** Data is saved locally using **Jetpack DataStore**.

## Tech Stack

* **Language:** Kotlin
* **UI:** Jetpack Compose (Material 3)
* **Dependency Injection:** Koin
* **Architecture:** MVVM (Model-View-ViewModel)
* **Storage:** Jetpack DataStore (Preferences) — Handles all persistent data locally.
* **Asynchronous Logic:** Kotlin Coroutines & Flow — Used to stream data from DataStore to the UI in real-time.

---

## How to Build and Run

### Prerequisites

* **JDK 17+**
* **Android Studio Ladybug** (or newer)
* **Gradle 8.x+**

### 1. Clone & Open

```bash
git clone https://github.com/JessicaPaige7/shopping-list.git
```

Open the project in Android Studio by selecting the `build.gradle.kts` file in the root directory.

### 2. Build via Terminal

To build the APK and ensure all dependencies (Koin etc.) are resolved:

```bash
./gradlew assembleDebug

```

### 3. Run the App

1. Connect an Android device or start an Emulator (API 26+ recommended).
2. Click the **"Run"** button in Android Studio or use:

```bash
./gradlew installDebug

```

---


## Key Dependencies

* **Koin:** `io.insert-koin:koin-androidx-compose`
* **DataStore:** `androidx.datastore:datastore-preferences`

---

## Implementation Notes

* **Dependency Injection:** Koin modules are initialized in the `ShoppingApplication` class.
* **Theming:** Uses Material 3 with custom corner clipping (16.dp) for Cards and Swipe-to-Dismiss containers.
* **Asynchronous Flow:** Uses Kotlin Coroutines and Flow for real-time DataStore updates.
