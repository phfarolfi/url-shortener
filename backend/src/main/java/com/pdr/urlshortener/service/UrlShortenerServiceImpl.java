package com.pdr.urlshortener.service;

import com.pdr.urlshortener.domain.ShortenedUrl;
import com.pdr.urlshortener.dto.ShortenedUrlDto;
import com.pdr.urlshortener.exception.UrlNotFoundException;
import com.pdr.urlshortener.repository.UrlRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementação principal do caso de uso de encurtamento.
 * SRP  — orquestra o fluxo, não executa nenhuma das sub-tarefas diretamente.
 * DIP  — depende apenas das interfaces (CodeGenerator, UrlValidator, UrlRepository, EventNotifier).
 * OCP  — adicionar cache, auditoria ou novo canal de notificação não exige alteração aqui.
 */
@Service
@RequiredArgsConstructor
public class UrlShortenerServiceImpl implements IUrlShortenerService {
    private final IUrlValidator validator;
    private final ICodeGenerator ICodeGenerator;
    private final UrlRepository urlRepository;

    @Value("${app.base-url}")
    private String baseUrl;

    @Override
    @Transactional
    public ShortenedUrlDto shorten(String originalUrl) {
        validator.validate(originalUrl);

        var code = ICodeGenerator.generate();
        var entity = ShortenedUrl.of(code, originalUrl);

        urlRepository.save(entity);

        var shortUrl = baseUrl + '/' + code;

        return new ShortenedUrlDto(shortUrl, originalUrl);
    }

    @Override
    @Transactional(readOnly = true)
    public String resolve(String code) {
        return urlRepository.findByCode(code)
                .map(ShortenedUrl::getOriginalUrl)
                .orElseThrow(() -> new UrlNotFoundException(code));
    }
}
