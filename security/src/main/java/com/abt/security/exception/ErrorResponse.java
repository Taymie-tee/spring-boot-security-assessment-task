package com.abt.security.exception;

public record ErrorResponse(
        String code,
        String message
) {}