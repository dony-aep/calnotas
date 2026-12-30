# CalNotas

**English** | [Español](README.es.md)

<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android%208.0%2B-green?style=flat-square&logo=android" alt="Platform Android 8.0+"/>
  <img src="https://img.shields.io/badge/Kotlin-2.4.20-purple?style=flat-square&logo=kotlin" alt="Kotlin"/>
  <img src="https://img.shields.io/badge/Jetpack%20Compose-Material%203%20Expressive-blue?style=flat-square" alt="Jetpack Compose M3 Expressive"/>
  <img src="https://img.shields.io/badge/License-MIT-yellow?style=flat-square" alt="License"/>
  <img src="https://img.shields.io/github/v/release/dony-aep/calnotas?style=flat-square" alt="Release"/>
  <img src="https://img.shields.io/github/downloads/dony-aep/calnotas/total?style=flat-square&color=brightgreen" alt="Downloads"/>
</p>

CalNotas is an Android app for students. It works out the final grade of a course and the minimum grade you still need to pass.

**[Download the latest version](https://github.com/dony-aep/calnotas/releases/latest)** · [Changelog](CHANGELOG.md)

## Screenshots

| Home | Standard calculator | Custom calculator |
|:---:|:---:|:---:|
| <img src="docs/screenshots/home-screen.png" width="250" alt="Home"/> | <img src="docs/screenshots/default-calculator-screen.png" width="250" alt="Standard calculator"/> | <img src="docs/screenshots/custom-calculator-screen.png" width="250" alt="Custom calculator"/> |

| Help | Settings | Check for updates |
|:---:|:---:|:---:|
| <img src="docs/screenshots/help-screen.png" width="250" alt="Help"/> | <img src="docs/screenshots/settings-screen.png" width="250" alt="Settings"/> | <img src="docs/screenshots/update-screen.png" width="250" alt="Check for updates"/> |

## Features

**Standard calculator**, with the grading system of Universidad Americana (Colombia)
- Six grades in three terms worth 30%, 30% and 40%, on a 0–5 scale
- The result updates as you type
- Tells you the minimum grade you need in the empty fields to pass

**Custom calculator**, for any other grading system
- Your own fields, each with its name, percentage and grade
- A bar shows how the percentages are split and how much is left to reach 100%
- You choose the passing grade and can save the calculator on the phone

**The app**
- Light, dark or system theme, with the colors of your wallpaper on Android 12 and later
- Spanish and English
- Checks for new versions and shows what changed

## Installation

You need Android 8.0 or later. Download `calnotas_v<version>_release.apk` from [Releases](https://github.com/dony-aep/calnotas/releases/latest) and open it on your phone.

## Tech stack

- Kotlin 2.4.20, Jetpack Compose and Material 3 Expressive
- Navigation Compose and DataStore Preferences
- Retrofit and OkHttp
- [Lucide](https://lucide.dev) icons

To build it you need JDK 21:

```bash
./gradlew assembleDebug
```

## License

[MIT](LICENSE) · Made by [dony.](https://github.com/dony-aep)
