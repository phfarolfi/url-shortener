package com.pdr.urlshortener.service;

import com.pdr.urlshortener.exception.UrlInvalidException;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.Set;

/**
 * Valida se a URL tem formato correto e protocolo permitido.
 * SRP  — apenas validação; não salva, não gera código.
 * OCP  — para restringir domínios ou adicionar regras, estenda via composição,
 *         não modifique esta classe.
 */
@Component
public class UrlValidatorImpl implements IUrlValidator {
    private static final Set<String> ALLOWED_SCHEMES = Set.of("http", "https");

    @Override
    public void validate(String url) {
        if (url == null || url.isBlank()) {
            throw new UrlInvalidException("URL cannot be empty.");
        }

        try {
            var uri = new URI(url);

            if (!ALLOWED_SCHEMES.contains(uri.getScheme())) {
                throw new UrlInvalidException("Protocol not allowed: " + uri.getScheme());
            }
            if (uri.getHost() == null || uri.getHost().isBlank()) {
                throw new UrlInvalidException("URL must have a valid host.");
            }
        } catch (URISyntaxException e) {
            throw new UrlInvalidException("Invalid URL format: " + url);
        }
    }
}