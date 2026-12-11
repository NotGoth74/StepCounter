# StepCounter — Contador de pasos en Kotlin

Práctica de **Sensores**: aplicación Android que usa `SensorManager` y el sensor `Sensor.TYPE_STEP_COUNTER` para mostrar pasos acumulados desde una referencia guardada para el día actual. Permite reiniciar el conteo y conserva la referencia con `SharedPreferences`.

## Requisitos

- Android Studio con JDK 17 y SDK de Android 34.
- Gradle compatible con Android Gradle Plugin 8.5.2 y Kotlin 1.9.24 (la guía usa esas versiones).
- Un teléfono Android con sensor `TYPE_STEP_COUNTER`. El emulador habitualmente no ofrece este sensor.
- Android 10+ solicita permiso de **actividad física** (`ACTIVITY_RECOGNITION`).

## Instrucciones de ejecución

1. Descomprimir la carpeta `StepCounter` y abrirla en Android Studio (**File > Open**).
2. Esperar la sincronización de Gradle. Si Android Studio solicita instalar SDK 34, aceptar.
3. Conectar un dispositivo compatible, con depuración USB activada.
4. Ejecutar la aplicación desde **Run**.
5. Autorizar el permiso de actividad física si el sistema lo solicita.
6. Caminar con el teléfono y observar el contador. La primera lectura establece el punto inicial; algunos sensores entregan los pasos en lotes.
7. Usar **Reiniciar conteo** para fijar una nueva referencia.

> **Importante:** el conteo mostrado no reconstruye todos los pasos desde medianoche. La primera lectura del día se usa como línea base. La app registra eventos mientras está abierta/en primer plano, aunque el sensor hardware puede mantener su contador acumulado. No incluye historial diario persistente ni servicio de fondo.

## Archivos principales

- `app/src/main/java/com/example/stepcounter/MainActivity.kt`: obtiene y registra el sensor; gestiona permiso y pantalla.
- `app/src/main/java/com/example/stepcounter/StepStore.kt`: guarda fecha y referencia del conteo.
- `app/src/main/res/layout/activity_main.xml`: interfaz del contador.
- `app/src/main/AndroidManifest.xml`: permiso y declaración del sensor opcional.
- `REFLEXION.md`: respuestas a las cinco preguntas.

## Publicación y entrega

Subir **todo el proyecto** a un repositorio público llamado, por ejemplo, `StepCounter`. Comprobar en una ventana de incógnito que `README.md` y `REFLEXION.md` sean visibles sin iniciar sesión. Entregar la URL del repositorio.

## Estado de las pruebas

Código preparado a partir de la guía de clase. **Pendiente de compilación y prueba en un teléfono real**; no se declara una prueba de hardware que no se haya realizado.

### Nota sobre Gradle Wrapper

Se incluye la configuración `gradle/wrapper/gradle-wrapper.properties`, pero el paquete **no incluye** `gradle-wrapper.jar` ni los lanzadores `gradlew`/`gradlew.bat`. Si Android Studio solicita configurar Gradle al importar, utiliza una instalación local de Gradle **8.7** o genera el wrapper con `gradle wrapper --gradle-version 8.7` desde una terminal con Gradle instalado. Después de generarlo, incluye los archivos de wrapper en GitHub para que otras personas puedan compilar el proyecto con facilidad.
