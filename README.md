# Proyecto Mi Contacto

Este repositorio contiene una API de contactos desarrollada en Java con Servlets. Su objetivo es servir como proyecto de aprendizaje para comprender los fundamentos de una arquitectura serverless y la construcción de servicios web sencillos.

## Pruebas unitarias del servlet

La clase [src/test/java/com/example/contacts/adapter/servlet/ContactServletTest.java](src/test/java/com/example/contacts/adapter/servlet/ContactServletTest.java) contiene los casos de prueba de los métodos HTTP principales del ContactServlet.

Casos cubiertos:

1. doGet
   [doGetWithRootPathReturnsAllContactsAsJson](src/test/java/com/example/contacts/adapter/servlet/ContactServletTest.java#L35): valida que la ruta raíz (/) retorne todos los contactos en JSON.
   [doGetWithIdPathReturnsSingleContactAsJson](src/test/java/com/example/contacts/adapter/servlet/ContactServletTest.java#L55): valida que una ruta con id (por ejemplo /2) retorne un único contacto en JSON.
   [doGetWithUnknownIdReturnsNotFound](src/test/java/com/example/contacts/adapter/servlet/ContactServletTest.java#L72): valida que un id inexistente retorne estado HTTP 404.

2. doPost
   [doPostWithValidJsonCreatesContactAndReturnsCreated](src/test/java/com/example/contacts/adapter/servlet/ContactServletTest.java#L85): valida que un JSON válido cree el contacto y retorne HTTP 201 con cuerpo JSON.

3. doPut
   [doPutWithValidPathAndJsonUpdatesContactAndReturnsId](src/test/java/com/example/contacts/adapter/servlet/ContactServletTest.java#L108): valida que una actualización con id válido y JSON válido retorne el id actualizado en JSON.

4. doDelete
   [doDeleteWithExistingIdReturnsNoContent](src/test/java/com/example/contacts/adapter/servlet/ContactServletTest.java#L128): valida que eliminar un contacto existente retorne HTTP 204.

## Cómo ejecutar las pruebas

Desde la raíz del proyecto, ejecutar:

```bash
mvn test
```

Para ejecutar solo la clase de pruebas del servlet:

```bash
mvn -Dtest=ContactServletTest test
```
