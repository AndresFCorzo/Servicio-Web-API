# 🏢 GESTOR EMPRESARIAL API

## Descripción
API REST para autenticación de usuarios del sistema Gestor Empresarial Integrado.

## Tecnologías
- Java 11
- Spring Boot 2.7.0
- Spring Security
- JWT (JSON Web Tokens)
- JPA / Hibernate
- MySQL 8.0
- Maven

## Endpoints

### POST /api/auth/login
Autentica a un usuario y devuelve un token JWT.

**Request:**
```json
{
    "username": "admin",
    "password": "admin123"
}