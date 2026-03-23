package com.pdr.urlshortener.repository;

import com.pdr.urlshortener.domain.ShortenedUrl;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Interface do Spring Data — geração automática da implementação de CRUD.
 * Mantida no pacote de infra para não vazar detalhes de JPA para o domínio.
 */
public interface ShortenedUrlJpaRepository extends JpaRepository<ShortenedUrl, String> {
    Optional<ShortenedUrl> findByCode(String code);
}
