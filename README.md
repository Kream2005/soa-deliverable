# SOA TP7 — E-commerce microservices

Spring Boot 4 / Spring Cloud microservices: **config-server**, **discovery-server (Eureka)**, **api-gateway**, **customer-service**, **inventory-service**, **order-service**.

Public entry point: `http://localhost:8080` (API Gateway).

## Requirements

- **IntelliJ IDEA** (Ultimate recommended for Spring Boot tooling)
- **JDK 21** (full JDK with `javac`, not a JRE-only install)
- Maven (bundled with IntelliJ is fine)
- Lombok plugin + **Enable annotation processing**  
  Settings → Build, Execution, Deployment → Compiler → Annotation Processors

## Open the project

1. **File → Open** → select this repository root (the folder that contains the parent `pom.xml`).
2. Trust / load as Maven project.
3. Maven tool window → **Reload All Maven Projects**.
4. Project Structure → Project SDK → **JDK 21**.

## Run order (important)

Start in this order. Wait until each app logs `Started ...Application`.

1. `ConfigServerApplication` (port **8888**)
2. `DiscoveryServerApplication` (port **8761**)
3. Then the four clients (any order among them):
   - `CustomerServiceApplication` (**8081**)
   - `InventoryServiceApplication` (**8082**)
   - `OrderServiceApplication` (**8083**)
   - `ApiGatewayApplication` (**8080**)

Optional: Run → Edit Configurations → **Compound**

- `infra` = config-server + discovery-server  
- `services` = customer + inventory + order + api-gateway  

Run `infra` first, wait ~20s, then `services`.

Check Eureka: [http://localhost:8761](http://localhost:8761) — wait until `CUSTOMER-SERVICE`, `INVENTORY-SERVICE`, `ORDER-SERVICE`, `API-GATEWAY` are **UP**.

## Configuration notes

- Ports and datasources come from **config-server** (`config-server/src/main/resources/configs/*.properties`).
- Each client only sets `spring.application.name` and  
  `spring.config.import=optional:configserver:http://localhost:8888`.
- Shared Eureka URL is in `configs/application.properties`.
- Databases are **H2 in-memory** (data is lost on restart). No external DB to install.
- If config-server is not up first, clients may fall back to port **8080** and conflict with the gateway.

## Test the app

- Postman: import `postman/ecommerce-demo.postman_collection.json` and run requests **01 → 08**.
- Or IntelliJ HTTP Client: open `requests.http`.

Base URL: `http://localhost:8080`

## Modules

| Module | Port | Role |
|---|---|---|
| config-server | 8888 | Central configuration |
| discovery-server | 8761 | Eureka registry |
| api-gateway | 8080 | Single entry / routing |
| customer-service | 8081 | Customers |
| inventory-service | 8082 | Stock & backorders |
| order-service | 8083 | Orders |
