Miniproyecto: Sistema de Autenticación y Control de Acceso con JWT en Spring Boot

Objetivo:
Desarrollar una aplicación RESTful en Spring Boot que implemente un sistema de autenticación basado en JSON Web Tokens (JWT) y control de acceso a endpoints según roles de usuario. El proyecto permitirá a los clientes autenticarse, recibir un token seguro y acceder a recursos protegidos de acuerdo con sus privilegios.

Alcance:

Autenticación de usuario:

Implementar un endpoint /auth/login que reciba credenciales (username y password).

Validar credenciales y, en caso de ser correctas, generar un JWT firmado con clave secreta.

El JWT debe contener un claim "roles" que indique los permisos del usuario.

Control de acceso a recursos protegidos:

Crear un endpoint /hello que solo pueda ser accedido por usuarios con el rol "USER".

Configurar Spring Security con JwtAuthenticationConverter para mapear correctamente los roles del JWT a GrantedAuthorities.

Aplicar @PreAuthorize("hasRole('USER')") para proteger el endpoint.

Seguridad y buenas prácticas:

Los JWT deben ser firmados con HMAC SHA-256 (HS256).

Configurar SecurityFilterChain para proteger los endpoints y validar la firma y expiración del token.

Desactivar CSRF para endpoints REST y permitir libre acceso solo a /auth/**.

Pruebas y validación:

Probar la autenticación enviando POST a /auth/login y verificando que se recibe un JWT válido.

Probar acceso al endpoint /hello enviando GET con el JWT en el header Authorization: Bearer <token>.

Verificar logs de Spring Security para confirmar que los roles se mapean correctamente y que la autorización se concede o deniega según corresponda.

Tecnologías y herramientas utilizadas:

Java 17+ / Spring Boot 3+

Spring Security + Spring Security OAuth2 Resource Server

JSON Web Tokens (JWT) con jjwt

Maven o Gradle

IDE: IntelliJ IDEA, Eclipse o VSCode

Cliente para pruebas: curl, Postman o cualquier cliente REST

Resultado esperado:

Endpoint /auth/login devuelve un JWT válido para usuarios autenticados.

Endpoint /hello devuelve 200 OK y mensaje "Hola usuario con rol USER 👋" solo para usuarios con rol "USER".

Los logs muestran correctamente la autenticación del token y el resultado de la autorización.

_____________________________________________________________________________________________________________
DEMO – Sistema de Autenticación y Control de Acceso con JWT
Descripción

Este proyecto es una aplicación RESTful en Spring Boot que implementa un sistema de autenticación basado en JSON Web Tokens (JWT) y control de acceso a endpoints según roles de usuario.

Los usuarios se autentican mediante /auth/login.

Reciben un JWT que contiene sus roles.

Pueden acceder a recursos protegidos (/hello) si tienen el rol adecuado.

Estructura del proyecto
DEMO
├── src
│   ├── main/java/com/example/demo/config/SecurityConfig.java
│   ├── main/java/com/example/demo/controller/AuthController.java
│   ├── main/java/com/example/demo/controller/HelloController.java
│   ├── main/java/com/example/demo/model/UserCredentials.java
│   └── main/java/com/example/demo/DemoApplication.java
└── src/main/resources/application.properties

Tecnologías utilizadas

Java 21+ / Spring Boot 3+

Spring Security + Spring Security OAuth2 Resource Server

JSON Web Tokens (JWT) con jjwt

Maven

Cliente REST: curl o Postman

Configuración

En application.properties, define la clave secreta para JWT:

jwt.secret=supersecretkeysupersecretkey123456

Endpoints
1. /auth/login (POST)

Descripción: Autentica usuario y devuelve JWT.

Request Body:

{
  "username": "user",
  "password": "password"
}


Response: JWT firmado con claim "roles": ["USER"].

2. /hello (GET)

Descripción: Endpoint protegido por rol "USER".

Header de autorización:

Authorization: Bearer <JWT>


Response exitoso:

Hola usuario con rol USER 👋


Response si no tiene rol o token inválido: 403 Forbidden

Ejemplo de pruebas con curl (Windows CMD)
1️⃣ Obtener JWT
curl.exe -X POST "http://localhost:8095/auth/login" -H "Content-Type: application/json" -d "{\"username\":\"user\",\"password\":\"password\"}"


La respuesta será un token como:

eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ1c2VyIiwicm9sZXMiOlsiUSER\"]...

2️⃣ Acceder a /hello con JWT
curl.exe -i -X GET "http://localhost:8095/hello" -H "Authorization: Bearer <JWT>"


Si el JWT es válido y tiene el rol "USER" recibirás:

HTTP/1.1 200 OK
Hola usuario con rol USER 👋

Logs y depuración

Para depurar roles y autorización, activar logs DEBUG en application.properties:

logging.level.org.springframework.security=DEBUG
logging.level.com.example.demo=DEBUG


Revisa la consola o logs/spring-boot.log para verificar:

Autenticación del JWT (JwtAuthenticationProvider)

Conversión de roles (JwtAuthenticationConverter)

Resultado de autorización (ExpressionAuthorizationDecision [granted=true])

Diagrama de flujo de conexión y pruebas
flowchart TD
    A[Cliente inicia] --> B[POST /auth/login con username y password]
    B --> C{Credenciales correctas?}
    C -- Sí --> D[AuthController genera JWT con claim "roles":["USER"]]
    C -- No --> E[Respuesta 401 Credenciales inválidas]
    D --> F[Cliente recibe JWT]
    F --> G[GET /hello con header Authorization: Bearer <JWT>]
    G --> H[SecurityFilterChain valida JWT: firma y expiración]
    H --> I[JwtAuthenticationConverter mapea roles a GrantedAuthorities]
    I --> J{Usuario tiene ROLE_USER?}
    J -- Sí --> K[PreAuthorize concede acceso → 200 OK]
    J -- No --> L[PreAuthorize deniega acceso → 403 Forbidden]
    K --> M[Respuesta: "Hola usuario con rol USER 👋"]
    L --> N[Respuesta: Forbidden]

🔹 Explicación del diagrama

Rectángulos: acciones realizadas por cliente o servidor.

Diamantes {}: decisiones o condiciones (credenciales correctas, roles).

Flechas: flujo de la petición y la respuesta.

Fin del flujo: resultado que recibe el cliente.