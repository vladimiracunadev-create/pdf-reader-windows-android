# Evidencia de release v0.3.4

Estado: **PUBLICADO; ARTEFACTOS DESCARGADOS, HASHES Y FIRMA VERIFICADOS; SIN COBERTURA FUNCIONAL PROPIA** el 2026-12-01. Release: https://github.com/vladimiracunadev-create/pdf-reader-windows-android/releases/tag/v0.3.4. Commit/tag: `467f2b7de0cabda5198995b7ad4e44c022e008f5` / `v0.3.4`.

No se ejecutaron suites funcionales sobre esta versión. Lo que sigue distingue explícitamente lo verificado de lo no ejecutado, y no presenta ningún gate verde como prueba de flujo de lectura.

## Alcance de la versión

`0.3.4` es mantenimiento de dependencias. No modifica `src/`, `desktop/` ni el código Java de Android. Sube `electron` a `44.11.6`, Capacitor a `8.6.2` en `core`/`android`/`cli`, regenera `android/capacitor.settings.gradle`, y coordina versión, `versionCode 7` y documentación. Integra los PR de dependabot #28 y #25, cerrados con el diagnóstico correspondiente.

## Evidencia previa al tag

| Gate | Estado |
|---|---|
| Versión coordinada (`package.json`, app, Android, sitio y docs) | PASS · `0.3.4`, Android `versionCode 7`; `version_probe --verify` sin marcadores actuales en `0.3.3` |
| Pruebas Node y estructura | PASS · 29/29 Node, `pnpm verify` OK |
| Advisories del runtime distribuido | PASS · `pnpm verify:runtime` sin advisories en OSV.dev para `electron@44.11.6`, `pdfjs-dist@6.5.438`, `@capacitor/core@8.6.2` y `@capacitor/share@8.0.3` |
| Auditoría de dependencias de producción | PASS · `pnpm audit --prod --audit-level high` sin vulnerabilidades conocidas |
| Documentación integral | PASS · 20 Markdown y 20 PDF regenerados, enlaces, tablas y UTF-8 |
| Landing y Pages | PASS · `pnpm build:pages` |
| Sincronización Android | PASS · `pnpm android:sync` deja `android/` sin diferencias; es el gate `git diff --exit-code -- android` de CI |
| CI del PR de integración | PASS · [run `46736743738`](https://github.com/vladimiracunadev-create/pdf-reader-windows-android/actions/runs/46736743738), tres jobs |
| Electron E2E | **NO EJECUTADO** sobre `0.3.4` |
| Web localhost E2E | **NO EJECUTADO** sobre `0.3.4` |
| Android Emulator E2E | **NO EJECUTADO** sobre `0.3.4` |
| Corpus PDF de 16 variantes | **NO EJECUTADO** sobre `0.3.4` |
| Android físico | **NO EJECUTADO** |

## Automatización remota

| Ejecución | Resultado |
|---|---|
| [Release `46747959120`](https://github.com/vladimiracunadev-create/pdf-reader-windows-android/actions/runs/46747959120) | PASS · contrato tag/versión/notas (19s), APK release firmado (2m30s), instaladores Windows y publicación |

El job Android del workflow comprueba por su cuenta la firma con `apksigner`, el `badging` contra `package.json`, la ausencia de permisos prohibidos y la presencia de `assets/public/vendor/pdf.worker.mjs` dentro del APK.

## Descarga exacta del release

Los cuatro archivos se descargaron con `gh release download v0.3.4` —por tag explícito, no por `latest`— en un directorio nuevo y vacío. `sha256sum -c SHA256SUMS.txt` devolvió OK en los tres artefactos.

| Artefacto público | Bytes | SHA-256 | Resultado posterior a descarga |
|---|---|---|---|
| `PDF-Reader-Android-v0.3.4.apk` | 6212429 | `d2956ec3675a41d3091fde6f447cdfc131387e779a975baeae1f82f331d9f443` | PASS · hash, firma, metadatos y contenido |
| `PDF-Reader-Windows-0.3.4-x64-Portable.exe` | 122101679 | `03ef3979a491291918cab0fcb6caec3e9cf652a711e8b80173e15386f1e1d3c4` | PASS · hash y tamaño; **ejecución NO VERIFICADA** |
| `PDF-Reader-Windows-0.3.4-x64-Setup.exe` | 138964785 | `708b3fc0259d0e2f71128a04f2f510af40bf02b94f99ed793cea959a6d338fa1` | PASS · hash y tamaño; **ejecución NO VERIFICADA** |

El fichero de checksums lista basenames reales (`./PDF-Reader-...`), no rutas internas de CI.

### APK firmado publicado

Verificado sobre el APK descargado, con `apksigner` y `aapt2` de build-tools 36.0.0:

- Paquete `cl.vladimiracunadev.pdfreader`, `versionName=0.3.4`, `versionCode=7`, target/compile SDK 36.
- Firma APK Signature Scheme v2 y v3, RSA 4096, un único firmante; certificado SHA-256 `8005f1d679b970f43f0c627ff3b668daafa3a4af9c7abbe6afa7cb19b2cb1a12`.
- Ese certificado es **el mismo** registrado para `v0.3.3`, así que el APK se instala como actualización sin cambiar la identidad criptográfica de la app.
- Solo declara `DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`; no declara Internet ni permisos generales de almacenamiento.
- Contenido real del paquete: `assets/public/vendor/pdf.worker.mjs` (2436164 B) y `assets/public/app.js` con `APP_VERSION='0.3.4'`. Es decir, el artefacto no viaja vacío ni con la versión anterior incrustada.

## Límites que no se convertirán en PASS

- **No se instaló ni se ejecutó ningún artefacto de `0.3.4`.** No hubo instalación limpia en emulador ni en teléfono, no se abrió un PDF, y los instaladores Windows no se ejecutaron. Verificar hash, firma y contenido de un paquete no es verificar que la aplicación funciona.
- Las suites E2E Electron (47), Web localhost (21) y Android emulador (21), y el corpus de 16 PDF, no se reejecutaron sobre `0.3.4`.
- La evidencia funcional de referencia sigue siendo la de [`release-evidence-v0.3.3.md`](release-evidence-v0.3.3.md). Es una línea base razonable porque `0.3.4` no cambia código de producto —el `app.js` empaquetado solo difiere en la constante de versión—, pero no es evidencia de `0.3.4` y no se presenta como tal.
- La prueba en teléfono Android físico permanece no ejecutada y no se infiere del emulador.
