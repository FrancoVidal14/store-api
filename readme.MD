# Store API — REST API con Spring Boot

API REST para el catálogo de un e-commerce (categorías y productos),
construida como proyecto de portfolio.

## Stack técnico

- **Java 21**
- **Spring Boot 4** (Spring Web)
- **Spring Data JPA / Hibernate** — persistencia y mapeo objeto-relacional
- **Spring Security** — autenticación básica (HTTP Basic)
- **Bean Validation** — validación de datos de entrada
- **H2** — base de datos en memoria

## Funcionalidades

- CRUD completo de Categorías y Productos
- Relación `@ManyToOne` entre Producto y Categoría (foreign key)
- Validación de entrada (nombre obligatorio, precio no negativo)
- Endpoints protegidos con autenticación

## Endpoints

| Método | Ruta | Descripción |
|--------|------|-------------|
| GET | `/categories` | Listar categorías |
| POST | `/categories` | Crear categoría |
| GET | `/categories/{id}` | Obtener categoría por id |
| DELETE | `/categories/{id}` | Eliminar categoría |
| GET | `/products` | Listar productos |
| POST | `/products` | Crear producto |
| GET | `/products/{id}` | Obtener producto por id |
| DELETE | `/products/{id}` | Eliminar producto |

## Cómo correrlo

```bash
./mvnw spring-boot:run
```

La API queda disponible en `http://localhost:8080`.
Autenticación básica — usuario: `admin`, contraseña: `admin123`.

## Ejemplo

```bash
curl -u admin:admin123 http://localhost:8080/products
```

## Autor

Franco Nicolás Vidal