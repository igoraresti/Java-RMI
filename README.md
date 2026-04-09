# Trivial RMI

Este proyecto es un juego de Trivial simple basado en Java RMI (Remote Method Invocation).

## Estructura del Proyecto

- `src/main/java`: Contiene el código fuente del servidor, el cliente y las interfaces.
- `src/test/java`: Contiene las pruebas unitarias.
- `Trivial.txt`: Archivo de texto que contiene las preguntas y respuestas del juego.

## Requisitos

- Java 21 o superior
- Maven 3.9+

## Compilación

Para compilar el proyecto y ejecutar las pruebas, utiliza:

```bash
mvn clean install
```

## Ejecución

### 1. Iniciar el Registro RMI y el Servidor

El servidor crea su propio registro en el puerto 1024 (según el código actual).

```bash
mvn exec:java -Dexec.mainClass="RMI.Servidor" -Dexec.args="1024"
```

### 2. Iniciar el Cliente

```bash
mvn exec:java -Dexec.mainClass="RMI.Cliente" -Dexec.args="localhost 1024"
```

## Pruebas y Cobertura

Para ejecutar las pruebas y generar el informe de cobertura de JaCoCo:

```bash
mvn test
```

El informe se generará en `target/site/jacoco/index.html`.
