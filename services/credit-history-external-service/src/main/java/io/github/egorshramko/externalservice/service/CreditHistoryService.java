package io.github.egorshramko.externalservice.service;

import io.github.egorshramko.externalservice.entity.CreditHistory;

public interface CreditHistoryService {
    CreditHistory getCreditHistoryByTin(String tin);
}
