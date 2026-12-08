# Evidencia de v0.4.0

Estado: **SIN PUBLICAR**. No hay tag ni artefactos descargables. Todo lo siguiente se ejecutó el 2026-12-08 sobre builds locales.

| Gate | Estado |
|---|---|
| `pnpm release:check` | PASS |
| Gradle `test assembleDebug assembleDebugAndroidTest assembleRelease` | PASS · JDK 21 |
| Android Emulator API 36.1, APK debug | PASS · 21/21, incluido el corpus de 16 PDF |
| Electron E2E, build local | PASS · 47/47 |
| Web localhost E2E | PARCIAL · 20 PASS; WEB-005A BLOCKED porque Edge headless rechaza la pantalla completa |

Una ejecución Android anterior se detuvo en el corpus porque el selector de archivos del emulador dejó de responder; la repetición completa pasó.

## No ejecutado

- Apertura de un PDF desde otra aplicación y asistente de lector predeterminado en Android.
- Teclado en pantalla sobre el buscador.
- Android 8.0 a 15 y Android 17: solo se probó API 36.1.
- Actualización instalada sobre `v0.3.4` y APK release firmado.
- Teléfono físico.
- Instaladores Windows empaquetados.
