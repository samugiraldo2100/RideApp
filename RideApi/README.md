# RideApp

Simulador de flujo de viajes para el laboratorio de patrones de diseno en Java.

## Requisitos

- Java 21
- Maven 3.8+

## Ejecutar

```bash
mvn -q -DskipTests package
java -cp target/classes com.example.Main
```

## Flujo esperado

La consola muestra mensajes similares a:

- [RideApp] Solicitud recibida
- [Factory] Creando viaje premium
- [Builder] Configurando viaje
- [Mediator] Conductor asignado
- [Observer] Pasajero notificado
- [State] Estado actual: EnCamino

