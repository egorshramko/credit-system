package io.github.egorshramko.externalservice.service.impl;

import io.github.egorshramko.externalservice.entity.CreditHistory;
import io.github.egorshramko.externalservice.repository.CreditHistoryRepository;
import io.github.egorshramko.externalservice.service.CreditHistoryService;
import io.github.egorshramko.externalservice.utils.CreditHistoryGenerator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class CreditHistoryServiceImpl implements CreditHistoryService {

    @Autowired
    private CreditHistoryRepository historyRepository;

    @Autowired
    private CreditHistoryGenerator historyGenerator;

    @Override
    public CreditHistory getCreditHistoryByTin(String tin) {

        log.info("Start getCreditHistoryByTin method");

        //проверяем наличие кредитной истории в базе
        CreditHistory history = historyRepository.findByTin(tin)
                .orElse(CreditHistory.builder()
                        .tin(tin)
                        .score(historyGenerator.generateScore())
                        .build());

        //если история не была найдена в базе, то сохраняем кредитную историю
        if (history.getId() == null) {
            historyRepository.save(history);
        }

        log.info("Finish getCreditHistoryByTin method");
        log.info("Returned history object: {}", history);

        return history;
    }

}
