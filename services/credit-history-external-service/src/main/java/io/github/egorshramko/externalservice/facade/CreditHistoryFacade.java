package io.github.egorshramko.externalservice.facade;

import io.github.egorshramko.externalservice.dto.CreditHistoryDto;

public interface CreditHistoryFacade {
    CreditHistoryDto getCreditHistory(String tin);
}
