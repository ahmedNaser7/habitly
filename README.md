# Habitly

<div align="center">

**Calm habits. Clear money.**

An Android app concept that combines habit tracking with personal finance insights in one clean, Material 3 experience.

[![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)](https://developer.android.com/)
[![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)](https://developer.android.com/compose)
[![Material 3](https://img.shields.io/badge/Material%203-757575?style=for-the-badge&logo=materialdesign&logoColor=white)](https://m3.material.io/)

</div>

---

## About the project

Habitly is being developed as a quiet alternative to crowded habit and budgeting apps. The goal is to make daily routines and everyday money management feel simple, approachable, and consistent.

| Habits | Finance |
| --- | --- |
| Daily check-offs and streaks | Income and expense entries |
| Habit details and completion history | Month balance and spending overview |
| Personalized reminders | Category-based transaction summaries |

## Screenshots

A selection of five core screens is shown in both themes for a concise preview of Habitly's habit-tracking and finance features.

### Light theme

<table>
  <tr>
    <td align="center"><img src="screenshots/02.%20Home%20Dashboard%20(Light).png" width="180" alt="Home dashboard in light theme" /><br /><sub>Home dashboard</sub></td>
    <td align="center"><img src="screenshots/03.%20Habits%20Today%20(Light).png" width="180" alt="Today's habits in light theme" /><br /><sub>Today's habits</sub></td>
    <td align="center"><img src="screenshots/05.%20Habit%20Detail%20(Light).png" width="180" alt="Habit detail in light theme" /><br /><sub>Habit progress</sub></td>
    <td align="center"><img src="screenshots/02c.%20Month%20Balance%20(Light).png" width="180" alt="Month balance in light theme" /><br /><sub>Month balance</sub></td>
    <td align="center"><img src="screenshots/08.%20Finance%20Summary%20(Light).png" width="180" alt="Finance summary in light theme" /><br /><sub>Finance summary</sub></td>
  </tr>
</table>

### Dark theme

<table>
  <tr>
    <td align="center"><img src="screenshots/02.%20Home%20Dashboard%20(Dark).png" width="180" alt="Home dashboard in dark theme" /><br /><sub>Home dashboard</sub></td>
    <td align="center"><img src="screenshots/03.%20Habits%20Today%20(Dark).png" width="180" alt="Today's habits in dark theme" /><br /><sub>Today's habits</sub></td>
    <td align="center"><img src="screenshots/05.%20Habit%20Detail%20(Dark).png" width="180" alt="Habit detail in dark theme" /><br /><sub>Habit progress</sub></td>
    <td align="center"><img src="screenshots/02c.%20Month%20Balance%20(Dark).png" width="180" alt="Month balance in dark theme" /><br /><sub>Month balance</sub></td>
    <td align="center"><img src="screenshots/08.%20Finance%20Summary%20(Dark).png" width="180" alt="Finance summary in dark theme" /><br /><sub>Finance summary</sub></td>
  </tr>
</table>

## Planned features

- [ ] Habit creation and editing
- [ ] Daily completion tracking
- [ ] Current and best streak calculations
- [ ] Per-habit reminders
- [ ] Income and expense tracking
- [ ] Monthly totals and category summaries
- [ ] Search and transaction filters
- [ ] Light, dark, and system themes
- [ ] Material You dynamic color
- [ ] Offline-first support for habits and finance data
- [ ] Local persistence
- [ ] Localization for Arabic and English

## Tech stack

| Area | Technology |
| --- | --- |
| Language | Kotlin |
| UI | Jetpack Compose and Material 3 |
| Architecture | MVVM |
| Dependency injection | Koin |
| Navigation | Navigation Compose |
| Serialization | kotlinx.serialization |
| Build system | Gradle Kotlin DSL and version catalog |
| Android SDK | Min 26, target 37 |

## Getting started

**Requirements**

- Android Studio with the latest stable Android SDK
- JDK 17
- Android 8.0+ device or emulator

```bash
git clone https://github.com/ahmedNaser7/habitly.git
cd habitly
./gradlew assembleDebug
```

Open the project in Android Studio and run the `app` configuration on an emulator or physical device.

## Project structure

```text
app/src/main/java/com/naserdev/habitly/
├── data/
│   └── repository/
├── domain/
│   ├── entity/
│   └── repository/
├── presentation/
│   ├── design_system/
│   └── screens/
└── MainActivity.kt
```

## Contributing

Contributions and feature requests are welcome.

1. Fork the repository.
2. Create a feature branch.
3. Make focused changes.
4. Open a pull request.

## Author

**Ahmed Naser** ([`ahmednaser7`](https://github.com/ahmednaser7))

[Portfolio](https://ahmednaser7.github.io/protofilio)
