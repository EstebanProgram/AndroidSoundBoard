# 🔊 Soundboard Android

Aplicación **Soundboard** desarrollada en **Android (Java)** que permite reproducir sonidos al pulsar botones y reasignarlos dinámicamente mediante una pulsación larga. Proyecto ideal para practicar el uso de audio, listeners y diálogos personalizados en Android.

---

## 🚀 Características

* Reproducción de sonidos mediante botones
* Asignación dinámica de sonidos a cada botón
* Pulsación corta para reproducir sonido
* Pulsación larga para cambiar el sonido asignado
* Uso de diálogos interactivos
* Interfaz simple e intuitiva

---

## 🛠️ Tecnologías usadas

* **Lenguaje:** Java
* **IDE:** Android Studio
* **SDK:** Android SDK
* **Audio:** `MediaPlayer`
* **UI:** XML Layouts
* **Librerías externas:**

  * Material Dialogs (`com.afollestad.materialdialogs`)

---

## 📂 Estructura del proyecto

```
app/
 ├── java/com/example/tar_soundboard/
 │    └── MainActivity.java
 │
 ├── res/
 │    ├── raw/             # Archivos de sonido
 │    └── layout/
 │         └── activity_main.xml
```

---

## 🧠 Funcionamiento de la app

1. La aplicación muestra varios botones.
2. Cada botón tiene asignado un sonido.
3. **Pulsación corta:** reproduce el sonido asignado.
4. **Pulsación larga:** abre un diálogo para seleccionar otro sonido.
5. La asignación se actualiza y se mantiene durante la ejecución de la app.

---

## ▶️ Cómo ejecutar el proyecto

1. Clona el repositorio:

```bash
git clone https://github.com/tu-usuario/tu-repositorio.git
```

2. Abre el proyecto en **Android Studio**
3. Sincroniza Gradle
4. Ejecuta la app en un emulador o dispositivo físico

---

## 📌 Posibles mejoras futuras

* Liberar correctamente los recursos de `MediaPlayer`
* Guardar asignaciones de sonidos (SharedPreferences)
* Añadir más botones y sonidos
* Control de volumen
* Animaciones al pulsar botones

---

## 👨‍💻 Autor

Desarrollado por **Esteban**

---

## 📄 Licencia

Proyecto de uso educativo y personal. Se permite su modificación y reutilización libremente.

---

⭐ Si te gusta el proyecto, ¡no olvides darle una estrella en GitHub!
