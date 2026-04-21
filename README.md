# Clean Pedidos - Sistema de Gestión de Ordenes

Este proyecto consiste en una API REST desarrollada con Java 17 y Spring Boot, estructurada bajo los principios de Arquitectura Limpia (Clean Architecture) para garantizar el desacoplamiento y la mantenibilidad del software.

---

## Arquitectura y Diseño

La solución se ha implementado utilizando una separación por círculos concéntricos, donde las dependencias siempre apuntan hacia el centro (el dominio).

### Organización de Capas

1. Domain: Contiene las entidades principales y los objetos de valor que definen las reglas de negocio base.
2. Usecase: Define los contratos (interfaces) de los casos de uso y los puertos de entrada y salida.
3. Adapter: Implementa los adaptadores de entrada (Controladores REST) y de salida (Repositorios de persistencia).
4. Config: Se encarga del ensamblaje (wiring) explícito de los beans de Spring para mantener el núcleo libre de anotaciones del framework.

---

## Estructura del Proyecto

La jerarquía de paquetes sigue la segmentación por capas del modelo:

* src/main/java/com/example/cleanpedidos/domain
* src/main/java/com/example/cleanpedidos/usecase
* src/main/java/com/example/cleanpedidos/adapter
* src/main/java/com/example/cleanpedidos/config

---

## Guía de Uso y Ejecución

### Requisitos Técnicos
* Java Development Kit (JDK) 17 o superior.
* Maven Wrapper (incluido en el repositorio).

### Comandos de Terminal

Para iniciar la aplicación en sistemas basados en Unix:
./mvnw spring-boot:run

Para iniciar la aplicación en Windows PowerShell:
.\mvnw.cmd spring-boot:run

Para ejecutar la suite de pruebas unitarias e integrales:
./mvnw clean test

---

## Documentación de la API

La aplicación expone los siguientes endpoints para la gestión de pedidos:

| Método | Endpoint | Descripción |
| --- | --- | --- |
| POST | /api/pedidos | Crea un nuevo registro de pedido |
| GET | /api/pedidos/{id} | Consulta los detalles de un pedido específico |
| GET | /api/pedidos | Lista la totalidad de pedidos registrados |

---

## Evidencias de Funcionamiento

Se han documentado las pruebas mediante capturas de pantalla ubicadas en el directorio /capturas. Estas incluyen validaciones de creación, consultas por ID, listados generales y persistencia de datos.

---

### 1. Creación de Pedido
![](img/01-post-crear-pedido.png)

---

### 2. Búsqueda por ID
![](img/02-get-pedido-por-id.png)

---

### 3. Listado General
![](img/03-get-listado-pedidos.png)

---

### 4. Validación de Datos
![](img/04-validacion-request.png)

---

### 5. Estado de Persistencia
![](img/05-evidencia-persistencia.png)

---
