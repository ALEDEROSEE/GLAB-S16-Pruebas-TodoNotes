# Laboratorio 16: Pruebas en Jetpack Compose (TO-DO Notes)

Laboratorio 16 del curso **Programación en Móviles** de Tecsup (docente Benjamin Pareja). Contiene el codelab
*Advanced Android in Kotlin 05.1: Testing Basics* hecho paso a paso sobre la app **TO-DO Notes**, más un extra:
la pantalla de estadísticas pasa a **Jetpack Compose** y se prueba con `createComposeRule`.

El codelab ya está retirado y su proyecto base (`starter_code`, 2021) no compila con el JDK 25 de Android Studio,
así que el primer commit es el proyecto original tal como venía y el segundo es la migración.

## Video

[`demo/GLAB-S16-video-pruebas.mp4`](demo/GLAB-S16-video-pruebas.mp4) (4 min): la app funcionando, la salida real de
Gradle en los pasos clave, las 6 pruebas instrumentadas corriendo solas en el emulador y la versión con Compose.

## Qué se hizo

| Paso | Qué hay en el repositorio |
|------|---------------------------|
| Proyecto base | AGP 7.0.3 / Gradle 7.0.2 / Kotlin 1.5.31 → AGP 9.3.1 / Gradle 9.5.0 / Kotlin 2.2.10 integrado. Room pasa a KSP, data binding usa `com.android.legacy-kapt`, Safe Args 2.10.1, `namespace` y `buildConfig`. |
| 5 | `testLogging` para ver cada prueba en la terminal; una aserción que falla a propósito y luego se quita. |
| 6 | `StatisticsUtilsTest` con Hamcrest y `MatcherAssert.assertThat` (el de `org.junit.Assert` está deprecado). |
| 7 | Más pruebas y TDD: lista vacía (daba `NaN`) y `null` (lanzaba `NullPointerException`); después el arreglo. |
| 8 | `TasksViewModelTest` con AndroidX Test (`ApplicationProvider`, `AndroidJUnit4`) + Robolectric 4.18.1 e `includeAndroidResources`. |
| 9 | `InstantTaskExecutorRule` y `LiveDataTestUtil.getOrAwaitValue` adaptado a `Observer.onChanged(value: T)`. |
| 10 | Segunda prueba del ViewModel y `@Before`. |
| Extra Compose | `StatisticsScreen` (Compose) dentro del `StatisticsFragment` con `ComposeView`; `StatisticsScreenTest` (3 pruebas con `createComposeRule`) y `StatisticsIntegrationTest` (2 pruebas con la app real, Espresso + Compose). |

Resultado: **8 pruebas locales** y **6 pruebas instrumentadas** en verde. La historia completa está en
`git log --oneline --reverse` (un commit por cambio).

## Cómo correrlo

Requiere Android Studio con su JBR (JDK 25) y un emulador o teléfono con Android 7.0 (API 24) o superior.

```powershell
.\gradlew assembleDebug
.\gradlew testDebugUnitTest            # pruebas locales (JVM + Robolectric)
.\gradlew connectedDebugAndroidTest    # pruebas instrumentadas (necesita el emulador encendido)
```

Las pruebas de Compose comparan textos como `Active tasks: 60.0%`, así que asumen el emulador en inglés (con
otro idioma `String.format` puede usar coma decimal).

## Créditos

El código base es de Google (*android-testing*, rama `starter_code`, licencia Apache 2.0); su README original está
en [`docs/README-codelab-original.md`](docs/README-codelab-original.md) y la licencia en [`LICENSE`](LICENSE).
