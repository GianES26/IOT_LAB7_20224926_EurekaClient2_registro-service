# Registro Service - Microservicio de Registro con Feign Client

## Descripción
Microservicio de registro que actúa como el punto único de entrada para la aplicación Android. Orquesta las validaciones de DNI y correo utilizando Feign Client para comunicarse con el microservicio de validación.

## Características
- Cliente Eureka (se registra automáticamente en el servidor Eureka)
- Feign Client para comunicación con `validacion-service`
- Endpoint REST para registro desde aplicación Android
- Manejo de errores y respuestas estructuradas
- Endpoints de salud y información del servicio

## Configuración

### Puerto
- **Desarrollo**: 8080
- **Docker**: 8080

### Eureka Server
- **URL**: http://localhost:8761/eureka/

## Endpoints

### POST /registro
Endpoint principal que será consumido por la aplicación Android.

**Request Body:**
```json
{
    "dni": "12345678",
    "correo": "usuario@pucp.edu.pe",
    "nombre": "Juan Pérez"
}
```

**Response Exitosa (200 OK):**
```json
{
    "success": true,
    "mensaje": "Datos validados correctamente. Puede proceder con el registro en Firebase.",
    "dni": "12345678",
    "correo": "usuario@pucp.edu.pe",
    "nombre": "Juan Pérez"
}
```

**Response Error (400 Bad Request):**
```json
{
    "success": false,
    "error": "DNI no válido: El DNI debe tener exactamente 8 dígitos"
}
```

### GET /health
Endpoint de verificación del estado del servicio.

**Response:**
```json
{
    "status": "UP",
    "service": "Registro Service",
    "timestamp": 1699123456789
}
```

### GET /info
Información del servicio.

**Response:**
```json
{
    "service": "registro-service",
    "description": "Microservicio de registro que orquesta validaciones",
    "version": "1.0.0",
    "endpoints": ["/registro", "/health", "/info"]
}
```

## Dependencias del Microservicio de Validación
Este servicio requiere que el `validacion-service` esté ejecutándose y registrado en Eureka con los siguientes endpoints:
- `GET /validar/dni/{dni}`
- `GET /validar/correo/{correo}`

## Lógica de Funcionamiento

1. **Recibe** el JSON con DNI, correo y nombre desde la app Android
2. **Valida DNI** usando Feign Client → `validacion-service/validar/dni/{dni}`
3. **Valida correo** usando Feign Client → `validacion-service/validar/correo/{correo}`
4. **Si ambas validaciones son exitosas**: responde HTTP 200 OK
5. **Si alguna validación falla**: responde HTTP 400 Bad Request con mensaje específico
6. **En caso de error interno**: responde HTTP 500 con detalles del error

## Construcción y Ejecución

### Compilar
```bash
./mvnw clean package
```

### Ejecutar localmente
```bash
./mvnw spring-boot:run
```

### Docker
```bash
# Construir imagen
docker build -t registro-service .

# Ejecutar contenedor
docker run -p 8080:8080 registro-service
```

## Integración con App Android

La aplicación Android debe hacer una petición POST a este endpoint antes de registrar el usuario en Firebase:

```java
// Ejemplo de uso en Android
String url = "http://<IP-DE-SU-PC>:8080/registro";
// Enviar JSON con dni, correo, nombre
// Si respuesta es 200 OK → proceder con Firebase
// Si respuesta es 400/500 → mostrar error al usuario
```

## Variables de Entorno para Docker
- `EUREKA_URL`: URL del servidor Eureka (default: http://eureka-server:8761/eureka)

## Notas de Desarrollo
- El servicio utiliza `@CrossOrigin(origins = "*")` para permitir peticiones desde cualquier origen durante desarrollo
- En producción, configurar CORS apropiadamente
- Los logs del servicio se pueden ver en los endpoints de Actuator