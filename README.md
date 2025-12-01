# Prueba Técnica - Risk Assessment Service

## Arquitectura y patrones de diseño

### CQRS vs CRUD tradicional
CQRS (Command Query Responsibility Segregation) separa las operaciones de lectura (Query) y escritura (Command) en modelos diferentes, mientras que CRUD tradicional usa el mismo modelo para ambas. CQRS permite optimizar cada operación independientemente, mejorando escalabilidad y rendimiento, especialmente en sistemas con alta concurrencia.

### Patrón Circuit Breaker
Es un patrón de resiliencia que previene fallos en cascada en arquitecturas distribuidas. Actúa como un interruptor que "abre" cuando un servicio falla repetidamente, evitando llamadas posteriores y permitiendo que el sistema se recupere. Implementaciones como Resilience4j o Hystrix lo usan.

### Tres principios de arquitectura limpia
1. *Dependencia de abstracciones*: Las capas internas no deben depender de detalles externos.
2. *Separación de responsabilidades*: Cada componente tiene una única responsabilidad.
3. *Independencia del framework*: La lógica de negocio no debe depender de frameworks específicos.

### Sistema evento-driven
Sistema donde los componentes se comunican mediante eventos asíncronos. Ejemplo práctico: Sistema de pedidos en e-commerce donde, al confirmar un pedido, se publica un evento "PedidoConfirmado" que dispara procesos paralelos de facturación, inventario y notificación.

## Spring boot y ecosistema

### Ciclo de vida de un bean en Spring
1. *Instanciación*: Creación del bean
2. *Inyección de dependencias*: Populación de propiedades
3. *Post-initialization*: Métodos @PostConstruct
4. *Destrucción*: Métodos @PreDestroy

### @RestController vs @Controller
@Controller se usa para aplicaciones MVC que devuelven vistas, mientras que @RestController combina @Controller y @ResponseBody para APIs REST que devuelven JSON/XML.

### @Component, @Service, @Repository
Son estereotipos de Spring con propósitos semánticos:
- @Component: Componente genérico
- @Service: Lógica de negocio
- @Repository: Acceso a datos (incluye traducción de excepciones)

### Scopes principales de beans
- *Singleton*: Una instancia por contenedor (default)
- *Prototype*: Nueva instancia por cada solicitud
- *Request*: Una instancia por petición HTTP
- *Session*: Una instancia por sesión HTTP
- *Application*: Una instancia por ServletContext

## Base de datos y persistencia

### @Transactional y propagación
Se usa para transacciones declarativas. Tipos de propagación comunes:
- REQUIRED: Usa transacción existente o crea nueva
- REQUIRES_NEW: Siempre crea nueva transacción
- NESTED: Transacción anidada
- MANDATORY: Requiere transacción existente

### Problemas de FetchType.LAZY/EAGER
- *EAGER*: Puede causar N+1 queries o traer datos innecesarios
- *LAZY*: Puede causar LazyInitializationException fuera de transacción

### Optimización de consultas JPA
1. *Paginación*: Usar Pageable para evitar traer todos los datos
2. *Entity Graphs*: Definir explícitamente relaciones a cargar
3. *Queries nativas*: Para consultas complejas con mejor rendimiento

## Seguridad y performance

### Spring Security con JWT
Spring Security filtra peticiones mediante filtros. Con JWT:
1. Cliente envía credenciales
2. Servidor valida y genera JWT
3. Cliente incluye JWT en header Authorization
4. Filtro JwtAuthenticationFilter valida token
5. SecurityContext establece autenticación

### Optimizar tiempo de inicio
1. Uso de spring-context-indexer
2. Lazy initialization de beans
3. Exclusión de autoconfiguraciones no necesarias
4. Compilación AOT (GraalVM)

### Memory leaks en Java
1. Uso de profiling tools (VisualVM, YourKit)
2. Cerrar recursos (Connection, Stream)
3. Evitar referencias estáticas a objetos grandes
4. Garbage collection tuning
5. Uso de WeakReference/SoftReference