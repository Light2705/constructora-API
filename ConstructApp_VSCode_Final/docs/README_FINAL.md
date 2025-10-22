
# ConstructApp - VS Code Final Package
Autor: Minchan Quiroz Erick Alexander

Contenido:
- backend/: Spring Boot (Java 17, Maven)
- frontend/: Angular (skeleton)
- start_all.bat / start_all.sh : scripts para iniciar backend+frontend
- .vscode/ : configuraciones para ejecutar desde VS Code

Instrucciones rápidas:
1. Abrir `ConstructApp.code-workspace` en VS Code (File -> Open Workspace).
2. Abrir una terminal integrada y ejecutar `start_all.bat` (Windows) o `./start_all.sh` (Linux/Mac) desde la raíz.
3. Alternativamente ejecutar por separado: `backend` -> `mvn spring-boot:run` y `frontend` -> `npm install && npm start`.
