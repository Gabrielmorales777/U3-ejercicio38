# U3-ejercicio38
# Sistema de Publicaciones y Revistas Científicas

## Objetivo principal del ejercicio

Desarrollar un sistema en Java que represente diferentes publicaciones académicas mediante herencia, permitiendo reutilizar atributos comunes y especializar la validación de indexación y la generación de referencias bibliográficas.

## Descripción

Se creó una clase base llamada `PublicacionAcademica`, que contiene los atributos título, fecha de publicación y lista de autores.

A partir de esta clase se desarrollaron tres clases hijas:

- `ArticuloIndexado`: incorpora factor de impacto y cuartil de la revista.
- `ActaCongreso`: incorpora nombre del simposio y ciudad sede.
- `TesisDoctoral`: incorpora nombre del director y universidad otorgante.

Cada clase hija sobrescribe los métodos `validarIndexacion()` y `generarCitacion()` para adaptar su comportamiento al tipo de publicación.

Se utilizó `ArrayList` para almacenar autores y administrar diferentes publicaciones en una misma colección.

## Conceptos aplicados

- Herencia.
- Encapsulamiento.
- Constructores.
- Sobrescritura de métodos.
- Uso de `super`.
- Polimorfismo.
- Colecciones con `ArrayList`.

## Resultado

El programa permite crear publicaciones académicas de distinta naturaleza, validar sus datos de indexación y generar referencias bibliográficas simplificadas inspiradas en los formatos APA e IEEE.

![U3 ejercicio38](U3%20ejercicio38.png)
