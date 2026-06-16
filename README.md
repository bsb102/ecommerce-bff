# BFF - Backend For Frontend

Capa intermediaria que expone una API unificada al frontend, delegando a los microservicios internos.

## Puerto: 8080

## Ejecucion
```bash
mvn clean install
mvn spring-boot:run
```

## Variables de configuracion (application.properties)
```
ms.productos.url=http://localhost:8081
ms.pedidos.url=http://localhost:8082
```

## Swagger UI
http://localhost:8080/swagger-ui.html
