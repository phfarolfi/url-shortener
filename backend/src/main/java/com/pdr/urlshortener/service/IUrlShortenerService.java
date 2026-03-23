package com.pdr.urlshortener.service;

import com.pdr.urlshortener.dto.ShortenedUrlDto;

public interface IUrlShortenerService {
    ShortenedUrlDto shorten(String originalUrl);

    String resolve(String code);
}
