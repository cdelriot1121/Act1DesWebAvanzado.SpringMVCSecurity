# Aplicación Spring Boot - Taller MVC + Spring Security

Esta es una aplicación Spring Boot que implementa un CRUD básico de usuarios con autenticación usando Spring Security.

## 📋 Requisitos

- Java 21
- MySQL 8.0+
- Maven
- Postman (para pruebas)

## 🗄️ Base de Datos

La aplicación usa una base de datos MySQL llamada `TallerMVCSpring`.

```sql
create database TallerMVCSpring;
```

## 🚀 Configuración

### application.properties

Ubicación: `src/main/resources/application.properties`

Configura:
- **Puerto del servidor**: 9000
- **Conexión a MySQL**: localhost:3306/TallerMVCSpring
- **Usuario**: root
- **Contraseña**: (vacía por defecto)
- **JPA/Hibernate**: Crea/actualiza automáticamente las tablas

```properties
server.port=9000
spring.datasource.url=jdbc:mysql://localhost:3306/TallerMVCSpring
spring.jpa.hibernate.ddl-auto=update
```

## 📁 Estructura del Proyecto

### 1. **Entities (Modelos)**

#### `Usuario.java`
- **Ubicación**: `src/main/java/com/example/DesarrolloWebAct1/entities/`
- **Descripción**: Entidad JPA que representa la tabla `usuarios` en la base de datos
- **Atributos**:
  - `id` (Long): Clave primaria autogenerada
  - `nombre` (String): Nombre del usuario
  - `apellido` (String): Apellido del usuario
  - `user` (String): Username único para autenticación
  - `password` (String): Contraseña codificada con BCrypt

```java
@Entity
@Table(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    // ... otros atributos
}
```

### 2. **DTOs (Data Transfer Objects)**

Los DTOs se usan para transferir datos entre capas sin exponer la entidad completa.

#### `UsuarioCreateDTO.java`
- **Descripción**: DTO para crear un nuevo usuario
- **Atributos**: nombre, apellido, user, password
- **Uso**: Recibe los datos del POST /api/usuarios

#### `UsuarioResponseDTO.java`
- **Descripción**: DTO de respuesta al crear un usuario
- **Atributos**: nombre, apellido (en MAYÚSCULAS)
- **Uso**: Retorna solo nombre y apellido convertidos a mayúsculas

#### `NombreCompletoDTO.java`
- **Descripción**: DTO para el endpoint de parámetros
- **Atributos**: nombreCompleto
- **Uso**: Retorna el nombre completo en formato JSON

### 3. **Repository**

#### `UsuarioRepository.java`
- **Ubicación**: `src/main/java/com/example/DesarrolloWebAct1/repository/`
- **Descripción**: Interface que extiende JpaRepository para acceso a datos
- **Métodos**:
  - Todos los métodos CRUD heredados de JpaRepository
  - `findByUser(String user)`: Busca un usuario por username (para autenticación)

```java
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByUser(String user);
}
```

### 4. **Service (Lógica de Negocio)**

#### `UsuarioService.java`
- **Ubicación**: `src/main/java/com/example/DesarrolloWebAct1/service/`
- **Descripción**: Contiene la lógica de negocio de la aplicación
- **Métodos**:
  - `crearUsuario()`: Crea un usuario, codifica su contraseña con BCrypt y retorna el DTO con mayúsculas
  - `obtenerTodosLosUsuarios()`: Retorna todos los usuarios de la BD
  - `obtenerUsuarioPorId()`: Busca un usuario específico por su ID

**Importante**: Este servicio inyecta `PasswordEncoder` para codificar contraseñas de forma segura.

### 5. **Controller (Endpoints REST)**

#### `UsuarioController.java`
- **Ubicación**: `src/main/java/com/example/DesarrolloWebAct1/controller/`
- **Descripción**: Define los 4 endpoints REST solicitados
- **Base URL**: `/api`

**Endpoints:**

1. **POST /api/usuarios** ✅ Requiere autenticación
   - Crea un nuevo usuario
   - Body: `{"nombre":"Juan", "apellido":"Perez", "user":"juan", "password":"123"}`
   - Respuesta: `{"nombre":"JUAN", "apellido":"PEREZ"}`

2. **GET /api/usuarios** ❌ Sin autenticación
   - Obtiene todos los usuarios
   - Respuesta: Array de usuarios completos

3. **GET /api/usuarios/{id}** ✅ Requiere autenticación
   - Obtiene un usuario por su ID
   - Respuesta: Usuario completo

4. **GET /api/params?nombre=xxx&apellido=yyy** ❌ Sin autenticación
   - Recibe parámetros vía query string
   - Respuesta: `{"nombreCompleto":"xxx yyy"}`

### 6. **Security (Configuración de Seguridad)**

#### `SecurityConfig.java`
- **Ubicación**: `src/main/java/com/example/DesarrolloWebAct1/security/`
- **Descripción**: Configura Spring Security
- **Funciones**:
  - Define qué endpoints requieren autenticación
  - Configura HTTP Basic Authentication
  - Desactiva CSRF para facilitar pruebas en Postman
  - Crea el bean `PasswordEncoder` (BCrypt)

```java
@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) {
        // Configuración de seguridad
    }
}
```

#### `CustomUserDetailsService.java`
- **Ubicación**: `src/main/java/com/example/DesarrolloWebAct1/security/`
- **Descripción**: Implementa `UserDetailsService` de Spring Security
- **Función**: Carga usuarios desde la base de datos para autenticación
- **Método principal**: `loadUserByUsername()` - Busca el usuario en la BD y lo retorna para que Spring Security valide las credenciales

## 🔐 Autenticación

La aplicación usa **HTTP Basic Authentication**:
- El usuario debe enviar sus credenciales en el header: `Authorization: Basic <base64>`
- En Postman: Pestaña "Authorization" → Tipo: "Basic Auth" → Ingresar user y password

## 📡 Pruebas en Postman

### 1. Crear el primer usuario (sin autenticación inicialmente)

Como no hay usuarios en la BD, el primer usuario debe crearse sin autenticación. Para esto, hay una configuración temporal en SecurityConfig.

**POST** `http://localhost:9000/api/usuarios`

Headers:
```
Content-Type: application/json
```

Body (raw JSON):
```json
{
    "nombre": "Juan",
    "apellido": "Perez",
    "user": "juan",
    "password": "123"
}
```

Respuesta esperada (201 Created):
```json
{
    "nombre": "JUAN",
    "apellido": "PEREZ"
}
```

### 2. Obtener todos los usuarios (sin autenticación)

**GET** `http://localhost:9000/api/usuarios`

No requiere autenticación.

Respuesta esperada (200 OK):
```json
[
    {
        "id": 1,
        "nombre": "Juan",
        "apellido": "Perez",
        "user": "juan",
        "password": "$2a$10$..."
    }
]
```

### 3. Obtener usuario por ID (con autenticación)

**GET** `http://localhost:9000/api/usuarios/1`

Authorization:
- Type: Basic Auth
- Username: `juan`
- Password: `123`

Respuesta esperada (200 OK):
```json
{
    "id": 1,
    "nombre": "Juan",
    "apellido": "Perez",
    "user": "juan",
    "password": "$2a$10$..."
}
```

### 4. Endpoint de parámetros (sin autenticación)

**GET** `http://localhost:9000/api/params?nombre=Carlos&apellido=Gomez`

No requiere autenticación.

Respuesta esperada (200 OK):
```json
{
    "nombreCompleto": "Carlos Gomez"
}
```

## 🔧 Cómo ejecutar

1. Crear la base de datos en MySQL:
```sql
create database TallerMVCSpring;
```

2. Configurar las credenciales de MySQL en `application.properties` si son diferentes:
```properties
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
```

3. Ejecutar la aplicación:
```bash
mvn spring-boot:run
```

O desde el IDE ejecutando `DesarrolloWebAct1Application.java`

4. La aplicación estará disponible en: `http://localhost:9000`

## 📊 Flujo de Datos

```
Cliente (Postman)
    ↓
Controller (recibe peticiones HTTP)
    ↓
Service (lógica de negocio)
    ↓
Repository (acceso a datos)
    ↓
Base de Datos MySQL
```

## 🔒 Seguridad Implementada

- **BCrypt**: Las contraseñas se codifican con BCrypt antes de guardarse
- **HTTP Basic**: Autenticación simple con usuario y contraseña
- **Spring Security**: Protege endpoints específicos
- **DTOs**: No se expone la entidad completa, solo los datos necesarios

## 📝 Notas Importantes

- El endpoint POST /api/usuarios está protegido, pero para crear el primer usuario puede que necesites ajustar temporalmente la configuración
- Las contraseñas nunca se almacenan en texto plano
- El parámetro `spring.jpa.hibernate.ddl-auto=update` crea automáticamente las tablas en la BD
- CSRF está desactivado para facilitar pruebas con Postman (en producción debería estar activo)

## 🎯 Resumen de Endpoints

| Método | Endpoint | Autenticación | Descripción |
|--------|----------|---------------|-------------|
| POST | /api/usuarios | ✅ Sí | Crear usuario |
| GET | /api/usuarios | ❌ No | Listar todos los usuarios |
| GET | /api/usuarios/{id} | ✅ Sí | Obtener usuario por ID |
| GET | /api/params | ❌ No | Nombre completo desde parámetros |

---
**Autor**: Desarrollo Web Actividad 1  
**Fecha**: Febrero 2026  
**Framework**: Spring Boot 4.0.3  
**Java**: 21
