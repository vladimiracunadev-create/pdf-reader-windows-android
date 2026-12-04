# Evidencia de release v0.3.4

Estado: **PUBLICADO; ARTEFACTOS DESCARGADOS, HASHES Y FIRMA VERIFICADOS; COBERTURA FUNCIONAL PARCIAL CON LÍMITES EXPLÍCITOS**. Publicación y verificación de artefactos el 2026-12-01; suites funcionales ejecutadas el 2026-12-04. Release: https://github.com/vladimiracunadev-create/pdf-reader-windows-android/releases/tag/v0.3.4. Commit/tag: `467f2b7de0cabda5198995b7ad4e44c022e008f5` / `v0.3.4`.

Las suites Electron y Web localhost sí se ejecutaron sobre `0.3.4`; la de Android y la prueba física no. Lo que sigue distingue explícitamente lo verificado de lo no ejecutado, incluye los casos que quedaron bloqueados por el entorno y los defectos encontrados en los propios harness, y no presenta ningún gate verde como prueba de lo que no se probó.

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
| Electron E2E (local) | PASS · 47/47 en la segunda ejecución; la primera falló por timeout (ver más abajo) |
| Electron E2E sobre el Portable publicado | PARCIAL · 19/47; se detiene en el primer caso que abre un PDF externo |
| Web localhost E2E | PARCIAL · 20/21 verificados; WEB-005A bloqueado por el navegador |
| Android Emulator E2E | **NO EJECUTADO** sobre `0.3.4` |
| Corpus PDF de 16 variantes | PASS · generado completo y recorrido por la suite Web (WEB-011) y la Electron |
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

## Suites funcionales ejecutadas el 2026-12-04

Corpus: 16 variantes generadas y validadas contra `manifest.generated.json`, con el hash del fixture Word coincidiendo. El generador necesitó dos intentos: su espera de 10 s por el `--print-to-pdf` de Edge no alcanza en arranque frío, y aborta aunque Edge acabe produciendo el PDF correcto segundos después.

### Electron local · 47/47, con una ejecución fallida antes

Ejecutada con `PDF_READER_CDP_PORT=9335`. La segunda corrida completa terminó 47/47 PASS y código de salida 0.

No fue estable: una corrida anterior, idéntica, falló con `Timeout esperando viewStatus.textContent.endsWith("90°")` en FUN-012 (Rotar). El mismo caso pasó en la corrida siguiente, así que es inestabilidad de tiempos del harness, no un fallo reproducible del producto. Queda registrado: **1 de 2 ejecuciones de la suite completa falló**.

Antes de eso, la suite no arrancaba: el puerto CDP por defecto (9333) está ocupado en esta máquina por HopToDesk, y el harness solo informaba «Electron no expuso la ventana por CDP dentro del plazo», sin señalar el conflicto de puerto.

### Portable publicado · 19/47, detenido por el mecanismo de apertura

Ejecutada contra `PDF-Reader-Windows-0.3.4-x64-Portable.exe` descargado del release y con su hash reverificado, mediante `PDF_READER_EXECUTABLE`. 19 casos PASS, 0 FAIL, y luego se detiene en el primer caso que abre un PDF **externo**.

`openExternalPdf` lanza una segunda instancia del ejecutable con la ruta del PDF y espera que la instancia en ejecución lo abra, lo que depende del bloqueo de instancia única de Electron. Con el Portable eso no ocurre y el harness agota su plazo. **No confirmé la causa raíz**: un intento de reproducirla lanzando dos instancias a mano no logró exponer CDP, así que la explicación queda como hipótesis y el resultado como parcial, no como fallo del producto ni como PASS.

Dentro de esos 19 casos, **FUN-015B Pantalla completa PASS sobre el artefacto publicado**: el fullscreen funciona en la aplicación empaquetada real.

### Web localhost · 20 de 21 verificados

Edge headless 158 (`HeadlessChrome/158.0.0.0 Edg/158.0.0.0`), viewport 390×844. Veinte casos PASS: selector, arrastrar y soltar, navegación, zoom, rueda, acciones compuestas, teclado, ajustes, miniaturas, búsqueda, búsqueda sin OCR, error y recuperación, PDF pesado, corpus completo, About, limpieza entre paneles, tema, responsive, recarga con historial y borrado de historial.

WEB-005A (Pantalla completa) quedó **bloqueado por el entorno**: el navegador rechaza la API con `TypeError: not granted` incluso llamando a `document.documentElement.requestFullscreen()` directamente, sin pasar por el código del producto. En una página mínima el mismo Edge headless sí concede fullscreen, así que el rechazo depende del contexto de esta página y **no quedó explicado**. No lo cuento como PASS. Dos datos lo sitúan fuera del producto: el fullscreen pasa en la app empaquetada (FUN-015B) y el botón que ese caso pulsa es `desktop-only`, con `display:none` a ≤900 px, de modo que el caso prueba un control que no está disponible en el viewport móvil que el propio harness fija.

### Defecto encontrado en el harness Web

WEB-005A **reporta PASS sin que el fullscreen haya ocurrido**. Su aserto final solo comprueba `document.fullscreenElement===null && pdfCanvas.width>0`, que es trivialmente cierto si nunca se entró en pantalla completa; lo único que verificaba la entrada era el `waitFor` previo. Comprobado en ejecución: al omitir el paso de fullscreen, el caso siguió dando verde. Ese caso puede pasar sin probar nada.

## Límites que no se convertirán en PASS

- **El APK de `0.3.4` no se instaló ni se ejecutó.** La suite Android (21 casos) no se reejecutó, no hubo instalación limpia en emulador ni en teléfono, y no se abrió ningún PDF en Android con esta versión. Verificar hash, firma, metadatos y contenido del paquete no es verificar que la aplicación funciona.
- **El Setup de Windows no se ejecutó ni se instaló.** Su verificación se limita a hash y tamaño.
- Del Portable publicado se cubrieron 19 de 47 casos; los 28 restantes quedan sin ejecutar sobre el artefacto público.
- La suite Electron completa pasó sobre el build local, no sobre un artefacto descargado del release.
- WEB-005A no está verificado en Web, y su aserto no sirve para verificarlo.
- La prueba en teléfono Android físico permanece no ejecutada y no se infiere del emulador.
- Para Android, la evidencia funcional de referencia sigue siendo la de [`release-evidence-v0.3.3.md`](release-evidence-v0.3.3.md). Es una línea base razonable porque `0.3.4` no cambia código de producto —el `app.js` empaquetado solo difiere en la constante de versión—, pero no es evidencia de `0.3.4` y no se presenta como tal.
