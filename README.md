# Recordatorios

Actividad 1 de Programación Mobile (Teclab). App Android en Kotlin con Jetpack Compose y Material 3 que muestra una lista de recordatorios con datos simulados.

## Cómo ejecutarlo

1. Abrir la carpeta del proyecto en Android Studio y esperar la sincronización de Gradle.
2. Elegir un emulador o un dispositivo y presionar **Run**.
3. Tests: `./gradlew test`

minSdk 26 · compileSdk 37

## Estructura

```
app/src/main/java/com/example/recordatorios/
├── MainActivity.kt
├── domain/       modelos (data y sealed classes), extensiones y colecciones
├── validation/   reglas de validación
├── data/         datos simulados
└── ui/           pantalla, tarjeta y tema
```

## Validaciones

- El id tiene que ser mayor a 0.
- El título es obligatorio y tiene entre 3 y 60 caracteres.
- La descripción es opcional, con un máximo de 200 caracteres.
- Un recordatorio pendiente no puede tener la fecha límite vencida.

Los recordatorios que no pasan la validación no se muestran y quedan registrados en Logcat (`DatosSimulados`).
