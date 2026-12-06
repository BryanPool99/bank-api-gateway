# Bank API Gateway

Standalone Spring Cloud Gateway using Eureka discovery. Run with `mvn spring-boot:run` or build with `mvn clean verify`.

The gateway listens on port `8080` by default (`API_GATEWAY_PORT`) and uses Eureka at `http://localhost:8761/eureka/` (`EUREKA_SERVER_URL`). Discovery locator routes are enabled: a registered service can be reached at `/{service-id}/**`; for example, `/customer-service/api/v1/...` is routed to `customer-service` with the service-id prefix removed.

The business services must register with Eureka using their existing IDs (`customer-service`, `account-service`, `credit-service`, and `transaction-service`) for these routes to be available.
