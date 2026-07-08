# Proyecto Mi Contacto

Este repositorio contiene una API de contactos desarrollada en Java con Servlets. Su objetivo es servir como proyecto de aprendizaje para comprender los fundamentos de una arquitectura serverless y la construcción de servicios web sencillos.

## Pruebas unitarias de doGet

Se creó la clase de pruebas [src/test/java/com/example/contacts/adapter/servlet/ContactServletTest.java](src/test/java/com/example/contacts/adapter/servlet/ContactServletTest.java) para validar el comportamiento del método doGet del servlet de contactos.

Casos cubiertos:

1. [doGetWithRootPathReturnsAllContactsAsJson](src/test/java/com/example/contacts/adapter/servlet/ContactServletTest.java#L34)
   Valida que al consultar la ruta raíz (/) se retorne la lista completa de contactos en formato JSON.

2. [doGetWithIdPathReturnsSingleContactAsJson](src/test/java/com/example/contacts/adapter/servlet/ContactServletTest.java#L54)
   Valida que al consultar por id (por ejemplo /2) se retorne un único contacto en formato JSON.

3. [doGetWithUnknownIdReturnsNotFound](src/test/java/com/example/contacts/adapter/servlet/ContactServletTest.java#L71)
   Valida que al consultar un id inexistente (por ejemplo /999) se responda con estado HTTP 404.

## Cómo ejecutar las pruebas

Desde la raíz del proyecto, ejecutar:

```bash
mvn test
```

Para ejecutar solo la clase de pruebas del servlet:

```bash
mvn -Dtest=ContactServletTest test
```
