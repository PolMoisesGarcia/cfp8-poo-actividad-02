# cfp8-poo-actividad-02

Segunda actividad obligatoria de Java POO: concesionaria de autos y motos.

## Contenido

- Código fuente del proyecto
- Diagrama UML en la carpeta `uml`
- Implementación con Programación Orientada a Objetos
- Uso de Collections y API Stream
- Proyecto creado con Spring Boot
- Gestión con Maven
- Uso de Lombok para reducir código repetitivo

## Estructura del proyecto

- `entidades`: clases del dominio (`Vehiculo`, `Auto`, `Moto`)
- `interfaces`: interfaz `IBuscablePorModelo`
- `gestion`: lógica principal de la concesionaria
- `test`: clase de prueba `TestConcesionaria`
- `uml`: imagen del diagrama UML

## Tecnologías utilizadas

- Java
- Spring Boot
- Maven
- Lombok

## Ejecución

Ejecutar la clase:

`TestConcesionaria`

La salida por consola fue diseñada para respetar el formato pedido en la consigna.

## Observaciones de diseño

- `Vehiculo` es una clase abstracta
- `IBuscablePorModelo` define el contrato de búsqueda por modelo
- `Vehiculo` implementa `Comparable<Vehiculo>` para definir el orden natural
- Se utilizó `List<Vehiculo>` para almacenar, recorrer y ordenar los vehículos
- Se usó API Stream para filtros y ordenamientos
