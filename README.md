# Budget Buddy

A simple Android budget tracker built with Kotlin and Jetpack Compose. The app displays a 50/30/20 monthly budget split, lets you record income and expenses, and shows savings progress for the last 12 months.

## Features

- Income and expense entries in Indian rupees (INR)
- Needs, Wants, and Savings budget buckets
- Monthly 50/30/20 allocation and remaining amounts
- Confirmation before deleting a transaction
- Profile screen with 12 months of savings target history
- Local transaction storage using Android SharedPreferences

## Architecture

The app uses MVVM with Clean Architecture layers:

- `domain`: budget models, repository contract, and use cases
- `data`: local repository implementation
- `presentation`: ViewModel, Compose screens, and reusable UI components

## Open and run

1. Open this folder in Android Studio.
2. Let Gradle sync. The Android Gradle Plugin uses Gradle 8.11.1.
3. Run the `app` configuration on an emulator or connected Android device.

Minimum Android version: Android 8.0 (API 26).
