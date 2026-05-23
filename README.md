# Sistema de Gestión de Pedidos
![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/spring-%236DB33F.svg?style=for-the-badge&logo=spring&logoColor=white)
![Apache Kafka](https://img.shields.io/badge/Apache%20Kafka-000?style=for-the-badge&logo=apachekafka)
![Docker](https://img.shields.io/badge/docker-%230db7ed.svg?style=for-the-badge&logo=docker&logoColor=white)

Este proyecto es una **Mini Arquitectura Empresarial** basada en microservicios utilizando Spring Boot, Spring Cloud (Eureka, API Gateway) y Apache Kafka para la comunicación asíncrona entre servicios.
## 🏗️ Arquitectura de Microservicios
El sistema está compuesto por los siguientes módulos:
*   **`eureka-server`**: Servidor de descubrimiento de servicios (Netflix Eureka). Todos los microservicios se registran aquí.
*   **`api-gateway`**: Puerta de enlace API (Spring Cloud Gateway) que enruta las peticiones externas a los microservicios correspondientes.
*   **`clientes-service`**: Microservicio encargado de la gestión de clientes.
*   **`productos-service`**: Microservicio encargado del catálogo y gestión de productos.
*   **`pedidos-service`**: Microservicio principal para la creación y gestión de pedidos.
*   **`notificaciones-service`**: Microservicio que consume eventos (vía Kafka) para enviar notificaciones (ej. cuando se crea un pedido).
Además, la infraestructura incluye:
*   **Apache Zookeeper & Kafka**: Para la mensajería asíncrona y la arquitectura orientada a eventos.
## 🚀 Requisitos Previos
*   [Java 17](https://jdk.java.net/17/)
*   [Maven](https://maven.apache.org/)
*   [Docker](https://www.docker.com/) y [Docker Compose](https://docs.docker.com/compose/)
## 🛠️ Cómo ejecutar el proyecto
### Usando Docker Compose (Recomendado)
La forma más sencilla de levantar toda la arquitectura (microservicios + Kafka + Zookeeper) es utilizando Docker Compose.
1.  Asegúrate de estar en la raíz del proyecto.
2.  Ejecuta el siguiente comando para construir las imágenes y levantar los contenedores:
```bash
docker-compose up -d --build
```
Esto levantará los siguientes servicios en sus respectivos puertos:
|
 Servicio 
|
 Puerto 
|
 Descripción 
|
|
:---
|
:---
|
:---
|
|
**
Zookeeper
**
|
`2181`
|
 Coordinador de Kafka 
|
|
**
Kafka
**
|
`9092`
|
 Broker de mensajería 
|
|
**
Eureka Server
**
|
`8761`
|
 Panel de control de Eureka: 
[
http://localhost:8761
](
http://localhost:8761
)
|
|
**
API Gateway
**
|
`8080`
|
 Punto de entrada principal para la API 
|
|
**
Clientes Service
**
|
`8081`
|
 API interna de clientes 
|
|
**
Productos Service
**
|
`8082`
|
 API interna de productos 
|
|
**
Pedidos Service
**
|
`8083`
|
 API interna de pedidos 
|
|
**
Notificaciones Service
**
|
`8084`
|
 API interna de notificaciones 
|
Para detener los servicios:
```bash
docker-compose down
```
### Ejecución Manual (Desarrollo local)
Si deseas ejecutar los servicios manualmente desde tu IDE o terminal:
1.  Primero, levanta **solo** Kafka y Zookeeper usando Docker:
    ```bash
    docker-compose up -d zookeeper kafka
    ```
2.  Construye el proyecto con Maven:
    ```bash
    mvn clean install
    ```
3.  Inicia los servicios en el siguiente orden:
    *   `eureka-server`
    *   `api-gateway`
    *   (El resto de los microservicios en cualquier orden: `clientes-service`, `productos-service`, `pedidos-service`, `notificaciones-service`)
## 📌 Notas
*   Toda comunicación desde el exterior debería pasar por el **API Gateway** (`http://localhost:8080`), el cual enrutará la petición al microservicio adecuado según la configuración de sus rutas.
*   El **Pedidos Service** y **Productos Service** (y potencialmente otros) se comunican asíncronamente con el **Notificaciones Service** a través de **Kafka**.
