package com.bank.gateway.security;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * JWT verification settings for the gateway.
 *
 * @param issuer expected token issuer
 * @param secret Base64 HMAC-SHA256 signing secret
 */
@ConfigurationProperties(prefix = "bank.security.jwt")
public record JwtProperties(String issuer, String secret) {
}
