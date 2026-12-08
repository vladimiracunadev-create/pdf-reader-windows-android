# Technical Audit · v0.4.0

## Superficie
El renderer carece de acceso Node directo. Electron opera con aislamiento de contexto y sandbox. La lectura desktop se expone mediante IPC limitado a archivos `.pdf`.

## Datos
El PDF se mantiene en memoria para render y, hasta 24 MiB, puede persistirse en IndexedDB como parte de un historial local de ocho entradas. Los documentos mayores se leen sin duplicar sus bytes en el historial. No existe endpoint remoto, backend ni telemetría. La interfaz permite eliminar cada copia o todo el historial.

## Dependencias fijadas
- PDF.js `6.5.438`
- Electron `44.12.1`
- Capacitor `9.1.0`
- Capacitor Share `9.0.2`
- electron-builder `26.18.0`

## Riesgos conocidos
- consumo de memoria con PDF de gran tamaño;
- cuota local variable incluso dentro del límite preventivo de 24 MiB por PDF guardado;
- binarios Windows sin firma Authenticode en v0.4.0;
- ausencia de pruebas instrumentadas sobre un dispositivo físico en el gate local;
- PDFs cifrados con contraseña sin diálogo dedicado en el MVP.

## Recomendación siguiente
Mantener pruebas físicas de pinza, historial, rotación de pantalla y hoja de compartir en varios WebView; ampliar la navegación semántica y añadir diálogo de contraseña sin aumentar el alcance de edición. Las miniaturas ya se cargan bajo demanda en ventanas de 60 páginas, aunque todavía falta medir memoria en hardware Android de gama baja.
