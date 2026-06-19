AndesFin - Microservicio de Simulación de Inversiones
Descripción del Proyecto
AndesFin es una plataforma digital de microinversiones para clientes minoristas que desean invertir montos relativamente pequeños sin requerir asesoría financiera presencial. Este microservicio permite consultar usuarios, consultar productos de inversión, registrar simulaciones de inversión y consultar simulaciones anteriores por usuario.

La aplicación calcula automáticamente una selección de productos que representa una propuesta óptima para el usuario, respetando el límite de capital disponible y entregando métricas de retorno y riesgo de forma transparente.

Tecnologías Utilizadas
Java 21
Spring Boot 4.1.0
Spring Data JPA (Hibernate)
PostgreSQL 16
Lombok
Maven
Docker & Docker Compose
Patrones de Diseño Implementados
DTO Pattern: Para transferencia de datos entre capas
Repository Pattern: Para abstracción de acceso a datos
Service Pattern: Para lógica de negocio
Instalación y Ejecución
Requisitos Previos
Docker y Docker Compose instalados
Java 21 (para ejecución local)
Maven 3.9+ (para ejecución local)
Ejecución con Docker Compose (Recomendado)
Clonar el repositorio:
git clone <repositorio-url>
cd conjuntap2
Levantar los servicios:
docker-compose up -d
Verificar que los servicios estén corriendo:
docker-compose ps
La aplicación estará disponible en http://localhost:8080

La base de datos PostgreSQL estará disponible en localhost:5432

Ejecución Local
Configurar PostgreSQL localmente:
CREATE DATABASE andesfin;
CREATE USER andesfin WITH PASSWORD 'andesfin123';
GRANT ALL PRIVILEGES ON DATABASE andesfin TO andesfin;
Modificar src/main/resources/application.yaml para usar la base de datos local:
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/andesfin
Ejecutar la aplicación:
mvn spring-boot:run
Endpoints
GET /usuarios
Lista todos los usuarios del sistema.

Response:

[
  {
    "id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
    "nombre": "Juan Pérez",
    "email": "juan.perez@email.com",
    "capital_disponible": 5000.00
  },
  {
    "id": "b2c3d4e5-f6g7-8901-bcde-f23456789012",
    "nombre": "María García",
    "email": "maria.garcia@email.com",
    "capital_disponible": 8000.00
  }
]
GET /productos
Lista todos los productos financieros activos.

Response:

[
  {
    "id": "c3d4e5f6-g7h8-9012-cdef-345678901234",
    "nombre": "Fondo Acciones Tech",
    "descripcion": "Fondo de inversión en acciones tecnológicas",
    "costo": 1000.00,
    "porcentaje_retorno": 8.50,
    "activo": true
  },
  {
    "id": "d4e5f6g7-h8i9-0123-defg-456789012345",
    "nombre": "Bonos Corporativos AAA",
    "descripcion": "Bonos corporativos de alta calificación",
    "costo": 500.00,
    "porcentaje_retorno": 5.25,
    "activo": true
  }
]
POST /simulaciones
Realiza una simulación de inversión optimizada.

Request:

{
  "usuario_id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
  "capital_disponible": 3000.00,
  "productos": [
    {
      "nombre": "Fondo Acciones Tech",
      "precio": 1000.00,
      "porcentaje_ganancia": 8.50
    },
    {
      "nombre": "Bonos Corporativos AAA",
      "precio": 500.00,
      "porcentaje_ganancia": 5.25
    },
    {
      "nombre": "ETF Global",
      "precio": 1500.00,
      "porcentaje_ganancia": 12.00
    },
    {
      "nombre": "Fondo de Dividendos",
      "precio": 800.00,
      "porcentaje_ganancia": 6.75
    }
  ]
}
Response (Simulación Exitosa):

{
  "id": "f6g7h8i9-j0k1-2345-fghi-678901234567",
  "usuario_id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
  "fecha_simulacion": "2024-01-15T10:30:00Z",
  "capital_disponible": 3000.00,
  "productos_seleccionados": [
    {
      "nombre": "ETF Global",
      "precio": 1500.00,
      "porcentaje_ganancia": 12.00,
      "ganancia_esperada": 180.00
    },
    {
      "nombre": "Fondo Acciones Tech",
      "precio": 1000.00,
      "porcentaje_ganancia": 8.50,
      "ganancia_esperada": 85.00
    }
  ],
  "costo_total": 2500.00,
  "capital_restante": 500.00,
  "ganancia_total": 265.00,
  "retorno_total_porcentaje": 10.60,
  "eficiencia_capital": 83.33,
  "mensaje": "Simulación exitosa con ganancias óptimas"
}
Response (Fondos Insuficientes):

{
  "error": "Fondos insuficientes",
  "detalle": "El capital disponible ($500.00) es insuficiente para adquirir cualquier producto de la lista.",
  "capital_disponible": 500.00,
  "producto_mas_barato": 1200.00,
  "diferencia_necesaria": 700.00,
  "recomendacion": "Aumente su capital o consulte productos con menor inversión mínima."
}
GET /simulaciones/{usuarioId}
Consulta las simulaciones anteriores de un usuario.

Response:

[
  {
    "id": "f6g7h8i9-j0k1-2345-fghi-678901234567",
    "usuario_id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
    "fecha_simulacion": "2024-01-15T10:30:00Z",
    "capital_disponible": 3000.00,
    "ganancia_total": 265.00,
    "cantidad_productos": 2,
    "retorno_porcentaje": 10.60
  },
  {
    "id": "h8i9j0k1-l2m3-4567-hijk-890123456789",
    "usuario_id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
    "fecha_simulacion": "2024-01-14T14:20:00Z",
    "capital_disponible": 2000.00,
    "ganancia_total": 150.75,
    "cantidad_productos": 3,
    "retorno_porcentaje": 7.54
  }
]
Ejemplos de Uso con Tablas de Cálculo
Ejemplo 1: Simulación con Ganancias Óptimas
Request:

{
  "usuario_id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
  "capital_disponible": 3000.00,
  "productos": [
    {"nombre": "Fondo Acciones Tech", "precio": 1000.00, "porcentaje_ganancia": 8.50},
    {"nombre": "Bonos Corporativos AAA", "precio": 500.00, "porcentaje_ganancia": 5.25},
    {"nombre": "ETF Global", "precio": 1500.00, "porcentaje_ganancia": 12.00},
    {"nombre": "Fondo de Dividendos", "precio": 800.00, "porcentaje_ganancia": 6.75}
  ]
}
Proceso de Cálculo:

Producto	Precio	% Ganancia	Ganancia por Unidad
ETF Global	$1,500.00	12.00%	$180.00
Fondo Acciones Tech	$1,000.00	8.50%	$85.00
Fondo de Dividendos	$800.00	6.75%	$54.00
Bonos Corporativos AAA	$500.00	5.25%	$26.25
Tabla de Optimización (Capital: $3,000):

Combinación	Costo Total	Ganancia Total	Capital Restante
ETF Global + Fondo Acciones Tech	$2,500.00	$265.00	$500.00
ETF Global + Fondo de Dividendos	$2,300.00	$234.00	$700.00
Fondo Acciones Tech + Fondo de Dividendos + Bonos AAA	$2,300.00	$165.25	$700.00
Resultado: Se selecciona la combinación con mayor ganancia: ETF Global + Fondo Acciones Tech

Ejemplo 2: Simulación sin Ganancias Significativas
Request:

{
  "usuario_id": "b2c3d4e5-f6g7-8901-bcde-f23456789012",
  "capital_disponible": 1000.00,
  "productos": [
    {"nombre": "Bonos del Tesoro", "precio": 1200.00, "porcentaje_ganancia": 4.50},
    {"nombre": "Cuenta de Ahorro", "precio": 0.00, "porcentaje_ganancia": 1.50},
    {"nombre": "Fondo Conservador", "precio": 600.00, "porcentaje_ganancia": 3.25}
  ]
}
Proceso de Cálculo:

Producto	Precio	% Ganancia	Ganancia por Unidad
Fondo Conservador	$600.00	3.25%	$19.50
Cuenta de Ahorro	$0.00	1.50%	$0.00
Bonos del Tesoro	$1,200.00	4.50%	$54.00
Limitación: Bonos del Tesoro (
1,000).

Tabla de Opciones Viables (Capital: $1,000):

Combinación	Costo Total	Ganancia Total	Capital Restante
Fondo Conservador	$600.00	$19.50	$400.00
Fondo Conservador + Cuenta Ahorro	$600.00	$19.50	$400.00
Solo Cuenta Ahorro	$0.00	$0.00	$1,000.00
Resultado: Se selecciona Fondo Conservador con mensaje de ganancias mínimas.

Ejemplo 3: Fondos Insuficientes
Request:

{
  "usuario_id": "c3d4e5f6-g7h8-9012-cdef-345678901234",
  "capital_disponible": 500.00,
  "productos": [
    {"nombre": "Fondo Premium", "precio": 3000.00, "porcentaje_ganancia": 15.00},
    {"nombre": "Acciones Blue Chip", "precio": 1200.00, "porcentaje_ganancia": 9.50}
  ]
}
Análisis de Viabilidad:

Producto	Precio Requerido	Capital Disponible	Diferencia	Estado
Fondo Premium	$3,000.00	$500.00	-$2,500.00	No viable
Acciones Blue Chip	$1,200.00	$500.00	-$700.00	No viable
Resultado: Error de fondos insuficientes con recomendación.

Ejemplo 4: Simulación con Múltiples Productos y Capital Completo
Request:

{
  "usuario_id": "d4e5f6g7-h8i9-0123-defg-456789012345",
  "capital_disponible": 4000.00,
  "productos": [
    {"nombre": "ETF Global", "precio": 1500.00, "porcentaje_ganancia": 12.00},
    {"nombre": "Fondo Acciones Tech", "precio": 1000.00, "porcentaje_ganancia": 8.50},
    {"nombre": "Bonos Corporativos AAA", "precio": 500.00, "porcentaje_ganancia": 5.25},
    {"nombre": "Fondo de Dividendos", "precio": 800.00, "porcentaje_ganancia": 6.75},
    {"nombre": "Bonos del Tesoro", "precio": 1200.00, "porcentaje_ganancia": 4.50}
  ]
}
Proceso de Cálculo:

Producto	Precio	% Ganancia	Ganancia
ETF Global	$1,500.00	12.00%	$180.00
Fondo Acciones Tech	$1,000.00	8.50%	$85.00
Fondo de Dividendos	$800.00	6.75%	$54.00
Bonos Corporativos AAA	$500.00	5.25%	$26.25
Bonos del Tesoro	$1,200.00	4.50%	$54.00
Combinación Óptima: ETF Global (
1,000) + Fondo Dividendos (
500)

Total: $3,800.00 (95% del capital utilizado)
Ganancia Total: $345.25
Resultado: Simulación óptima con alta eficiencia de capital (95% utilizado)

Datos Iniciales
La aplicación se inicializa automáticamente con:

5 Usuarios con diferentes niveles de capital disponible
8 Productos Financieros con diferentes costos y porcentajes de retorno
Los datos se cargan automáticamente al levantar el entorno con docker-compose mediante el script data.sql.

Estructura del Proyecto
conjuntap2/
├── src/
│   ├── main/
│   │   ├── java/com/example/conjuntap2/
│   │   │   ├── controller/          # Controladores REST
│   │   │   ├── dto/                 # Data Transfer Objects
│   │   │   ├── entity/              # Entidades JPA
│   │   │   ├── repository/          # Repositorios JPA
│   │   │   ├── service/             # Lógica de negocio
│   │   │   └── Conjuntap2Application.java
│   │   └── resources/
│   │       ├── application.yaml     # Configuración
│   │       └── data.sql             # Datos iniciales
├── docker-compose.yml              # Orquestación Docker
├── Dockerfile                       # Imagen Docker
└── pom.xml                          # Dependencias Maven
Algoritmo de Optimización
El servicio de simulación utiliza un enfoque greedy para encontrar la combinación óptima de productos:

Filtrado de productos viables: Se eliminan los productos cuyo precio excede el capital disponible
Cálculo de ganancias: Se calcula la ganancia esperada para cada producto viable
Ordenamiento: Los productos se ordenan por porcentaje de ganancia descendente
Selección greedy: Se seleccionan productos secuencialmente mientras el costo acumulado no exceda el capital disponible
Persistencia: La simulación y sus detalles se guardan en la base de datos para auditoría
Transparencia y Auditoría
Cada simulación queda registrada con:

ID único (UUID)
ID del usuario
Fecha y hora de simulación
Capital disponible declarado
Productos evaluados
Productos seleccionados con desglose de costos y ganancias
Cálculos de costo/ganancia/riesgo
Esto garantiza trazabilidad y cumplimiento con normativas internas y buenas prácticas.