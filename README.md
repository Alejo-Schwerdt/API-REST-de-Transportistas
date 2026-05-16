# API Transportista - Operaciones

API REST desarrollada con Spring Boot para la gestión de operaciones de una empresa transportista. Permite administrar empresas, camioneros, camiones y viajes, con autenticación JWT.

## Tecnologías

- Java 17
- Spring Boot 3.2.5
- Spring Security + JWT
- Spring Data JPA + Hibernate
- MySQL
- MapStruct
- Lombok
- Swagger (SpringDoc OpenAPI)
- Maven

## Requisitos previos

- Java 17
- Maven 3.9+
- MySQL 8+

## Configuración

1. Cloná el repositorio
2. Copiá el archivo de ejemplo y configurá tus datos:
```bash
cp src/main/resources/application.properties.example src/main/resources/application.properties
```
3. Editá `application.properties` con tu usuario y contraseña de MySQL

## Cómo ejecutar

```bash
mvn spring-boot:run -DskipTests
```

La API queda disponible en `http://localhost:8081`

## Documentación

Swagger UI disponible en: http://localhost:8081/swagger-ui/index.html

## Autenticación

La API usa JWT. Para acceder a los endpoints protegidos:

1. Registrarse: `POST /api/auth/register`
2. Hacer login: `POST /api/auth/login`
3. Usar el token recibido en el header: `Authorization: Bearer <token>`

## Endpoints principales

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST | /api/auth/register | Registro de usuario |
| POST | /api/auth/login | Login |
| GET | /api/empresa | Listar empresas |
| POST | /api/empresa | Crear empresa |
| POST | /api/empresa/{empresaId}/camioneros/{camioneroId} | Asignar camionero |
| GET | /api/camionero | Listar camioneros |
| POST | /api/camionero | Crear camionero |
| GET | /api/camiones | Listar camiones |
| POST | /api/camiones | Crear camión |
| GET | /api/viajes | Listar viajes |
| POST | /api/viajes | Crear viaje |
| GET | /api/viajes/camionero/{id} | Viajes por camionero |

## Relaciones entre entidades

- **Empresa ↔ Camionero**: ManyToMany (una empresa tiene muchos camioneros, un camionero puede trabajar en varias empresas)
- **Camionero → Viaje**: OneToMany (un camionero tiene muchos viajes)
- **Viaje → Camion**: ManyToOne (cada viaje usa un camión)

## Tests

```bash
mvn test
```

Incluye tests de Service y Controller para la entidad Empresa.
