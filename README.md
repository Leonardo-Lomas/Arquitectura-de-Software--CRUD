# Inventario de tienda de conveniencia

Proyecto final de Arquitecturas de Software. Aplicación web para registrar, consultar, editar y eliminar productos de un inventario. Usa Java 25, Spring Boot 3.5.7, Spring MVC, Thymeleaf, Spring Data JPA y MySQL 8.

## Puesta en marcha

1. Abre esta carpeta en Visual Studio Code con el JDK 25, Maven 3.9 y MySQL 8 instalados. VS Code ofrece las extensiones de Java y Spring Boot recomendadas en `.vscode/extensions.json`.
2. Ejecuta [init_db.sql](src/main/resources/sql/init_db.sql) desde MySQL Workbench o con el cliente de MySQL. Crea la base `inventario_conveniencia` e inserta 12 productos de ejemplo.
3. Define el usuario de MySQL y su contraseña en la terminal integrada de VS Code. Si tu servidor no usa `localhost:3306`, ajusta también `DB_URL`.

   ```powershell
   $env:DB_USER = 'tu_usuario'
   $env:DB_PASSWORD = 'tu_contraseña'
   mvn spring-boot:run
   ```

4. Abre [http://localhost:8080](http://localhost:8080). El puerto se puede cambiar con `APP_PORT`.

MySQL necesita que el usuario de la aplicación pueda consultar, insertar, actualizar y eliminar productos. Hibernate valida el esquema al arrancar. Ejecuta la inicialización en una base de desarrollo para trabajar con los datos de ejemplo.

## Funcionalidades

- Listado paginado con cinco registros por página de forma predeterminada y orden fijo por ID.
- Búsqueda por nombre, código de barras o categoría.
- Alta y edición en ventanas modales, con validación del precio, las existencias y el código único.
- Eliminación individual y eliminación en lote con confirmación. La casilla del encabezado selecciona todas las filas de la página visible.
- Alertas para códigos duplicados, selección vacía y productos que ya no están disponibles.

## Arquitectura y documentación

Thymeleaf presenta la tabla y los formularios. `ProductoController` traduce las peticiones HTTP y usa el contrato `IProductoService`. `ProductoServiceImpl` valida las reglas y delimita cada transacción. `ProductoRepository` delega el acceso a MySQL a Spring Data JPA. `GlobalExceptionHandler` traduce excepciones de dominio y persistencia a respuestas para el usuario.

- [Documento de arquitectura](docs/Arquitectura_Proyecto_Final.pdf)
- [Diagramas UML editables](docs/diagramas)
- [Javadoc HTML](docs/javadoc/index.html)

Para compilar y generar de nuevo la documentación se usan `mvn package` y `mvn javadoc:javadoc`.

## Demostración

La sección «Caso de uso» del documento de arquitectura incluye el recorrido para grabar la demostración. El enlace a YouTube se agrega cuando se publique el video.

