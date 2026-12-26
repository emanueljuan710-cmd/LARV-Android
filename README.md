# LARV — Android starter

Primera versión de interfaz (v0.1.0) hecha con Kotlin y Jetpack Compose.

## Abrir
1. Instala Android Studio.
2. Descomprime este proyecto.
3. En Android Studio selecciona **Open** y elige la carpeta `LARV-Android`.
4. Espera a que Gradle sincronice.
5. Conecta un Android con depuración USB o crea un emulador.
6. Pulsa **Run**.

## Qué funciona en esta primera versión
- Navegación Inicio / Buscar / Biblioteca / Artistas.
- Búsqueda local dentro de una pequeña lista de canciones de demostración.
- Crear playlists (en memoria durante la sesión).
- Marcar y desmarcar favoritos (en memoria durante la sesión).
- Mini reproductor visual de demostración.

## Lo que todavía falta
Esta versión todavía no reproduce audio real ni guarda datos permanentemente. Tampoco incluye un catálogo musical. La siguiente etapa será integrar reproducción de archivos de audio autorizados, persistencia local y después un catálogo/API con licencias adecuadas. Letras y descargas sin conexión dependerán de los derechos y permisos del proveedor musical.

Las canciones y artistas de demostración solo son datos de muestra; no se incluye audio.


## Identidad visual actualizada
- Paleta monocromática mate: blanco, grises y negro.
- Sin acentos morados ni degradados de color.
- Navegación simple con cuatro secciones: Inicio, Buscar, Biblioteca y Artistas.
- Controles principales con iconos familiares y etiquetas claras.

## Obtener un APK sin instalar Android Studio (usando GitHub Actions)

Este proyecto incluye `.github/workflows/build-apk.yml`, que compila un APK de prueba en GitHub Actions.

1. En GitHub, crea un repositorio nuevo llamado `LARV-Android`.
2. Sube todos los archivos y carpetas de este proyecto al repositorio (incluida la carpeta oculta `.github`).
3. Abre la pestaña **Actions** del repositorio.
4. Entra en **Build LARV APK** y pulsa **Run workflow** si no se inició automáticamente al subir el código.
5. Cuando termine correctamente, abre la ejecución y descarga el artefacto **LARV-debug-apk**.
6. Descomprime el artefacto descargado; dentro estará `app-debug.apk`. Pásalo a tu Android e instálalo.

Es un APK de depuración para pruebas, no una versión publicada en Play Store. Android puede pedirte que autorices la instalación desde la aplicación que abre el archivo. Instala únicamente APKs que tú mismo hayas compilado y cuyo origen controles.
