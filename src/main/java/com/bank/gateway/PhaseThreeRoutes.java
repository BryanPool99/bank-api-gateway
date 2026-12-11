package com.bank.gateway;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PhaseThreeRoutes {

	@Bean
	public RouteLocator phaseThreeRouteLocator(RouteLocatorBuilder builder) {
		return builder.routes()
				.route("auth-service", route -> route.path("/auth/**")
						.filters(filters -> filters.rewritePath(
								"^/auth/(?<segment>.*)$", "/api/v1/auth/${segment}"))
						.uri("lb://auth-service"))
				.route("auth-users", route -> route.path("/users", "/users/**")
						.filters(filters -> filters.rewritePath(
								"^/users(?<segment>/.*)?$", "/api/v1/users${segment}"))
						.uri("lb://auth-service"))
				.route("auth-role-catalog", route -> route.path("/catalogs/roles")
						.filters(filters -> filters.rewritePath(
								"^/catalogs/roles$", "/api/v1/catalogs/roles"))
						.uri("lb://auth-service"))
				.route("debit-card-service", route -> route.path("/debit-cards", "/debit-cards/**")
						.filters(filters -> filters.rewritePath(
								"^/debit-cards(?<segment>/.*)?$", "/api/v1/debit-cards${segment}"))
						.uri("lb://debit-card-service"))
				.route("debit-card-status-catalog", route -> route.path("/catalogs/debit-card-statuses")
						.filters(filters -> filters.rewritePath(
								"^/catalogs/debit-card-statuses$",
								"/api/v1/catalogs/statuses"))
						.uri("lb://debit-card-service"))
				.route("yanki-wallet-registration", route -> route.path("/yanki")
						.filters(filters -> filters.rewritePath(
								"^/yanki$", "/api/v1/wallets"))
						.uri("lb://yanki-service"))
				.route("yanki-service", route -> route.path("/yanki/**")
						.filters(filters -> filters.rewritePath(
								"^/yanki(?<segment>/.*)?$", "/api/v1${segment}"))
						.uri("lb://yanki-service"))
				.route("yanki-document-catalog", route -> route.path("/catalogs/yanki-document-types")
						.filters(filters -> filters.rewritePath(
								"^/catalogs/yanki-document-types$",
								"/api/v1/catalogs/document-types"))
						.uri("lb://yanki-service"))
				.build();
	}
}
