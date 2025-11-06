# CRUD Tarea - Guía de Referencia Rápida

## 📋 Resumen de Archivos Creados

### 1. **Entidad - Tarea.java**
- Ubicación: `upedu.edu.pe.app_post.entity`
- Campos: id, titulo, descripcion, fechaEntrega, estado
- Anotaciones: @Entity, @Table, @Data, @NoArgsConstructor, @AllArgsConstructor (Lombok)

### 2. **Repositorio - TareaRepository.java**
- Ubicación: `upedu.edu.pe.app_post.repository`
- Extiende: JpaRepository<Tarea, Long>
- Anotación: @Repository

### 3. **Servicio (Interfaz) - TareaService.java**
- Ubicación: `upedu.edu.pe.app_post.service`
- Métodos:
  - `List<Tarea> listarTodas()`
  - `Optional<Tarea> obtenerPorId(Long id)`
  - `Tarea crear(Tarea tarea)`
  - `Tarea actualizar(Long id, Tarea tarea)`
  - `void eliminar(Long id)`

### 4. **Servicio (Implementación) - TareaServiceImpl.java**
- Ubicación: `upedu.edu.pe.app_post.serviceImpl`
- Implementa: TareaService
- Anotación: @Service
- Inyección: @Autowired TareaRepository

### 5. **Controlador REST - TareaController.java**
- Ubicación: `upedu.edu.pe.app_post.controller`
- Anotaciones: @RestController, @RequestMapping("/api/tareas"), @CrossOrigin
- Métodos:
  - `GET /api/tareas` - Listar todas
  - `GET /api/tareas/{id}` - Obtener por ID
  - `POST /api/tareas` - Crear nueva
  - `PUT /api/tareas/{id}` - Actualizar
  - `DELETE /api/tareas/{id}` - Eliminar

### 6. **DTO - TareaDTO.java** (Opcional pero recomendado)
- Ubicación: `upedu.edu.pe.app_post.dto`
- Validaciones con: @Valid, @NotBlank, @NotNull, @Size, @Pattern, @FutureOrPresent

### 7. **Manejador de Excepciones - GlobalExceptionHandler.java**
- Ubicación: `upedu.edu.pe.app_post.exception`
- Anotación: @RestControllerAdvice
- Maneja:
  - ResourceNotFoundException
  - MethodArgumentNotValidException
  - Excepciones genéricas

### 8. **Excepción Personalizada - ResourceNotFoundException.java**
- Ubicación: `upedu.edu.pe.app_post.exception`
- Extiende: RuntimeException

---

## 🔌 Endpoints REST

### Listar todas las tareas
```bash
GET http://localhost:8080/api/tareas
```

### Obtener tarea por ID
```bash
GET http://localhost:8080/api/tareas/1
```

### Crear nueva tarea
```bash
POST http://localhost:8080/api/tareas
Content-Type: application/json

{
  "titulo": "Hacer informe",
  "descripcion": "Realizar informe mensual completo",
  "fechaEntrega": "2025-12-31",
  "estado": "PENDIENTE"
}
```

### Actualizar tarea
```bash
PUT http://localhost:8080/api/tareas/1
Content-Type: application/json

{
  "titulo": "Hacer informe final",
  "descripcion": "Realizar informe mensual completo y revisado",
  "fechaEntrega": "2025-12-31",
  "estado": "EN_PROGRESO"
}
```

### Eliminar tarea
```bash
DELETE http://localhost:8080/api/tareas/1
```

---

## 📝 Estados Válidos

- **PENDIENTE**: Tarea aún no iniciada
- **EN_PROGRESO**: Tarea en desarrollo
- **COMPLETADO**: Tarea finalizada
- **CANCELADO**: Tarea cancelada

---

## ✅ Dependencias Requeridas (en pom.xml)

Asegúrate de tener estas dependencias:

```xml
<!-- Spring Boot Starter Data JPA -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>

<!-- Spring Boot Starter Web -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>

<!-- MySQL Connector -->
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-java</artifactId>
    <version>8.0.33</version>
</dependency>

<!-- Lombok -->
<dependency>
    <groupId>org.projectlombok</groupId>
    <artifactId>lombok</artifactId>
    <optional>true</optional>
</dependency>

<!-- Jakarta Validation -->
<dependency>
    <groupId>jakarta.validation</groupId>
    <artifactId>jakarta.validation-api</artifactId>
</dependency>

<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-validation</artifactId>
</dependency>
```

---

## 🚀 Pasos para Ejecutar

1. **Crear la base de datos** (si no existe):
```sql
CREATE DATABASE dicsar_db3;
USE dicsar_db3;
```

2. **Compilar el proyecto**:
```bash
mvn clean install
```

3. **Ejecutar la aplicación**:
```bash
mvn spring-boot:run
```

4. **Verificar que está funcionando**:
```bash
curl http://localhost:8080/api/tareas
```

---

## 📱 Consumo desde Flutter

Ejemplo básico de llamada desde Flutter:

```dart
final response = await http.get(
  Uri.parse('http://localhost:8080/api/tareas'),
  headers: {'Content-Type': 'application/json'},
);
```

---

## 🔍 Estructura de Carpetas Generada

```
src/main/java/upedu/edu/pe/app_post/
├── controller/
│   └── TareaController.java
├── entity/
│   └── Tarea.java
├── repository/
│   └── TareaRepository.java
├── service/
│   └── TareaService.java
├── serviceImpl/
│   └── TareaServiceImpl.java
├── dto/
│   └── TareaDTO.java
└── exception/
    ├── ResourceNotFoundException.java
    └── GlobalExceptionHandler.java
```

---

## 💡 Notas Importantes

- La tabla `tareas` se crea automáticamente en MySQL gracias a `spring.jpa.hibernate.ddl-auto=update`
- Los campos tienen validaciones a nivel de base de datos (@Column) y aplicación (@Valid)
- El controlador tiene @CrossOrigin para permitir solicitudes desde Flutter
- Los códigos de estado HTTP son semánticos (201 para creación, 404 para no encontrado, etc.)
- El manejador global de excepciones devuelve respuestas estructuradas en JSON
