# Bank API Gateway

Standalone Spring Cloud Gateway using Eureka discovery. Run with `mvn spring-boot:run` or build with `mvn clean verify`.

The gateway listens on port `8080` by default (`API_GATEWAY_PORT`) and uses Eureka at `http://localhost:8761/eureka/` (`EUREKA_SERVER_URL`). Discovery locator routes are enabled: a registered service can be reached at `/{service-id}/**`; for example, `/customer-service/api/v1/...` is routed to `customer-service` with the service-id prefix removed.

## Phase 3 routes

The following stable aliases route through Eureka and preserve the existing service API paths:

| Gateway path | Eureka service | Forwarded path |
|---|---|---|
| `/auth/**` | `auth-service` | `/api/v1/auth/**` |
| `/users/**` | `auth-service` | `/api/v1/users/**` |
| `/catalogs/roles` | `auth-service` | `/api/v1/catalogs/roles` |
| `/debit-cards/**` | `debit-card-service` | `/api/v1/debit-cards/**` |
| `/catalogs/debit-card-statuses` | `debit-card-service` | `/api/v1/catalogs/statuses` |
| `/yanki/**` | `yanki-service` | `/api/v1/wallets/**` |
| `/catalogs/yanki-document-types` | `yanki-service` | `/api/v1/catalogs/document-types` |

For example, login is available at `POST http://localhost:8080/auth/login`; Yanki wallet registration is `POST http://localhost:8080/yanki`.

The gateway forwards the `Authorization: Bearer <JWT>` header. Each service continues validating JWTs itself, keeping authorization checks at the service boundary. The login endpoint remains public according to `auth-service` security configuration.

The services must register with Eureka using IDs `customer-service`, `account-service`, `credit-service`, `transaction-service`, `auth-service`, `debit-card-service` and `yanki-service`.
