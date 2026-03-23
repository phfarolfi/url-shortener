package com.pdr.urlshortener.service;

import org.springframework.stereotype.Component;

import java.security.SecureRandom;

/**
 * Implementação concreta de CodeGenerator usando NanoID.
 * SRP  — única responsabilidade: gerar códigos curtos únicos.
 * LSP  — substituível por qualquer outra implementação de CodeGenerator
 *         (UUID truncado, Base62, etc.) sem quebrar o service.
 */
@Component
public class NanoIdICodeGenerator implements ICodeGenerator {
    private static final String ALPHABET = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final int CODE_LENGTH = 8;
    private static final SecureRandom RANDOM = new SecureRandom();

    @Override
    public String generate() {
        var sb = new StringBuilder(CODE_LENGTH);
        for (int i = 0; i < CODE_LENGTH; i++) {
            sb.append(ALPHABET.charAt(RANDOM.nextInt(ALPHABET.length())));
        }
        return sb.toString();
    }
}
