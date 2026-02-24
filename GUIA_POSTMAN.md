# Guía de Pruebas en Postman

Esta guía te ayudará a probar todos los endpoints de la aplicación paso a paso.

## ⚙️ Configuración Inicial

1. **Iniciar la aplicación**
   ```bash
   mvn spring-boot:run
   ```

2. **Crear un usuario inicial en MySQL**
   
   Ejecuta este script SQL en MySQL Workbench para tener un usuario con el que autenticarte:
   
   ```sql
   USE TallerMVCSpring;
   
   INSERT INTO usuarios (nombre, apellido, user, password) 
   VALUES ('Admin', 'Sistema', 'admin', '$2a$10$YYPyZ8seO84OZN8HZLU9T.HrvP3uPH.0hF4qwQqN2MvLGKQQvQSu');
   ```
   
   **Credenciales del usuario inicial:**
   - Username: `admin`
   - Password: `admin123`

## 📋 Pruebas en Postman

### Test 1: Obtener todos los usuarios (SIN autenticación)

✅ **Debe funcionar sin credenciales**

```
Método: GET
URL: http://localhost:9000/api/usuarios
Authorization: No Auth
```

**Respuesta esperada (200 OK):**
```json
[
    {
        "id": 1,
        "nombre": "Admin",
        "apellido": "Sistema",
        "user": "admin",
        "password": "$2a$10$YYPyZ8seO84OZN8HZLU9T.HrvP3uPH.0hF4qwQqN2MvLGKQQvQSu"
    }
]
```

---

### Test 2: Obtener parámetros (SIN autenticación)

✅ **Debe funcionar sin credenciales**

```
Método: GET
URL: http://localhost:9000/api/params?nombre=Carlos&apellido=Ramirez
Authorization: No Auth
```

**Respuesta esperada (200 OK):**
```json
{
    "nombreCompleto": "Carlos Ramirez"
}
```

---

### Test 3: Crear nuevo usuario (CON autenticación)

🔒 **Requiere autenticación**

```
Método: POST
URL: http://localhost:9000/api/usuarios
Authorization: Basic Auth
  - Username: admin
  - Password: admin123
Headers:
  - Content-Type: application/json
Body (raw, JSON):
```

```json
{
    "nombre": "María",
    "apellido": "González",
    "user": "maria",
    "password": "maria123"
}
```

**Respuesta esperada (201 Created):**
```json
{
    "nombre": "MARÍA",
    "apellido": "GONZÁLEZ"
}
```

**Nota:** Observa que el nombre y apellido se retornan en MAYÚSCULAS.

---

### Test 4: Obtener usuario por ID (CON autenticación)

🔒 **Requiere autenticación**

```
Método: GET
URL: http://localhost:9000/api/usuarios/1
Authorization: Basic Auth
  - Username: admin
  - Password: admin123
```

**Respuesta esperada (200 OK):**
```json
{
    "id": 1,
    "nombre": "Admin",
    "apellido": "Sistema",
    "user": "admin",
    "password": "$2a$10$YYPyZ8seO84OZN8HZLU9T.HrvP3uPH.0hF4qwQqN2MvLGKQQvQSu"
}
```

---

## 🧪 Casos de Prueba Adicionales

### Test 5: Intentar crear usuario SIN autenticación

❌ **Debe fallar**

```
Método: POST
URL: http://localhost:9000/api/usuarios
Authorization: No Auth
Body (raw, JSON):
```

```json
{
    "nombre": "John",
    "apellido": "Doe",
    "user": "john",
    "password": "john123"
}
```

**Respuesta esperada (401 Unauthorized)**

---

### Test 6: Intentar obtener usuario por ID SIN autenticación

❌ **Debe fallar**

```
Método: GET
URL: http://localhost:9000/api/usuarios/1
Authorization: No Auth
```

**Respuesta esperada (401 Unauthorized)**

---

### Test 7: Autenticarse con usuario recién creado

Después de crear el usuario "maría" en el Test 3, puedes autenticarte con él:

```
Método: POST
URL: http://localhost:9000/api/usuarios
Authorization: Basic Auth
  - Username: maria
  - Password: maria123
Body (raw, JSON):
```

```json
{
    "nombre": "Pedro",
    "apellido": "López",
    "user": "pedro",
    "password": "pedro123"
}
```

**Respuesta esperada (201 Created):**
```json
{
    "nombre": "PEDRO",
    "apellido": "LÓPEZ"
}
```

---

## 📸 Capturas de Configuración en Postman

### Configurar Authorization (Basic Auth)

1. En Postman, selecciona la pestaña **"Authorization"**
2. En el dropdown "Type", selecciona **"Basic Auth"**
3. Ingresa:
   - **Username**: `admin`
   - **Password**: `admin123`
4. Postman automáticamente codificará las credenciales en Base64

### Configurar Headers

Para las peticiones POST, agrega el header:
```
Content-Type: application/json
```

### Configurar Body

Para las peticiones POST, selecciona:
- **Body** → **raw** → **JSON**

---

## ✅ Checklist de Pruebas

- [ ] Test 1: GET /api/usuarios (sin auth) ✅
- [ ] Test 2: GET /api/params (sin auth) ✅
- [ ] Test 3: POST /api/usuarios (con auth) 🔒
- [ ] Test 4: GET /api/usuarios/{id} (con auth) 🔒
- [ ] Test 5: POST /api/usuarios (sin auth) - debe fallar ❌
- [ ] Test 6: GET /api/usuarios/{id} (sin auth) - debe fallar ❌
- [ ] Test 7: Autenticación con usuario creado 🔒

---

## 🔍 Verificar en la Base de Datos

Puedes verificar que los usuarios se están guardando correctamente ejecutando en MySQL:

```sql
USE TallerMVCSpring;

SELECT id, nombre, apellido, user, 
       SUBSTRING(password, 1, 20) as password_hash
FROM usuarios;
```

**Notas:**
- La contraseña está codificada con BCrypt (empieza con `$2a$10$`)
- No puedes "descodificar" la contraseña, solo compararla
- Cada vez que creas un usuario con la misma contraseña, el hash será diferente (BCrypt usa salt)

---

## 🐛 Solución de Problemas

### Error: "Unable to connect to localhost:9000"
- Verifica que la aplicación esté corriendo
- Revisa la consola de Spring Boot para errores

### Error: "401 Unauthorized" en endpoint protegido
- Verifica que estés usando Basic Auth
- Verifica que el username y password sean correctos
- Asegúrate de que el usuario existe en la base de datos

### Error: "Cannot connect to database"
- Verifica que MySQL esté corriendo
- Verifica que la base de datos `TallerMVCSpring` exista
- Revisa las credenciales en `application.properties`

### Error: "Duplicate entry for key 'user'"
- Estás intentando crear un usuario con un username que ya existe
- Los usernames deben ser únicos

---

## 📊 Resumen de Endpoints

| Endpoint | Método | Auth | Descripción |
|----------|--------|------|-------------|
| `/api/usuarios` | GET | ❌ No | Lista todos los usuarios |
| `/api/usuarios` | POST | ✅ Sí | Crea un usuario (retorna nombre/apellido en mayúsculas) |
| `/api/usuarios/{id}` | GET | ✅ Sí | Obtiene un usuario por ID |
| `/api/params` | GET | ❌ No | Concatena nombre y apellido |

---

**¡Listo para probar!** 🚀
