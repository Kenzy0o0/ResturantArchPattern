# Food Delivery Microservices

This project separates the original monolith into two independent Spring Boot services.

## Services

- **Restaurant service** (`8081`) owns menu data and menu-price changes.
- **Orders service** (`8082`) owns order data and calls the restaurant service to validate items and obtain prices.
- The services communicate over a simple REST call and keep separate in-memory data.

## API

Restaurant service:

- `GET /menu/price?item=pizza`
- `PUT /menu/{item}?price=150.0`

Orders service:

- `POST /orders?customer=Kenzy&item=pizza`

## Run

Run each service in its own terminal:

```powershell
.\mvnw.cmd -pl restaurant-service spring-boot:run
```

```powershell
.\mvnw.cmd -pl orders-service spring-boot:run
```
