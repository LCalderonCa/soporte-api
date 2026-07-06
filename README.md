# API de Solicitudes de Soporte Técnico

API RESTful desarrollada con **Java 21** y **Spring Boot 3.3.4** para que una empresa de servicios tecnológicos pueda registrar, consultar, actualizar y eliminar solicitudes de soporte técnico, en reemplazo de un proceso manual basado en papel y correos electrónicos.

Proyecto individual desarrollado para el curso **Desarrollo de los Componentes del Negocio** (Desarrollo de Sistemas Front-End y Back-End) — IDAT.

## Tecnologías

- Java 21 (LTS)
- Spring Boot 3.3.4 (Spring Web, Spring Validation)
- Lombok
- springdoc-openapi 2.6.0 (Swagger UI)
- Maven

## Requisitos previos

- JDK 21 instalado (`java -version` debe mostrar 21.x)
- Maven 3.9+ (o usar el wrapper `mvnw` incluido en el proyecto)

## Instalación y ejecución

1. Descomprimir o clonar el proyecto.
2. Ubicarse en la carpeta raíz (`soporte-api/`).
3. Compilar el proyecto:
   ```bash
   mvn clean install
   ```
4. Ejecutar la aplicación:
   ```bash
   mvn spring-boot:run
   ```
5. La API queda disponible en `http://localhost:8080`.

No requiere configuración adicional ni base de datos: toda la información se guarda en memoria (`ConcurrentHashMap`) y se pierde al reiniciar la aplicación — esto es intencional, ya que el proyecto simula la persistencia según el alcance definido para el curso.

## Documentación interactiva (Swagger)

Con la aplicación en ejecución:

- Swagger UI: http://localhost:8080/swagger-ui.html
- Contrato OpenAPI (JSON): http://localhost:8080/api-docs

## Estructura del proyecto

```
src/main/java/com/soporte/api/
├── SoporteApiApplication.java   # Clase de arranque
├── model/                       # Entidades del dominio (Cliente, Tecnico, Solicitud, EstadoSolicitud)
├── dto/                         # Objetos de transferencia de datos (record), con validaciones
├── repository/                  # Simulación de persistencia en memoria
├── service/                     # Interfaces de servicio (lógica de negocio)
│   └── impl/                    # Implementaciones de los servicios
├── controller/                  # Controladores REST (endpoints)
├── exception/                   # Excepciones propias y manejo centralizado de errores
└── config/                      # Configuración de Swagger/OpenAPI
```

## Endpoints principales

| Recurso | Método | Endpoint | Descripción |
|---|---|---|---|
| Cliente | GET | `/api/clientes` | Lista todos los clientes |
| Cliente | GET | `/api/clientes/{id}` | Busca un cliente por id |
| Cliente | POST | `/api/clientes` | Registra un cliente |
| Cliente | PUT | `/api/clientes/{id}` | Actualiza un cliente |
| Cliente | DELETE | `/api/clientes/{id}` | Elimina un cliente |
| Técnico | GET | `/api/tecnicos` | Lista todos los técnicos |
| Técnico | GET | `/api/tecnicos/{id}` | Busca un técnico por id |
| Técnico | POST | `/api/tecnicos` | Registra un técnico |
| Técnico | PUT | `/api/tecnicos/{id}` | Actualiza un técnico |
| Técnico | DELETE | `/api/tecnicos/{id}` | Elimina un técnico |
| Solicitud | GET | `/api/solicitudes` | Lista todas las solicitudes |
| Solicitud | GET | `/api/solicitudes/{id}` | Busca una solicitud por id |
| Solicitud | POST | `/api/solicitudes` | Registra una solicitud (queda en estado `PENDIENTE`) |
| Solicitud | PUT | `/api/solicitudes/{id}` | Actualiza título, descripción, cliente o técnico |
| Solicitud | PATCH | `/api/solicitudes/{id}/estado` | Cambia el estado de la solicitud |
| Solicitud | DELETE | `/api/solicitudes/{id}` | Elimina una solicitud |

### Ejemplo de uso: crear un cliente y una solicitud

```bash
# 1. Crear un cliente
curl -X POST http://localhost:8080/api/clientes \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Juan Perez","correo":"juan.perez@correo.com","telefono":"987654321"}'

# 2. Crear una solicitud para ese cliente (usar el id devuelto en el paso anterior)
curl -X POST http://localhost:8080/api/solicitudes \
  -H "Content-Type: application/json" \
  -d '{"titulo":"No enciende el equipo","descripcion":"La PC no enciende desde ayer","clienteId":1}'

# 3. Cambiar el estado de la solicitud
curl -X PATCH http://localhost:8080/api/solicitudes/1/estado \
  -H "Content-Type: application/json" \
  -d '{"estado":"EN_PROCESO"}'
```

> Importante: una Solicitud siempre requiere un `clienteId` válido (debe existir previamente). El `tecnicoId` es opcional, pero si se envía, también debe existir.

## Pruebas

Se incluye una colección de Postman (`Soporte_Tecnico_API.postman_collection.json`) con el CRUD completo de las tres entidades y casos de error a propósito (validaciones fallidas, recursos inexistentes) para verificar el manejo centralizado de excepciones.

## Notas y alcance

- No usa base de datos real; la persistencia es simulada en memoria y se reinicia junto con la aplicación.
- Lombok se usa en las clases de `model` para generar getters/setters/constructores; los DTO usan `record` de Java.

## Autor

Calderón Cáceres, Lucio
