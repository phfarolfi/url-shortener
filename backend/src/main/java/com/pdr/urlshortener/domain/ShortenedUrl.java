package com.pdr.urlshortener.domain;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "shortened_urls", indexes = {
        @Index(name = "idx_code", columnList = "code", unique = true)
})
@Getter
@NoArgsConstructor
public class ShortenedUrl {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false, unique = true, length = 16)
    private String code;

    @Column(nullable = false, length = 2048)
    private String originalUrl;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    public static ShortenedUrl of(String code, String originalUrl) {
        var url = new ShortenedUrl();

        url.code = code;
        url.originalUrl = originalUrl;
        url.createdAt = LocalDateTime.now();

        return url;
    }
}
