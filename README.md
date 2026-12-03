# OsosApp (project_yuqi)

App Android nativa en **Kotlin + Jetpack Compose**. Base del proyecto con navegación entre pantallas y tema visual propio con Material 3.

> Estado: en desarrollo temprano. Por ahora incluye el esqueleto de la app (login y pantalla principal) sobre el que construir la funcionalidad.

## Qué incluye

- **Navigation Compose**: `NavHost` con rutas para `LoginScreen` y `HomeScreen`.
- **Pantalla de login** con campos de usuario y contraseña (texto oculto).
- **Tema Material 3 personalizado** (`WholesomeTheme`): colores y tipografía propios.
- *Previews* de Compose para cada pantalla.
- Dependencias gestionadas con **Version Catalog** (`gradle/libs.versions.toml`).

## Estructura

```
app/src/main/java/com/example/ososapp/
  MainActivity.kt          Punto de entrada y grafo de navegación
  view/screens/            LoginScreen, HomeScreen
  view/theme/              Color, Type, Theme
```

## Ejecutar

Abre el proyecto en Android Studio y ejecuta la configuración `app`, o desde terminal:

```bash
./gradlew installDebug
```

Requisitos: JDK 11+, Android SDK 35 (minSdk 24).

## Stack

Kotlin 2.0 · Jetpack Compose · Material 3 · Navigation Compose · Gradle Kotlin DSL
