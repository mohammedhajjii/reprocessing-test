package com.wearebeebay.producersimulator.dtos;

import java.time.LocalDateTime;

public record RandomValue(
        String id,
        LocalDateTime createdAt,
        float value
)
{ }
