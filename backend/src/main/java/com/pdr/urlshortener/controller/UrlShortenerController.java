package com.pdr.urlshortener.controller;

import com.pdr.urlshortener.dto.ShortenedUrlDto;
import com.pdr.urlshortener.service.IUrlShortenerService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Camada HTTP — recebe requisições e delega ao serviço.
 * SRP  — apenas tradução HTTP ↔ service; nenhuma regra de negócio aqui.
 * DIP  — depende de UrlShortenerService (interface), não da implementação concreta.
 */
@RestController
@RequiredArgsConstructor
public class UrlShortenerController {
    private final IUrlShortenerService service;

    @PostMapping("/api/shorten")
    public ResponseEntity<ShortenedUrlDto> shorten(@Valid @RequestBody ShortenRequest request) {
        var response = service.shorten(request.url());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{code}")
    public ResponseEntity<Void> redirect(@PathVariable String code) {
        var originalUrl = service.resolve(code);

        return ResponseEntity
                .status(HttpStatus.MOVED_PERMANENTLY)
                .header(HttpHeaders.LOCATION, originalUrl)
                .build();
    }

    public record ShortenRequest(@NotBlank(message = "Field 'url' is required.") String url) {}
}