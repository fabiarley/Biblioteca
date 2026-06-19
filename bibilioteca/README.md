# Biblioteca Backend

Sistema de gestión de biblioteca desarrollado con Spring Boot 3.2 y MySQL.

## Requisitos

- Java 17
- Maven
- MySQL 8+

## Configuración

### 1. Base de datos

Ejecuta el siguiente script en MySQL para crear la base de datos, las tablas y cargar datos de prueba:

```sql
CREATE DATABASE IF NOT EXISTS biblioteca_db;
USE biblioteca_db;

-- Tabla de usuarios
CREATE TABLE usuarios (
    id_usuario BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    correo VARCHAR(100) UNIQUE NOT NULL,
    contrasena VARCHAR(255) NOT NULL,
    rol VARCHAR(20) DEFAULT 'USER',
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Tabla de libros
CREATE TABLE libros (
    id_libro BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(200) NOT NULL,
    autor VARCHAR(100) NOT NULL,
    año INT NOT NULL,
    isbn VARCHAR(20),
    disponible BOOLEAN DEFAULT TRUE,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Tabla de préstamos
CREATE TABLE prestamos (
    id_prestamo BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_usuario BIGINT NOT NULL,
    id_libro BIGINT NOT NULL,
    fecha_prestamo DATE NOT NULL,
    fecha_devolucion_esperada DATE NOT NULL,
    fecha_devolucion_real DATE,
    estado VARCHAR(20) DEFAULT 'ACTIVO',
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario) ON DELETE CASCADE,
    FOREIGN KEY (id_libro) REFERENCES libros(id_libro) ON DELETE CASCADE
);

-- Datos de prueba
INSERT INTO usuarios (nombre, correo, contrasena, rol) VALUES
('Admin', 'admin@biblioteca.com', '$2a$10$N9qo8uLOickgx2ZMRZoMye1VHXmZHkD3xYJdqPKCLvKFvJUPjdJQC', 'ADMIN');
-- Contraseña: admin123

INSERT INTO libros (titulo, autor, año, isbn, disponible) VALUES
('Cien años de soledad', 'Gabriel García Márquez', 1967, '978-0307474728', TRUE),
('Don Quijote de la Mancha', 'Miguel de Cervantes', 1605, '978-8424936464', TRUE),
('1984', 'George Orwell', 1949, '978-0451524935', TRUE),
('El principito', 'Antoine de Saint-Exupéry', 1943, '978-0156012195', TRUE),
('Crónica de una muerte anunciada', 'Gabriel García Márquez', 1981, '978-0307387387', TRUE);
```

### 2. Configuración de conexión

En `src/main/resources/application.properties` ajusta las credenciales de MySQL si es necesario:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/biblioteca_db?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=
```

## Ejecutar el proyecto

```bash
./mvnw spring-boot:run
```

El servidor arranca en `http://localhost:8080`.

## Endpoints

### Autenticación
| Método | Ruta | Descripción |
|--------|------|-------------|
| POST | `/api/auth/register` | Registrar usuario |
| POST | `/api/auth/login` | Iniciar sesión |

### Libros
| Método | Ruta | Descripción |
|--------|------|-------------|
| GET | `/api/libros` | Listar todos |
| GET | `/api/libros/disponibles` | Listar disponibles |
| GET | `/api/libros/{id}` | Buscar por ID |
| POST | `/api/libros` | Crear libro |
| PUT | `/api/libros/{id}` | Actualizar libro |
| DELETE | `/api/libros/{id}` | Eliminar libro |

### Préstamos
| Método | Ruta | Descripción |
|--------|------|-------------|
| GET | `/api/prestamos` | Listar todos |
| GET | `/api/prestamos/activos` | Listar activos |
| POST | `/api/prestamos` | Crear préstamo |
| PUT | `/api/prestamos/{id}/devolver` | Registrar devolución |

## Estructura del proyecto

```
src/main/java/com/biblioteca/bibilioteca/
├── config/          # Seguridad y CORS
├── controller/      # Controladores REST
├── dto/             # Objetos de transferencia de datos
├── model/           # Entidades JPA
├── repository/      # Acceso a datos
└── service/         # Lógica de negocio
```
