package io.github.egorshramko.externalservice.facade.impl;

import io.github.egorshramko.externalservice.dto.CreditHistoryDto;
import io.github.egorshramko.externalservice.entity.CreditHistory;
import io.github.egorshramko.externalservice.facade.CreditHistoryFacade;
import io.github.egorshramko.externalservice.mapper.CreditHistoryMapper;
import io.github.egorshramko.externalservice.service.CreditHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CreditHistoryFacadeImpl implements CreditHistoryFacade {

    @Autowired
    private CreditHistoryMapper mapper;

    @Autowired
    private CreditHistoryService historyService;

    @Override
    public CreditHistoryDto getCreditHistory(String tin) {
        CreditHistory history = historyService.getCreditHistoryByTin(tin);
        return mapper.toDto(history);
    }

}
