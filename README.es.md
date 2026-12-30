# CalNotas

[English](README.md) | **Español**

<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android%208.0%2B-green?style=flat-square&logo=android" alt="Platform Android 8.0+"/>
  <img src="https://img.shields.io/badge/Kotlin-2.4.20-purple?style=flat-square&logo=kotlin" alt="Kotlin"/>
  <img src="https://img.shields.io/badge/Jetpack%20Compose-Material%203%20Expressive-blue?style=flat-square" alt="Jetpack Compose M3 Expressive"/>
  <img src="https://img.shields.io/badge/License-MIT-yellow?style=flat-square" alt="License"/>
  <img src="https://img.shields.io/github/v/release/dony-aep/calnotas?style=flat-square" alt="Release"/>
  <img src="https://img.shields.io/github/downloads/dony-aep/calnotas/total?style=flat-square&color=brightgreen" alt="Downloads"/>
</p>

CalNotas es una app de Android para estudiantes. Calcula la nota final de una materia y la nota mínima que te falta para aprobarla.

**[Descargar la última versión](https://github.com/dony-aep/calnotas/releases/latest)** · [Historial de cambios](CHANGELOG.es.md)

## Capturas de pantalla

| Inicio | Calculadora estándar | Calculadora personalizada |
|:---:|:---:|:---:|
| <img src="docs/screenshots/home-screen.png" width="250" alt="Inicio"/> | <img src="docs/screenshots/default-calculator-screen.png" width="250" alt="Calculadora estándar"/> | <img src="docs/screenshots/custom-calculator-screen.png" width="250" alt="Calculadora personalizada"/> |

| Ayuda | Configuración | Buscar actualizaciones |
|:---:|:---:|:---:|
| <img src="docs/screenshots/help-screen.png" width="250" alt="Ayuda"/> | <img src="docs/screenshots/settings-screen.png" width="250" alt="Configuración"/> | <img src="docs/screenshots/update-screen.png" width="250" alt="Buscar actualizaciones"/> |

## Funcionalidades

**Calculadora estándar**, con el sistema de evaluación de la Universidad Americana (Colombia)
- Seis notas en tres cortes que pesan 30 %, 30 % y 40 %, en una escala de 0 a 5
- El resultado se actualiza mientras escribes
- Te dice la nota mínima que necesitas en los campos vacíos para aprobar

**Calculadora personalizada**, para cualquier otro sistema de evaluación
- Tus propios campos, cada uno con su nombre, su porcentaje y su nota
- Una barra muestra cómo se reparten los porcentajes y cuánto falta para llegar a 100 %
- Eliges la nota mínima para aprobar y puedes guardar la calculadora en el teléfono

**La app**
- Tema claro, oscuro o el del sistema, con los colores de tu fondo de pantalla en Android 12 o posterior
- Español e inglés
- Busca versiones nuevas y muestra qué cambió

## Instalación

Necesitas Android 8.0 o posterior. Descarga `calnotas_v<version>_release.apk` desde [Releases](https://github.com/dony-aep/calnotas/releases/latest) y ábrelo en tu teléfono.

## Tecnologías

- Kotlin 2.4.20, Jetpack Compose y Material 3 Expressive
- Navigation Compose y DataStore Preferences
- Retrofit y OkHttp
- Iconos de [Lucide](https://lucide.dev)

Para compilarla necesitas JDK 21:

```bash
./gradlew assembleDebug
```

## Licencia

[MIT](LICENSE) · Hecha por [dony.](https://github.com/dony-aep)
