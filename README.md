# Franchise API

API REST desarrollada con **Java 21 y Spring Boot** para la administración de franquicias, sucursales y productos, permitiendo gestionar el inventario y consultar los productos con mayor stock por sucursal.

## Tecnologías utilizadas

- Java 21
- Spring Boot 4.2.1
- Gradle 9.9.4
- Spring Data JPA
- Hibernate
- MySQL 8.4
- Jakarta Validation
- Docker y Docker Compose

## Arquitectura

El proyecto implementa una arquitectura por capas para separar responsabilidades y facilitar el mantenimiento:

```text
com.franchise.api
├── controller
├── dto
├── entity
├── exception
├── mapper
├── repository
├── service
└── FranchiseApiApplication.java
```

- **Controller:** expone los endpoints REST.
- **DTO:** define los objetos de entrada y salida.
- **Entity:** representa las entidades persistidas en la base de datos.
- **Exception:** centraliza el manejo de excepciones.
- **Mapper:** transforma entidades en objetos de respuesta.
- **Repository:** gestiona el acceso a datos mediante Spring Data JPA.
- **Service:** contiene las reglas y lógica de negocio.

## Modelo de datos

La solución maneja tres entidades principales:

- **Franchise:** representa una franquicia.
- **Branch:** representa una sucursal asociada a una franquicia.
- **Product:** representa un producto asociado a una sucursal, con su respectivo stock.

Relaciones:

```text
Franchise (1) ────── (*) Branch
Branch    (1) ────── (*) Product
```

## Ejecución local con Docker

### Requisitos

- Docker Desktop instalado y en ejecución.
- Git.

### Iniciar la aplicación

Clonar el repositorio:

```bash
git clone https://github.com/IvanLopez18/franchise-api.git
cd franchise-api
```

Crear el archivo de variables de entorno:

```bash
copy .env.example .env
```

Construir las imágenes e iniciar los servicios:

```bash
docker compose up --build -d
```

Verificar los contenedores:

```bash
docker compose ps
```

Consultar los registros de la API:

```bash
docker compose logs -f app
```

La API estará disponible en:

```text
http://localhost:8080
```

### Detener la aplicación

```bash
docker compose down
```

Para detener los servicios y eliminar también los datos persistidos de MySQL:

```bash
docker compose down -v
```

**Nota:** el último comando elimina el volumen de la base de datos.

## Endpoints disponibles

Todos los endpoints utilizan JSON para el intercambio de información.

| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/api/franchises` | Crear franquicia |
| PATCH | `/api/franchises/{franchiseId}` | Actualizar nombre de franquicia |
| POST | `/api/franchises/{franchiseId}/branches` | Crear sucursal |
| GET | `/api/franchises/{franchiseId}/branches` | Consultar sucursales |
| PATCH | `/api/franchises/{franchiseId}/branches/{branchId}` | Actualizar nombre de sucursal |
| POST | `/api/branches/{branchId}/products` | Crear producto |
| GET | `/api/branches/{branchId}/products` | Consultar productos de sucursal |
| DELETE | `/api/branches/{branchId}/products/{productId}` | Eliminar producto |
| PATCH | `/api/products/{productId}/stock` | Actualizar stock |
| PATCH | `/api/products/{productId}` | Actualizar nombre de producto |
| GET | `/api/franchises/{franchiseId}/top-stock-products` | Consultar productos con mayor stock por sucursal |

## Ejemplos de solicitudes

### Crear franquicia

`POST /api/franchises`

```json
{
  "name": "Franquicia Medellin"
}
```

### Crear sucursal

`POST /api/franchises/1/branches`

```json
{
  "name": "Sucursal Centro"
}
```

### Crear producto

`POST /api/branches/1/products`

```json
{
  "name": "Televisor Samsung",
  "stock": 25
}
```

### Actualizar stock

`PATCH /api/products/1/stock`

```json
{
  "stock": 85
}
```

### Consultar productos con mayor stock

`GET /api/franchises/1/top-stock-products`

Este endpoint devuelve el producto con mayor inventario de cada sucursal perteneciente a la franquicia consultada.

Ejemplo de respuesta:

```json
[
  {
    "branchId": 1,
    "branchName": "Sucursal Centro",
    "productId": 2,
    "productName": "Portatil Lenovo",
    "stock": 40
  },
  {
    "branchId": 2,
    "branchName": "Sucursal Norte",
    "productId": 3,
    "productName": "Teclado Logitech",
    "stock": 50
  }
]
```

## Validaciones y manejo de errores

La aplicación utiliza Jakarta Validation para validar los datos recibidos.

Entre las validaciones implementadas se encuentran:

- El nombre es obligatorio.
- El nombre no puede superar los 100 caracteres.
- El stock es obligatorio al crear productos.
- El stock no puede ser negativo.

El manejo de excepciones se centraliza mediante `GlobalExceptionHandler`, proporcionando respuestas estructuradas para los errores de validación y recursos no encontrados.

## Persistencia

Se utiliza MySQL como sistema de gestión de base de datos y Spring Data JPA para las operaciones de persistencia.

Hibernate administra la creación y actualización del esquema de base de datos.

## Autor

Desarrollado como solución al reto técnico de administración de franquicias.