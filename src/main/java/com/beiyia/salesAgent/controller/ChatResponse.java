package com.beiyia.salesAgent.controller;

public record ChatResponse(
        String sessionId,
        String reply,
        long durationMs
) {}
