# Evidencia de v0.4.0

Estado: **PUBLICADO** el 2026-12-08: [release v0.4.0](https://github.com/vladimiracunadev-create/pdf-reader-windows-android/releases/tag/v0.4.0), tag sobre `6c2a742ff66da3204f98925ff142e0e6cc4a81c2`. Las pruebas funcionales se ejecutaron antes del tag sobre builds locales; los artefactos publicados no se descargaron ni ejecutaron.

| Gate | Estado |
|---|---|
| `pnpm release:check` | PASS |
| Gradle `test assembleDebug assembleDebugAndroidTest assembleRelease` | PASS · JDK 21 |
| Android Emulator API 36.1, APK debug | PASS · 21/21, incluido el corpus de 16 PDF |
| Electron E2E, build local | PASS · 47/47 |
| Web localhost E2E | PARCIAL · 20 PASS; WEB-005A BLOCKED porque Edge headless rechaza la pantalla completa |

Una ejecución Android anterior se detuvo en el corpus porque el selector de archivos del emulador dejó de responder; la repetición completa pasó.

## Release publicado

[Workflow `48098198783`](https://github.com/vladimiracunadev-create/pdf-reader-windows-android/actions/runs/48098198783): PASS. El APK se firmó con esquemas v2 y v3, un firmante, certificado SHA-256 `8005f1d679b970f43f0c627ff3b668daafa3a4af9c7abbe6afa7cb19b2cb1a12`, el mismo de `v0.3.4`.

Hashes informados por la API de GitHub (no recalculados sobre una descarga):

| Artefacto | Bytes | SHA-256 |
|---|---|---|
| `PDF-Reader-Android-v0.4.0.apk` | 6504224 | `448e7a247d86488682034e22a044508465085f9b1cc5afafdabbc7d243b9bd6c` |
| `PDF-Reader-Windows-0.4.0-x64-Portable.exe` | 122467258 | `f66846b15acfc4fed2c7901d1c1ce971a9c593c9287268361f4b0e74a35bde25` |
| `PDF-Reader-Windows-0.4.0-x64-Setup.exe` | 139452272 | `8c0db71f7671bff09a0e9a1b698832116e337dc425b31257563101d77b60a0c3` |

## No ejecutado

- Apertura de un PDF desde otra aplicación y asistente de lector predeterminado en Android.
- Teclado en pantalla sobre el buscador.
- Android 8.0 a 15 y Android 17: solo se probó API 36.1.
- Instalación del APK publicado, limpia o como actualización sobre `v0.3.4`.
- Teléfono físico.
- Instaladores Windows empaquetados.
