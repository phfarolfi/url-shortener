package com.pdr.urlshortener.repository;

import com.pdr.urlshortener.domain.ShortenedUrl;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Adaptador que implementa a porta UrlRepository usando Spring Data JPA.
 * DIP — o service conhece apenas UrlRepository (interface do pacote service).
 *        Esta classe é um detalhe de infraestrutura; o core de negócio não depende de JPA.
 * SRP — única responsabilidade: traduzir chamadas do domínio para o banco de dados.
 */
@Repository
public class JpaUrlRepository implements UrlRepository {
    @Autowired
    ShortenedUrlJpaRepository jpa;

    @Override
    public void save(ShortenedUrl shortenedUrl) {
        jpa.save(shortenedUrl);
    }

    @Override
    public Optional<ShortenedUrl> findByCode(String code) {
        return jpa.findByCode(code);
    }
}
