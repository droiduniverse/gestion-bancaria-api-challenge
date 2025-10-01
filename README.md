## API REST para Gestión de Entidades Bancarias
Este proyecto es una implementación de un microservicio RESTful desarrollado en Java y Spring Boot como respuesta a un challenge técnico. La API expone un CRUD completo para la gestión de entidades bancarias y cumple con los requisitos de diseño, testing y manejo de excepciones solicitados.

#### Tabla de Contenidos
- [Decisiones de Diseño y Arquitectura](#Decisiones-de-Diseño-y-Arquitectura)
- [Stack Tecnológico](#Stack-Tecnológico)
- [Características Implementadas](#Características-Implementadas)
- [Prerrequisitos](#Prerrequisitos)
- [Cómo Levantar el Proyecto](#Cómo-Levantar-el-Proyecto)
- [Seguridad con JWT](#Seguridad-con-JWT)
- [Endpoints de la API](#Endpoints-de-la-API)
- [Testing](#Testing)
- [Uso con Postman](#Uso-con-Postman)

#### Decisiones de Diseño y Arquitectura
Para el desarrollo de este microservicio, se tomaron decisiones clave orientadas a construir una aplicación robusta, mantenible y escalable, siguiendo las mejores prácticas de la industria.

1. Arquitectura en Capas (Layered Architecture)
   Se optó por una arquitectura en capas bien definida para separar las responsabilidades del sistema, aplicando directamente el Principio de Responsabilidad Única (SRP) de SOLID.

Controller: Responsable únicamente de gestionar las peticiones y respuestas HTTP. No contiene lógica de negocio.

Service: Contiene toda la lógica de negocio. Orquesta las operaciones y actúa como intermediario entre el controlador y la capa de datos.

Repository: Encargada exclusivamente del acceso y la persistencia de datos, abstrayendo la comunicación con la base de datos.

Entity: Define el modelo de dominio de la aplicación.

Esta separación facilita la mantenibilidad, el testing unitario de cada capa de forma aislada y la escalabilidad del proyecto.

2. Manejo de Excepciones Centralizado
   En lugar de utilizar bloques try-catch dispersos en la capa de controladores, se implementó un manejador de excepciones global utilizando la anotación @ControllerAdvice. Este enfoque permite:

Centralizar la lógica de manejo de errores en un único lugar.

Reducir código repetitivo en los controladores, haciéndolos más limpios y legibles.

Devolver respuestas de error consistentes y bien formateadas en formato JSON para toda la API.

3. Inyección de Dependencias
   Se utiliza el mecanismo de Inyección de Dependencias (DI) de Spring a través de la anotación @Autowired. Esto promueve el desacoplamiento entre componentes, facilitando la sustitución de implementaciones y el mocking en los tests.

4. Entidad Bank y Manejo de Duplicidad
   La entidad Bank se diseñó con un campo cbu (Clave Bancaria Uniforme) anotado con @Column(unique = true). Esta restricción a nivel de base de datos asegura la integridad de los datos. Adicionalmente, la capa de servicio realiza una validación proactiva antes de la inserción para devolver un error descriptivo (409 Conflict) si se intenta crear una entidad con un CBU ya existente.

#### Stack Tecnológico
Lenguaje: Java 17 (LTS)

Framework: Spring Boot 3

Gestión de Dependencias: Maven

Acceso a Datos: Spring Data JPA / Hibernate

Base de Datos: H2 Database (en memoria)

Testing: JUnit 5 y Mockito

Utilidades: Lombok (para reducir código boilerplate)

#### Características Implementadas
CRUD Completo: Operaciones de Crear, Leer (por ID y todos), Actualizar y Borrar entidades bancarias.

Endpoint de Auto-Consumo: Se incluye el endpoint /api/v1/banks/call-all-banks que, como se solicitó, realiza una llamada a otro endpoint (/api/v1/banks) de la misma API.

Validación de Duplicados: El sistema previene la creación de bancos con CBU repetido.

Manejo de Errores Robusto: Respuestas claras para recursos no encontrados (404) y conflictos por duplicidad (409).

Tests Unitarios: Cobertura de la lógica de negocio en la capa de servicio.

Consola H2: Habilitada para inspeccionar la base de datos en tiempo de ejecución.

#### Prerrequisitos

JDK 17 o superior.

Apache Maven 3.6 o superior.

#### Cómo Levantar el Proyecto

Clonar el repositorio:

`git clone <URL_DEL_REPOSITORIO>`

`cd <NOMBRE_DEL_PROYECTO>`

Compilar y empaquetar el proyecto con Maven:

`mvn clean install`

Ejecutar la aplicación:

`java -jar target/crudbanco-0.0.1-SNAPSHOT.jar`

La API estará disponible en `http://localhost:8080`

Acceder a la consola de H2:

Abrir en el navegador: `http://localhost:8080/h2-console`

Asegurarse de que el campo JDBC URL tenga el valor jdbc:h2:mem:testdb.

Hacer clic en Connect.

#### Seguridad con JWT

La API está protegida usando Spring Security y JSON Web Tokens. El flujo de autenticación es el siguiente:

Registro: Un nuevo usuario se registra a través del endpoint público POST /auth/register.

Login: El usuario envía sus credenciales (username y password) al endpoint público POST /auth/login.

Obtención de Token: Si las credenciales son válidas, la API devuelve un token JWT.

Acceso a Rutas Protegidas: Para acceder a cualquier otro endpoint (ej: el CRUD de bancos), el cliente debe incluir el token JWT en la cabecera Authorization de cada petición, con el formato Bearer <token>.

#### Cómo Probar la API

Se recomienda usar la colección de Postman incluida en el repositorio (banco-api.postman_collection.json).

##### Flujo de prueba:

Registrar un usuario: Enviar una petición POST a /auth/register con un username y password en el body.

Obtener el Token: Enviar una petición POST a /auth/login con las mismas credenciales. La colección de Postman está configurada para guardar automáticamente el token en una variable.

Configurar Autorización: La colección ya está configurada para usar el token guardado en todas las peticiones protegidas de la carpeta "Banks CRUD".

Ejecutar Peticiones: Ahora se pueden ejecutar todas las peticiones protegidas sin necesidad de pegar el token manualmente.

#### Endpoints de la API

Método HTTP

Endpoint

Descripción

##### GET

`/api/v1/banks`

Obtiene una lista de todos los bancos.

##### GET

`/api/v1/banks/{id}`

Obtiene un banco por su ID.

POST

/api/v1/banks

Crea un nuevo banco.

PUT

/api/v1/banks/{id}

Actualiza un banco existente.

DELETE

/api/v1/banks/{id}

Elimina un banco por su ID.

GET

/api/v1/banks/call-all-banks

Endpoint que consume la lista de todos los bancos.

#### Testing
Se han incluido tests unitarios para la clase BankService. Para ejecutarlos:

mvn test

Estos tests utilizan Mockito para simular (mockear) el BankRepository, asegurando que la lógica de negocio se prueba de forma aislada y sin depender de una base de datos real.

#### Uso con Postman
Se incluye en el repositorio una colección de Postman (postman_collection.json) con todas las peticiones listas para ser importadas y ejecutadas, facilitando la prueba manual de la API.
