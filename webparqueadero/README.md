# 🅿️ Sistema de Gestión de Parqueadero
### Parcial 2 – Programación Web – USCO

---

## 📋 Descripción

Aplicación web para la gestión de entradas y salidas de un parqueadero, con control de acceso por roles: **ADMINISTRADOR**, **ACOMODADOR** y **CLIENTE**.

---

## 🏗️ Tecnologías

| Tecnología | Versión |
|---|---|
| Java | 21 |
| Spring Boot | 3.3.5 |
| Spring Security | 6.x |
| Spring Data JPA | 3.x |
| Thymeleaf | 3.x |
| MySQL | 8.x |
| SpringDoc OpenAPI (Swagger) | 2.6.0 |
| Lombok | Latest |

---

## ⚙️ Configuración y Ejecución

### 1. Base de Datos

```bash
mysql -u root -p < sql/parqueadero_script.sql
```

### 2. Ajustar application.properties (si es necesario)

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/parqueadero
spring.datasource.username=root
spring.datasource.password=20061116past
```

### 3. Compilar y ejecutar

```bash
mvn clean install
mvn spring-boot:run
```

---

## 👤 Credenciales de Prueba

| Usuario | Contraseña | Rol |
|---|---|---|
| admin | admin123 | ADMINISTRADOR |
| acomodador1 | acomo123 | ACOMODADOR |
| cliente1 | cliente123 | CLIENTE |

---

## 🔐 Permisos por Rol

| Acción | ADMINISTRADOR | ACOMODADOR | CLIENTE |
|---|---|---|---|
| Ver registros | ✅ | ✅ | ✅ |
| Crear entrada | ✅ | ❌ | ❌ |
| Editar entrada | ✅ | ❌ | ❌ |
| Eliminar entrada | ✅ | ❌ | ❌ |
| Actualizar ubicación | ✅ | ✅ | ❌ |
| Registrar salida | ✅ | ❌ | ❌ |

---

## 🌐 URLs de la Aplicación

| URL | Descripción |
|---|---|
| `http://localhost:8080/login` | Página de inicio de sesión |
| `http://localhost:8080/dashboard` | Redirige según el rol |
| `http://localhost:8080/admin/entradas` | Vista Administrador |
| `http://localhost:8080/acomodador/entradas` | Vista Acomodador |
| `http://localhost:8080/cliente/entradas` | Vista Cliente |
| `http://localhost:8080/swagger-ui.html` | Documentación Swagger |
| `http://localhost:8080/v3/api-docs` | OpenAPI JSON |

---

## 📡 API REST Endpoints

### Entradas de Vehículos (`/api/entradas`)

| Método | Endpoint | Rol requerido | Descripción |
|---|---|---|---|
| GET | `/api/entradas` | Todos | Listar todas las entradas |
| GET | `/api/entradas/activas` | Todos | Listar vehículos activos |
| GET | `/api/entradas/{id}` | Todos | Obtener entrada por ID |
| POST | `/api/entradas` | ADMINISTRADOR | Crear nueva entrada |
| PUT | `/api/entradas/{id}` | ADMINISTRADOR | Actualizar entrada |
| PATCH | `/api/entradas/{id}/ubicacion` | ADMIN / ACOMODADOR | Actualizar ubicación |
| PATCH | `/api/entradas/{id}/salida` | ADMINISTRADOR | Registrar salida |
| DELETE | `/api/entradas/{id}` | ADMINISTRADOR | Eliminar entrada |

### Tipos de Vehículo (`/api/tipos-vehiculo`)

| Método | Endpoint | Rol requerido | Descripción |
|---|---|---|---|
| GET | `/api/tipos-vehiculo` | Todos | Listar tipos |
| GET | `/api/tipos-vehiculo/{id}` | Todos | Obtener tipo por ID |
| POST | `/api/tipos-vehiculo` | ADMINISTRADOR | Crear tipo |
| PUT | `/api/tipos-vehiculo/{id}` | ADMINISTRADOR | Actualizar tipo |
| DELETE | `/api/tipos-vehiculo/{id}` | ADMINISTRADOR | Eliminar tipo |

### Usuarios (`/api/usuarios`)

| Método | Endpoint | Rol requerido | Descripción |
|---|---|---|---|
| GET | `/api/usuarios` | ADMINISTRADOR | Listar usuarios |
| GET | `/api/usuarios/{id}` | ADMINISTRADOR | Obtener usuario |
| POST | `/api/usuarios` | ADMINISTRADOR | Crear usuario |
| PUT | `/api/usuarios/{id}` | ADMINISTRADOR | Actualizar usuario |
| DELETE | `/api/usuarios/{id}` | ADMINISTRADOR | Eliminar usuario |

---

## 📦 Estructura del Proyecto

```
src/main/java/co/edu/usco/pw/webparqueadero/
├── WebParqueaderoApplication.java
├── ServletInitializer.java
├── config/
│   ├── SecurityConfig.java        # Spring Security + roles
│   ├── SwaggerConfig.java         # OpenAPI / Swagger UI
│   └── DataInitializer.java       # Datos iniciales al arrancar
├── controller/
│   ├── MainController.java        # Vistas MVC (Thymeleaf)
│   ├── EntradaVehiculoRestController.java  # API REST
│   ├── TipoVehiculoRestController.java     # API REST
│   └── UsuarioRestController.java          # API REST
├── model/
│   ├── EntradaVehiculo.java
│   ├── TipoVehiculo.java
│   └── Usuario.java
├── repository/
│   ├── EntradaVehiculoRepository.java
│   ├── TipoVehiculoRepository.java
│   └── UsuarioRepository.java
├── security/
│   └── CustomUserDetailsService.java
└── service/
    ├── EntradaVehiculoService.java
    ├── TipoVehiculoService.java
    └── UsuarioService.java
```
