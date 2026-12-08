# File Architecture

```text
src/                    Núcleo web del lector
  index.html            UI principal
  app.js                Controlador PDF/UX
  history-store.js      Historial en IndexedDB
  about.html            Redirección a #about
  utils.js              Utilidades testeables
  storage.js            Acceso defensivo a localStorage
  styles.css            UI responsive
  assets/               Recursos visuales
test/                   Pruebas Node
desktop/                Shell Electron Windows
scripts/                Build, verificación y bootstrap Android
site/                   Landing estática de GitHub Pages
assets/                 Fuente maestra de icono/splash nativo
spec/                   Especificación de producto
docs/                   Documentación docs-as-code
reports/                Evidencia de validación
.github/workflows/      CI, Pages y Release
build/                  Icono de packaging Windows
android/                Proyecto nativo Android fijado (assets web ignorados)
pages-dist/             Landing + demo generadas; ignorado por Git
release/                Artefactos locales; ignorado por Git
```
