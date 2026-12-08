# GitHub Setup

## Repository name
`pdf-reader-windows-android`

## About
**Description**
> 📄 Lector de PDF local, Android-first y de solo lectura: zoom, búsqueda, miniaturas e historial reabrible · 🤖 Android 8+ · 🪟 Windows · 🌐 Web · 🔒 sin cuentas, permisos sensibles ni telemetría · APK firmado

**Website**
`https://vladimiracunadev-create.github.io/pdf-reader-windows-android/`

**Topics**
`pdf` · `pdf-reader` · `pdfjs` · `electron` · `capacitor` · `android` · `windows` · `javascript` · `github-pages` · `offline-first` · `privacy`

## Features sugeridas
- Issues: ON
- Discussions: opcional
- Wiki: OFF (docs-as-code en `/docs`)
- Projects: opcional

## Pages
Settings → Pages → Build and deployment → **GitHub Actions**.

La raíz publica la landing y `/app/` publica el lector web funcional.

## Publicar una versión
Después de confirmar CI verde en `main`:
```bash
git tag vX.Y.Z
git push origin vX.Y.Z
```
