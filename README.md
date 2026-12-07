# AppRollMaster 

**AppRollMaster** es una aplicación móvil nativa para Android desarrollada en **Kotlin** que facilita la gestión sincronizada en tiempo real de partidas de rol de mesa multijugador entre un Director de Juego (**Máster**) y varios **Jugadores**.

El proyecto forma parte del Proyecto Final del Ciclo Formativo de Grado Superior en **Desarrollo de Aplicaciones Multiplataforma (DAM)**.

---

## Funcionalidades principales

* **Autenticación y perfiles de usuario:** Registro e inicio de sesión seguro mediante Firebase Authentication con gestión de perfil personal.
* **Gestión polimórfica de héroes:** Creación, edición y eliminación de personajes diferenciados por clase (`Guerrero` con puntos de furia y `Mago` con puntos de maná) persistidos en Cloud Firestore.
* **Salas multijugador con código único:** Creación de partidas con selección de escenario ambiental y generación automática de códigos alfanuméricos únicos de 6 caracteres (`A7K9M2`) verificados contra colisiones.
* **Configuración de encuentros (Rol Máster):** Selección de enemigos predefinidos a partir de un bestiario base (`MonstruoBase`) e incorporación al combate.
* **Mesa de combate en tiempo real (`CombatTableActivity`):**
    * Sorteo automático de iniciativa y control estricto de turnos.
    * Tiradas de ataque `D20` animadas con cálculo de impactos, críticos, pifias y reducción automática de Puntos de Salud (PS) frente a la Clase de Armadura (CA).
    * Panel de efectos sonoros sincronizados para el Máster mediante `MediaPlayer` con liberación automática de recursos.

---

## Stack tecnológico y versiones

* **Lenguaje:** Kotlin
* **IDE:** Android Studio (Ladybug / Meerkat o superior)
* **SDK Mínimo (`minSdk`):** API 24 (Android 7.0 Nougat)
* **SDK Objetivo (`targetSdk`):** API 34 / 35
* **Interfaz de usuario:** XML con Material Design 3 y `ViewBinding`
* **Backend y sincronización:**
    * Firebase Authentication
    * Cloud Firestore (listeners en tiempo real mediante `addSnapshotListener`)
* **Testing:** JUnit 4

---

## Estructura del proyecto

```text
app/src/
├── main/
│   ├── java/com/example/approllmaster/
│   │   ├── models/          # Modelos de datos (Usuario, Personaje, Guerrero, Mago, Partida, Combatiente, MonstruoBase)
│   │   ├── repository/      # Capa de acceso a datos y autenticación (AuthRepository, etc.)
│   │   └── *Activity.kt     # Actividades y adaptadores RecyclerView de la interfaz
│   └── res/
│       ├── drawable/        # Avatares, fondos de escenarios e iconos
│       ├── layout/          # Vistas XML y diálogos personalizados
│       └── raw/             # Efectos de sonido en formato .mp3 para el Máster
└── test/
    └── java/com/example/approllmaster/
        └── CombateYPersonajesTest.kt  # Suite de pruebas unitarias (JUnit 4)
firestore.rules              # Reglas de seguridad granulares de Cloud Firestore
```

---

## Instalación y configuración en Android Studio

1. **Clonar el repositorio:**
   ```bash
   git clone https://github.com/JoanneZamorano/AppRollMaster.git
   ```
2. **Abrir en Android Studio:**
    * Selecciona **File > Open** y elige la carpeta raíz `AppRollMaster`.
    * Espera a que Gradle sincronice todas las dependencias.

3. **Configurar Firebase:**
    * Crea un proyecto en [Firebase Console](https://console.firebase.google.com/) y registra una app Android con el paquete `com.example.approllmaster`.
    * Descarga el archivo **`google-services.json`** y colócalo dentro de la carpeta `app/`.
    * Activa **Authentication** (proveedor *Correo electrónico/Contraseña*) y **Cloud Firestore**.
    * En la pestaña **Reglas (Rules)** de Cloud Firestore, copia y publica el contenido del archivo **`firestore.rules`** incluido en la raíz de este repositorio.

4. **Ejecutar la aplicación:**
    * Selecciona un emulador Android (API 24+) o un dispositivo físico con depuración USB activada y pulsa **Run (`Shift + F10`)**.
    * *Nota:* Para probar la sincronización multijugador en tiempo real, se recomienda lanzar dos emuladores simultáneamente (uno actuando como Máster y otro como Jugador).

---

## Ejecución de pruebas unitarias

Para validar la lógica de negocio (herencia de clases, límites de puntos de vida, ordenación de turnos y cálculo de ataques):

1. Navega en Android Studio a `app/src/test/java/com/example/approllmaster/CombateYPersonajesTest.kt`.
2. Haz clic derecho sobre la clase y selecciona **Run 'CombateYPersonajesTest'**, o ejecuta desde la terminal:
   ```bash
   ./gradlew testDebugUnitTest
   ```