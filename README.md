# Habitly

Habitly is an Android app built with Kotlin and Jetpack Compose. The project is currently a starter app: its screen displays a simple greeting, and habit-tracking features have not been implemented yet.

## App preview

The image below is an illustrative mockup of the current screen, not a device capture. The app itself displays “Hello Android!”.

![Illustrative preview of the current Habitly screen](docs/images/habitly-preview.svg)

## Tech stack

- Kotlin
- Jetpack Compose and Material 3
- Gradle Kotlin DSL

## Run the app

1. Open the project in Android Studio and allow Gradle sync to finish.
2. Select an emulator or connected Android device (Android 8.0 / API 26 or newer).
3. Run the `app` configuration.

To build from the command line:

```bash
./gradlew assembleDebug
```

The APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

## Project structure

```text
app/
└── src/
    ├── main/
    │   ├── java/com/naserdev/habitly/   # Activity, Compose UI, and theme
    │   └── res/                         # Android resources
    ├── test/                            # Local unit tests
    └── androidTest/                     # Instrumented tests
```
