# Spring Boot Kafka Producer

[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://openjdk.java.net/projects/jdk/17/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.12-green.svg)](https://spring.io/projects/spring-boot)
[![Apache Kafka](https://img.shields.io/badge/Apache%20Kafka-3.x-blue.svg)](https://kafka.apache.org/)
[![Maven](https://img.shields.io/badge/Maven-3.x-red.svg)](https://maven.apache.org/)

A robust Spring Boot application demonstrating Kafka producer implementation with best practices for message publishing and error handling.

## 🚀 Features

- **RESTful API**: HTTP endpoint for sending messages to Kafka topics
- **Spring Kafka Integration**: Leverages Spring Kafka for seamless producer configuration
- **Docker Support**: Ready-to-run with Docker Compose
- **Error Handling**: Comprehensive error handling and logging
- **Scalable Architecture**: Designed for high-throughput message publishing

## 🛠️ Technology Stack

- **Java 17**: Latest LTS version for optimal performance
- **Spring Boot 3.3.12**: Modern Spring framework with enhanced features
- **Spring Kafka**: Official Kafka integration for Spring applications
- **Apache Kafka**: Distributed streaming platform
- **Maven**: Dependency management and build tool
- **Docker**: Containerization for easy deployment

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6+
- Docker and Docker Compose
- Apache Kafka (provided via Docker Compose)

## 🚀 Quick Start

### 1. Clone the Repository
```bash
git clone <your-repository-url>
cd springboot-kafka-producer
```

### 2. Start Kafka Infrastructure
```bash
docker-compose up -d
```

This will start:
- Apache Kafka broker on port 9092
- Zookeeper on port 2181
- Kafdrop (Kafka UI) on port 19000

### 3. Run the Application
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 4. Send Messages
```bash
curl --location 'http://localhost:8080/api/v1/producer' \
--header 'Content-Type: application/json' \
--data '"Hello Kafka World!"'
```

## 📖 API Documentation

### Send Message
**POST** `/api/v1/producer`

Sends a message to the Kafka topic.

**Request Body:**
```json
"Your message here"
```

**Response:**
- **201 Created**: Message successfully sent to Kafka
- **500 Internal Server Error**: Error occurred during message publishing

**Example:**
```bash
curl --location 'http://localhost:8080/api/v1/producer' \
--header 'Content-Type: application/json' \
--data '"Hello from Kafka Producer!"'
```

## 🏗️ Project Structure

```
src/main/java/com/sendtrust/backend/
├── config/
│   ├── KafkaAdminConfig.java          # Kafka admin configuration
│   └── StringProducerFactoryConfig.java # Producer factory configuration
├── resources/
│   └── StringProducerResource.java    # REST controller
├── services/
│   └── StringProducerService.java     # Business logic for message publishing
└── StrProducerApplication.java        # Main application class
```

## ⚙️ Configuration

The application uses the following Kafka configuration:

- **Topic**: `str-topic`
- **Bootstrap Servers**: `localhost:9092`
- **Producer Properties**: Optimized for reliability and performance

## 🔧 Development

### Building the Application
```bash
mvn clean compile
```

### Running Tests
```bash
mvn test
```

### Creating JAR
```bash
mvn clean package
```

## 📊 Monitoring

Access Kafdrop UI at `http://localhost:19000` to:
- Monitor Kafka topics and partitions
- View message flow in real-time
- Inspect consumer groups
- Analyze message content

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

---

# Spring Boot Kafka Producer

[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://openjdk.java.net/projects/jdk/17/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.12-green.svg)](https://spring.io/projects/spring-boot)
[![Apache Kafka](https://img.shields.io/badge/Apache%20Kafka-3.x-blue.svg)](https://kafka.apache.org/)
[![Maven](https://img.shields.io/badge/Maven-3.x-red.svg)](https://maven.apache.org/)

Una aplicación robusta de Spring Boot que demuestra la implementación de un productor Kafka con las mejores prácticas para la publicación de mensajes y manejo de errores.

## 🚀 Características

- **API RESTful**: Endpoint HTTP para enviar mensajes a tópicos Kafka
- **Integración Spring Kafka**: Aprovecha Spring Kafka para configuración fluida del productor
- **Soporte Docker**: Listo para ejecutar con Docker Compose
- **Manejo de Errores**: Manejo integral de errores y logging
- **Arquitectura Escalable**: Diseñada para publicación de mensajes de alto rendimiento

## 🛠️ Stack Tecnológico

- **Java 17**: Última versión LTS para rendimiento óptimo
- **Spring Boot 3.3.12**: Framework Spring moderno con características mejoradas
- **Spring Kafka**: Integración oficial de Kafka para aplicaciones Spring
- **Apache Kafka**: Plataforma de streaming distribuida
- **Maven**: Gestión de dependencias y herramienta de construcción
- **Docker**: Containerización para despliegue fácil

## 📋 Prerrequisitos

- Java 17 o superior
- Maven 3.6+
- Docker y Docker Compose
- Apache Kafka (proporcionado vía Docker Compose)

## 🚀 Inicio Rápido

### 1. Clonar el Repositorio
```bash
git clone <url-de-tu-repositorio>
cd springboot-kafka-producer
```

### 2. Iniciar Infraestructura Kafka
```bash
docker-compose up -d
```

Esto iniciará:
- Broker Apache Kafka en puerto 9092
- Zookeeper en puerto 2181
- Kafdrop (UI de Kafka) en puerto 19000

### 3. Ejecutar la Aplicación
```bash
mvn spring-boot:run
```

La aplicación se iniciará en `http://localhost:8080`

### 4. Enviar Mensajes
```bash
curl --location 'http://localhost:8080/api/v1/producer' \
--header 'Content-Type: application/json' \
--data '"¡Hola Mundo Kafka!"'
```

## 📖 Documentación de la API

### Enviar Mensaje
**POST** `/api/v1/producer`

Envía un mensaje al tópico Kafka.

**Cuerpo de la Petición:**
```json
"Tu mensaje aquí"
```

**Respuesta:**
- **201 Created**: Mensaje enviado exitosamente a Kafka
- **500 Internal Server Error**: Error ocurrido durante la publicación del mensaje

**Ejemplo:**
```bash
curl --location 'http://localhost:8080/api/v1/producer' \
--header 'Content-Type: application/json' \
--data '"¡Hola desde el Productor Kafka!"'
```

## 🏗️ Estructura del Proyecto

```
src/main/java/com/sendtrust/backend/
├── config/
│   ├── KafkaAdminConfig.java          # Configuración admin de Kafka
│   └── StringProducerFactoryConfig.java # Configuración de fábrica del productor
├── resources/
│   └── StringProducerResource.java    # Controlador REST
├── services/
│   └── StringProducerService.java     # Lógica de negocio para publicación de mensajes
└── StrProducerApplication.java        # Clase principal de la aplicación
```

## ⚙️ Configuración

La aplicación utiliza la siguiente configuración de Kafka:

- **Tópico**: `str-topic`
- **Servidores Bootstrap**: `localhost:9092`
- **Propiedades del Productor**: Optimizadas para confiabilidad y rendimiento

## 🔧 Desarrollo

### Construir la Aplicación
```bash
mvn clean compile
```

### Ejecutar Pruebas
```bash
mvn test
```

### Crear JAR
```bash
mvn clean package
```

## 📊 Monitoreo

Accede a la UI de Kafdrop en `http://localhost:19000` para:
- Monitorear tópicos y particiones de Kafka
- Ver flujo de mensajes en tiempo real
- Inspeccionar grupos de consumidores
- Analizar contenido de mensajes

## 🤝 Contribuir

1. Haz fork del repositorio
2. Crea una rama de características (`git checkout -b feature/caracteristica-increible`)
3. Haz commit de tus cambios (`git commit -m 'Agregar característica increíble'`)
4. Haz push a la rama (`git push origin feature/caracteristica-increible`)
5. Abre un Pull Request

## 📄 Licencia

Este proyecto está licenciado bajo la Licencia MIT - ver el archivo [LICENSE](LICENSE) para más detalles.
