# LiterAlura - Catálogo de Libros 📚

¡Bienvenido al desafío LiterAlura! Esta es una aplicación de consola en Java que permite gestionar un catálogo de libros y autores consumiendo datos de la API de Gutendex. El proyecto pone en práctica conceptos avanzados de programación orientada a objetos, consumo de APIs, persistencia de datos y bases de datos relacionales.

## 🚀 Funcionalidades

La aplicación ofrece un menú interactivo con las siguientes opciones:

1.  **Buscar libro por título:** Consulta la API de Gutendex, extrae la información del libro y su autor, y los guarda de forma permanente en la base de datos.
2.  **Listar libros registrados:** Muestra todos los libros almacenados en la base de datos local.
3.  **Listar autores registrados:** Muestra una lista de todos los autores cuyos libros han sido buscados.
4.  **Listar autores vivos en un determinado año:** Permite filtrar autores que se encontraban con vida en un año específico ingresado por el usuario.
5.  **Listar libros por idioma:** Filtra los libros registrados por su código de idioma (es, en, fr, pt).

## 🛠️ Tecnologías Utilizadas

* **Java 21:** Lenguaje de programación principal.
* **Spring Boot 4.0.1:** Framework para simplificar la configuración y el desarrollo.
* **Spring Data JPA:** Para la persistencia de datos y comunicación con la base de datos.
* **PostgreSQL / Neon:** Base de datos relacional en la nube para almacenamiento persistente.
* **Jackson:** Biblioteca para el mapeo de datos JSON a objetos Java.
* **Gutendex API:** Fuente de datos externa para la búsqueda de libros.

## 📁 Estructura del Proyecto



- `model`: Contiene las entidades JPA (`Libro`, `Autor`) y los Records para el mapeo del JSON (`Datos`, `DatosLibros`, `DatosAutor`).
- `repository`: Interfaces que extienden de `JpaRepository` para las consultas a la base de datos.
- `service`: Clases encargadas del consumo de la API y la conversión de datos.
- `principal`: Clase que gestiona la lógica del menú y la interacción con el usuario.

## ⚙️ Configuración

Para ejecutar este proyecto localmente, debes configurar tu base de datos en el archivo `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://[TU_HOST_DE_NEON]/neondb?sslmode=require
spring.datasource.username=[TU_USUARIO]
spring.datasource.password=[TU_CONTRASEÑA]
spring.jpa.hibernate.ddl-auto=update

```
