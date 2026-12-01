# Evidencia de release v0.3.4

Estado: **PREPARADO, NO PUBLICADO** al 2026-12-01. No existe tag `v0.3.4` ni release en GitHub, y por tanto no hay artefactos descargados, hashes publicados ni instalación verificada. Este informe registra únicamente los gates que sí se ejecutaron sobre la rama, y declara explícitamente lo que no se ejecutó. Se completará con la evidencia posterior al tag cuando el release se publique.

## Alcance de la versión

`0.3.4` es mantenimiento de dependencias. No modifica `src/`, `desktop/` ni el código Java de Android. Sube `electron` a `44.11.6`, Capacitor a `8.6.2` en `core`/`android`/`cli`, regenera `android/capacitor.settings.gradle` y coordina versión, `versionCode 7` y documentación.

## Evidencia previa al tag

| Gate | Estado |
|---|---|
| Versión coordinada (`package.json`, app, Android, sitio y docs) | PASS · `0.3.4`, Android `versionCode 7`; `version_probe --verify` sin marcadores actuales en `0.3.3` |
| Pruebas Node y estructura | PASS · 29/29 Node, `pnpm verify` OK |
| Advisories del runtime distribuido | PASS · `pnpm verify:runtime` sin advisories en OSV.dev para `electron@44.11.6`, `pdfjs-dist@6.5.438`, `@capacitor/core@8.6.2` y `@capacitor/share@8.0.3` |
| Auditoría de dependencias de producción | PASS · `pnpm audit --prod --audit-level high` sin vulnerabilidades conocidas |
| Documentación integral | PASS · 20 Markdown y 20 PDF regenerados, enlaces, tablas y UTF-8 |
| Landing y Pages | PASS · `pnpm build:pages` |
| Sincronización Android | PASS · `pnpm android:sync` deja `android/` sin diferencias pendientes, que es el gate `git diff --exit-code -- android` de CI |
| Electron E2E | **NO EJECUTADO** sobre `0.3.4` |
| Web localhost E2E | **NO EJECUTADO** sobre `0.3.4` |
| Android Emulator E2E | **NO EJECUTADO** sobre `0.3.4` |
| Corpus PDF de 16 variantes | **NO EJECUTADO** sobre `0.3.4` |
| Android físico | **NO EJECUTADO** |
| Tag, release y artefactos publicados | **NO EJECUTADO** · no existe `v0.3.4` |
| Descarga, hashes e instalación limpia de artefactos públicos | **NO EJECUTADO** · depende del release |

## Automatización remota

CI de la rama de integración ejecuta los tres jobs del workflow: `Web · tests + landing`, `Android · APK debug verificado` y `Windows · package`. El job Android compila la APK debug, comprueba `versionCode`/`versionName` contra `package.json` y falla si reaparece un permiso prohibido. El empaquetado Windows genera NSIS y portable.

## Límites que no se convertirán en PASS

- Un CI verde y un `pnpm check` verde no son evidencia de flujo de lectura probado: las suites E2E de esta versión no se ejecutaron.
- La evidencia funcional de referencia sigue siendo la de [`release-evidence-v0.3.3.md`](release-evidence-v0.3.3.md). Es válida como línea base porque `0.3.4` no cambia código de producto, y no se presenta como evidencia de `0.3.4`.
- La prueba en teléfono Android físico permanece no ejecutada y no se infiere del emulador.
