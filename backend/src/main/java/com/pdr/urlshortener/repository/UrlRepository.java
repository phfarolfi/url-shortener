package com.pdr.urlshortener.repository;

import com.pdr.urlshortener.domain.ShortenedUrl;

import java.util.Optional;

/**
 * Porta secundária — persistência.
 * DIP: o service depende desta abstração; a implementação concreta (JPA) fica na camada de infra.
 */
public interface UrlRepository {
    void save(ShortenedUrl shortenedUrl);

    Optional<ShortenedUrl> findByCode(String code);
}
