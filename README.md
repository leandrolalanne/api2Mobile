# Recordatorios

Programación Mobile (Teclab). App Android en Kotlin con Jetpack Compose y Material 3 para consultar, crear y ver el detalle de recordatorios.

- **Actividad 1:** modelo, validaciones y una pantalla con datos simulados.
- **Actividad 2:** pantallas de listado, creación y detalle, ViewModel con StateFlow, repositorio en memoria y Navigation Compose.

## Cómo ejecutarlo

1. Abrir la carpeta del proyecto en Android Studio y esperar la sincronización de Gradle.
2. Elegir un emulador o un dispositivo y presionar **Run**.
3. Tests: `./gradlew test`

minSdk 26 · compileSdk 37

## Estructura

```
app/src/main/java/com/example/recordatorios/
├── MainActivity.kt
├── domain/       modelos, extensiones y colecciones
├── validation/   reglas de validación
├── data/         interfaz del repositorio, implementación en memoria y datos simulados
└── ui/
    ├── components/   tarjeta, campos del formulario y mensajes de estado
    ├── screens/      listado, formulario y detalle
    ├── state/        UiState de cada pantalla
    ├── viewmodel/    un ViewModel por pantalla
    ├── navegacion/   NavHost y rutas
    └── theme/
```

## Navegación

| Ruta | Pantalla | Argumentos |
|---|---|---|
| `lista` (inicial) | Listado de recordatorios | — |
| `crear` | Formulario de creación | — |
| `detalle/{id}` | Detalle del recordatorio | `id: Int` |

## Validaciones del formulario

- El título tiene al menos 4 caracteres sin contar los espacios del principio y del final.
- La descripción es opcional, con un máximo de 200 caracteres.
- La categoría tiene que ser una de las opciones.
- La prioridad es obligatoria.
- Guardar queda deshabilitado mientras el formulario es inválido o se está guardando.

## Probar los estados

El menú de la pantalla principal (⋮) permite simular la lista vacía, un error de carga y un error al guardar, y después restaurar los datos.
