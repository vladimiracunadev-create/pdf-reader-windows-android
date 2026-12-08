# Changelog

## [Unreleased]

## [0.4.0] - sin publicar

### Changed
- **Requiere Android 8.0 (API 26) o superior.** Capacitor 9 deja fuera Android 7.x; quien use 7.x se queda en `v0.3.4`.
- Capacitor sube a `9.1.0` (`core`, `android`, `cli`) y `@capacitor/share` a `9.0.2`, con Android Gradle Plugin 9.4.1, Gradle 9.8.2 y compile/target SDK 37. R8 sigue desactivado en release.
- El proyecto requiere Node.js 24 o superior, también en CI.
- `electron` sube a `44.12.1`.

### Fixed
- Android: el margen inferior del sistema se aplicaba dos veces y dejaba una franja vacía bajo la navegación. Los insets se consumen ahora en un solo lugar y el contenido queda sobre el teclado.
- QA: el caso Web de pantalla completa ya no puede dar PASS sin haber entrado; si el navegador rechaza la API se informa como BLOCKED. Los harness avisan de puertos ocupados, el doble toque Android deja de depender de la latencia de `adb` y el generador del corpus espera a Edge en arranque frío.

## [0.3.4] - 2026-12-01

### Security
- Electron sube de `44.0.0` a `44.10.1` y deja corregidos ocho advisories publicados contra la rama 44: CVE-2026-115570 (alta), CVE-2026-113796, CVE-2026-114121, CVE-2026-113800 y CVE-2026-113798 (medias), y CVE-2026-114122, CVE-2026-114124 y CVE-2026-113797 (bajas). El detalle, la exposición real y el criterio para permanecer en la rama 44 están en [Actualizaciones de seguridad por CVE](docs/security-updates.md).
- `pnpm check` incorpora `verify:runtime`, que consulta OSV.dev con la versión exacta de las dependencias que se distribuyen dentro de los artefactos y falla si alguna tiene advisories. Cierra el hueco por el que `pnpm audit --prod` no cubría Electron, declarado en `devDependencies` pero empaquetado en el instalador de Windows.

### Changed
- Capacitor sube a `8.6.0` (`core`, `android`, `cli`) y `@capacitor/share` a `8.0.3`. Es mantenimiento: OSV.dev no reporta advisories para estas versiones. `@capacitor/android` exige el peer `@capacitor/core` compatible, así que los paquetes suben en el mismo lote y `android/capacitor.settings.gradle` se regenera con `pnpm android:sync`.
- `pdfjs-dist` sube a `6.4.299` y `electron-builder` a `26.18.0`. También mantenimiento, sin advisories en OSV.dev para ninguna de las versiones implicadas.
- `pdfjs-dist` sube a `6.5.438`, `electron` a `44.10.2` y `@capacitor/assets` a `4.0.0`. Es mantenimiento: OSV.dev no reporta advisories ni para las versiones anteriores ni para las nuevas. `@capacitor/assets` es una herramienta de desarrollo que solo se ejecuta en `pnpm android:assets` para regenerar iconos y splash, no entra en ningun artefacto distribuido, y los iconos versionados siguen siendo los mismos.
- Dependabot ignora las actualizaciones *major* de `electron` y agrupa Capacitor en un único PR. Las *minor* y *patch* de Electron siguen llegando solas, que es por donde entran las correcciones de seguridad de la rama; las *major* se evalúan a mano porque cambian Chromium y Node en el runtime distribuido. El criterio está en [Actualizaciones de seguridad por CVE](docs/security-updates.md).
- `electron` sube de `44.10.2` a `44.11.6` y Capacitor de `8.6.0` a `8.6.2` en `core`, `android` y `cli`. Es mantenimiento: OSV.dev no reporta advisories ni para las versiones anteriores ni para las nuevas. Los paquetes de Capacitor suben en el mismo lote porque `@capacitor/android` exige el peer `@capacitor/core` compatible, y `android/capacitor.settings.gradle` se regenera con `pnpm android:sync`.
- Android sube `versionCode` a `7` y `versionName` a `0.3.4`, conservando package name y clave de firma.
- `docs/technical-audit.md` dejaba de listar las dependencias realmente fijadas y declaraba PDF.js `6.3.289`, Electron `44.0.0`, Capacitor `8.5.0`, Share `8.0.1` y electron-builder `26.15.3`. Ahora refleja las versiones vigentes.
- El dossier integral y su versión PDF declaran la versión analizada `0.3.4` y aclaran que la evidencia de artefactos descargados e instalados corresponde al release `v0.3.3`, porque esta versión no cambia código de producto.

### Fixed
- Los cinco PR de dependabot abiertos ya pueden integrarse: subir un único paquete de Capacitor dejaba `android/capacitor.settings.gradle` desincronizado, porque ese archivo versionado incrusta rutas `node_modules/.pnpm` que incluyen la versión del peer, y el paso `git diff --exit-code -- android` de CI fallaba.

## [0.3.3] - 2026-09-28

### Fixed
- Se consolida en un release nuevo el render de doble búfer que mantiene visible la página al encadenar navegación, zoom y rotación en Android.
- Se incluyen los insets nativos de Android 16, objetivos táctiles de al menos 44 px, compartir acotado en Windows y la política CSP del renderer.

### Quality
- Se incorporan suites reproducibles de 21 casos Web localhost y 21 casos Android en emulador, con las 16 variantes PDF, acciones compuestas, recuperación y evidencia visual.
- El harness Android inicia la APK, tolera rutas internas y selecciona documentos mediante DocumentsUI sin depender del estado dejado por una ejecución anterior.
- La matriz funcional distingue PASS, NO EJECUTADO y N/A; la prueba en teléfono Android físico continúa explícitamente pendiente.
- La documentación integral y sus PDF se sincronizan con la versión, los conteos y la evidencia remota actuales.

## [0.3.2] - 2026-09-28

### Fixed
- Android conserva la página visible entre acciones mediante render de doble búfer.
- Android 16 respeta barras del sistema y display cutouts mediante insets nativos.
- Los controles táctiles centrales e inferiores alcanzan un mínimo de 44 px.
- Compartir en Windows copia el resumen mediante IPC limitado y entrega confirmación visible.
- El renderer declara CSP y limita los enlaces externos permitidos.

### Quality
- 16 variantes PDF reproducibles, 47 E2E Electron y 14 E2E sobre APK Android instalada.
- Acciones compuestas, gestos, orientación, lifecycle, paneles y usabilidad forman parte del gate.

## [0.3.1] - 2026-09-24

### Fixed
- La generación de la documentación PDF es determinista y deja de modificar binarios sin cambios de contenido.
- Abrir un segundo PDF ya reemplaza correctamente el documento anterior: se destruye la tarea de carga de PDF.js en vez de invocar un método inexistente sobre el proxy.
- Las aperturas concurrentes descartan resultados obsoletos para que una carga anterior no sobrescriba la selección más reciente.
- Los errores de acceso, seguridad o cuota de `localStorage` ya no impiden iniciar ni continuar la lectura.
- Página, zoom, ajuste y rotación se guardan también al ocultar o abandonar la aplicación.
- Búsqueda y miniaturas permanecen abiertas al tocarlas: la navegación ya no registra por error el `body[data-view]` ni captura todos los clics.
- Las solicitudes de render, búsqueda, navegación y zoom se invalidan correctamente cuando una operación más reciente las reemplaza.
- Abrir un PDF dañado conserva el documento que ya estaba visible y muestra un error recuperable.
- El swipe de una página ampliada desplaza el contenido antes de cambiar de página y solo navega al alcanzar el borde correspondiente.
- El swipe evalúa el borde donde comenzó el gesto; llegar al borde durante el mismo arrastre ya no cambia de página accidentalmente.
- El salto directo confirma el número con Enter y mantiene sincronizados campo, estado interno y navegación posterior.
- Abrir otro documento cierra paneles antiguos para que búsqueda y miniaturas no queden vacíos o desfasados.
- Historial y About crean entradas de navegación para que Atrás regrese al lector en vez de cerrar directamente la aplicación.

### Changed
- Los PDF mayores de 24 MiB se abren sin duplicar sus bytes en IndexedDB, reduciendo presión de memoria y fallos de cuota en móviles.
- Las miniaturas se construyen al abrir el panel y en lotes navegables de 60, evitando trabajo proporcional a miles de páginas durante la apertura.
- El generador sintético acepta de 1 a 2.000 páginas para pruebas reproducibles de documentos pequeños y gigantes.
- La suite Node aumenta de 21 a 24 pruebas y añade regresiones para borde táctil, salto con Enter y miniaturas acotadas.
- Se documenta la validación funcional ejecutada y se separan explícitamente las pruebas que requieren un dispositivo Android conectado.

## [0.3.0] - 2026-09-07
### Fixed
- Las páginas ampliadas ya no pierden ni vuelven inaccesible el borde izquierdo en pantallas móviles o estrechas.
- El zoom por botones, pinza y doble toque conserva el punto de lectura en lugar de saltar a otra zona del documento.
- Rotar o cambiar el modo de ajuste mantiene una posición de lectura estable.

### Changed
- El lienzo crece con el PDF y permite recorrerlo de borde a borde mediante desplazamiento horizontal y vertical.
- Una indicación breve explica cómo desplazarse cuando la página supera el ancho visible.
- La verificación del repositorio protege el layout de zoom y el cálculo del ancla de lectura contra regresiones.

## [0.2.0] - 2026-09-01
### Added
- Historial local reabrible de hasta ocho PDF con última página, zoom, ajuste y rotación.
- Pestaña About con versión, autor, licencia, filosofía, privacidad y enlaces del proyecto.
- Compartir lectura mediante la hoja nativa de Android, Web Share o WhatsApp Web como fallback.
- Zoom táctil de pinza y doble toque independiente del número de páginas.
- Pregunta de lector PDF predeterminado una vez por versión y apertura Android mediante `ACTION_VIEW`.

### Changed
- Interfaz móvil reorganizada en zonas de layout: visor, controles de lectura y navegación principal ya no se superponen.
- Navegación clara entre Lector, Historial y About; tema claro/oscuro aislado en la cabecera.
- Automatización Android deriva `versionName` y `versionCode` del manifiesto de versión del proyecto.

## [0.1.0] - 2026-08-31
### Added
- MVP de lectura PDF Windows/Android/Web.
- Navegación, zoom, fit, rotación, miniaturas y búsqueda.
- Tema oscuro, pantalla completa, atajos, drag & drop y swipe.
- Persistencia local del estado de lectura.
- Electron/Capacitor packaging.
- Proyecto Android reproducible con icono y splash propios.
- APK release firmado y auditado: paquete, versión, permisos, contenido y SHA-256.
- CI main, landing + demo en GitHub Pages y workflow de GitHub Release.
- Lockfile pnpm y builds reproducibles con `pnpm install --frozen-lockfile`.
- Documentación técnica, usuario, operación, seguridad y gobierno.
