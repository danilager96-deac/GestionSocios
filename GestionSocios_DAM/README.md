# ProyectoGestionSocios (Socio+)

Sistema de Gestión de Socios para entidad deportiva.
Proyecto Integrado FP DAM.

Incluye:
- Aplicación de escritorio JavaFX (MVC)
- CRUD completo de Socios
- CRUD de Actividades
- CRUD de Cuotas (incluye campo pagado)
- Conexión a MySQL

## Requisitos
- Java 17
- Maven
- MySQL 8+

## Pasos básicos
1. Crear base de datos e importar `database_script.sql`.
2. Configurar credenciales en `src/main/resources/db.properties`.
3. Crear un usuario administrador (ver sección más abajo).
4. Ejecutar:
   ```bash
   mvn javafx:run
   ```

## Usuario administrador de ejemplo
Contraseña en texto plano: `admin123`

INSERT de ejemplo (ya generado en la carpeta docs/sql):

```sql
INSERT INTO usuarios (nombre_usuario, contraseña, rol)
VALUES ('admin', '<HASH_SHA256>', 'Administrador');
```

Sustituir `<HASH_SHA256>` por el valor proporcionado en docs/sql/insert_admin.sql.
