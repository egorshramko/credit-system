package io.github.egorshramko.externalservice.dto;

public record CreditHistoryDto(
        String tin,
        Integer score,
        String quality
) {
}
