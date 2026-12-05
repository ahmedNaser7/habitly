# 🌿 Habitly

### Calm habits. Clear money.

A native Android app that combines a gentle habit tracker with a simple personal finance log, in one quiet, Material 3 experience.

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)
![Material 3](https://img.shields.io/badge/Material%203-757575?style=for-the-badge&logo=materialdesign&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-02303A?style=for-the-badge&logo=gradle&logoColor=white)

![Top language](https://img.shields.io/github/languages/top/YOUR_USERNAME/habitly?style=flat-square&color=7F52FF)
![Languages count](https://img.shields.io/github/languages/count/YOUR_USERNAME/habitly?style=flat-square)
![Repo size](https://img.shields.io/github/repo-size/YOUR_USERNAME/habitly?style=flat-square)
![Last commit](https://img.shields.io/github/last-commit/YOUR_USERNAME/habitly?style=flat-square)
![License](https://img.shields.io/github/license/YOUR_USERNAME/habitly?style=flat-square)
![PRs welcome](https://img.shields.io/badge/PRs-welcome-brightgreen?style=flat-square)

</div>

---

## ✨ Overview

Most habit apps nag and most budget apps overwhelm. **Habitly** keeps both simple:

- ✅ Check off routines with a single tap and watch streaks grow without pressure.
- 💸 Log income and expenses in seconds and see where your month stands at a glance.
- 🔔 Get gentle reminders at the exact times you choose.
- 🎨 Enjoy a native look with dynamic color and light, dark or system themes.

<div align="center">
<img src="screenshots/02-home.png" width="230" alt="Home dashboard" />
<img src="screenshots/03-habits-today.png" width="230" alt="Today's habits" />
<img src="screenshots/06-transactions.png" width="230" alt="Transactions" />
<img src="screenshots/08-finance-summary.png" width="230" alt="Monthly summary" />
</div>

## 📱 Screenshots

### Onboarding

<table>
  <tr>
    <td align="center"><img src="screenshots/01-onboarding-habits.png" width="220" alt="Onboarding: build calm daily habits" /><br /><sub>Calm daily habits</sub></td>
    <td align="center"><img src="screenshots/01b-onboarding-money.png" width="220" alt="Onboarding: simple money clarity" /><br /><sub>Simple money clarity</sub></td>
    <td align="center"><img src="screenshots/01c-onboarding-reminders.png" width="220" alt="Onboarding: gentle daily reminders" /><br /><sub>Gentle daily reminders</sub></td>
  </tr>
</table>

### Home and habits

<table>
  <tr>
    <td align="center"><img src="screenshots/02-home.png" width="220" alt="Home dashboard" /><br /><sub>Home dashboard</sub></td>
    <td align="center"><img src="screenshots/03-habits-today.png" width="220" alt="Today's habits" /><br /><sub>Today's habits</sub></td>
    <td align="center"><img src="screenshots/02b-all-habits.png" width="220" alt="All habits" /><br /><sub>All habits</sub></td>
  </tr>
  <tr>
    <td align="center"><img src="screenshots/05-habit-detail.png" width="220" alt="Habit detail with streaks" /><br /><sub>Habit detail and streaks</sub></td>
    <td align="center"><img src="screenshots/04-new-habit.png" width="220" alt="Create a new habit" /><br /><sub>Create or edit a habit</sub></td>
    <td></td>
  </tr>
</table>

### Finance

<table>
  <tr>
    <td align="center"><img src="screenshots/06-transactions.png" width="220" alt="Transactions list" /><br /><sub>Transactions</sub></td>
    <td align="center"><img src="screenshots/07-add-transaction.png" width="220" alt="Add transaction sheet" /><br /><sub>Quick add sheet</sub></td>
    <td align="center"><img src="screenshots/08-finance-summary.png" width="220" alt="Monthly summary" /><br /><sub>Monthly summary</sub></td>
  </tr>
  <tr>
    <td align="center"><img src="screenshots/02c-month-balance.png" width="220" alt="Month balance" /><br /><sub>Month balance</sub></td>
    <td align="center"><img src="screenshots/02d-add-expense.png" width="220" alt="Add expense entry" /><br /><sub>Add expense</sub></td>
    <td align="center"><img src="screenshots/02e-add-income.png" width="220" alt="Add income entry" /><br /><sub>Add income</sub></td>
  </tr>
</table>

### Settings

<table>
  <tr>
    <td align="center"><img src="screenshots/09-settings.png" width="220" alt="Settings" /><br /><sub>Theme, dynamic color, reminders, currency</sub></td>
  </tr>
</table>

## 🚀 Features

| Area | What you get |
| --- | --- |
| **Habits** | One-tap check-off, Today view with All / Remaining / Done filters, daily or weekday frequency, custom icons and accent colors |
| **Streaks** | Current streak, best streak, 30-day completion rate and a 4-week calendar per habit |
| **Reminders** | Per-habit reminder time with notification permission handling |
| **Money** | Income and expense entries with categories, dates and optional notes |
| **Insights** | Monthly net balance, income vs. spent bar and spending by category |
| **Search** | Search and filter transactions by All, Expense or Income |
| **Personalization** | Light, dark and system themes, Material You dynamic color, currency selection |

## 🧰 Tech Stack

> Adjust this table to match what your project actually uses.

| Layer | Technology |
| --- | --- |
| Language | [Kotlin](https://kotlinlang.org/) |
| UI | [Jetpack Compose](https://developer.android.com/jetpack/compose), [Material 3](https://m3.material.io/) |
| Architecture | MVVM with unidirectional data flow |
| Async | Kotlin Coroutines and Flow |
| Local storage | Room (habits, streaks, transactions), DataStore (settings) |
| Dependency injection | Hilt |
| Navigation | Navigation Compose |
| Background work | WorkManager / AlarmManager for reminders |
| Build | Gradle (Kotlin DSL), version catalog |
| Min SDK | 26 (Android 8.0) |

## 🏗️ Architecture

```text
app/
└── src/main/java/com/yourname/habitly/
    ├── data/          # Room entities, DAOs, repositories, DataStore
    ├── domain/        # Models and use cases (streaks, monthly totals)
    ├── ui/
    │   ├── home/      # Home dashboard
    │   ├── habits/    # Today, all habits, detail, edit
    │   ├── finance/   # Transactions, add entry, summary, month balance
    │   ├── settings/  # Theme, dynamic color, reminders, currency
    │   └── theme/     # Material 3 colors, typography, shapes
    ├── notifications/ # Reminder scheduling and receivers
    └── di/            # Hilt modules
```

## ⚙️ Getting Started

**Requirements:** Android Studio (latest stable), JDK 17, an Android 8.0+ device or emulator.

```bash
# 1. Clone the repository
git clone https://github.com/YOUR_USERNAME/habitly.git

# 2. Open it in Android Studio and let Gradle sync

# 3. Run on a device or emulator
./gradlew installDebug
```

## 🗺️ Roadmap

- [x] Habit tracking with streaks and reminders
- [x] Income and expense logging with monthly summary
- [x] Dark theme and dynamic color
- [ ] Light theme polish
- [ ] Home screen widgets
- [ ] Data export (CSV)
- [ ] Budgets and category limits
- [ ] Cloud backup

## 🤝 Contributing

Contributions, issues and feature requests are welcome.

1. Fork the project
2. Create your branch: `git checkout -b feature/amazing-feature`
3. Commit your changes: `git commit -m "Add amazing feature"`
4. Push to the branch: `git push origin feature/amazing-feature`
5. Open a pull request

## 📄 License

Distributed under the MIT License. See [`LICENSE`](LICENSE) for details.

## 👤 Author

**Ahmed Naser** ([@3bnaser](https://github.com/3bnaser))

Portfolio: [ahmednaser7.github.io/protofilio](https://ahmednaser7.github.io/protofilio)

<div align="center">

If you like Habitly, give it a ⭐

</div>
