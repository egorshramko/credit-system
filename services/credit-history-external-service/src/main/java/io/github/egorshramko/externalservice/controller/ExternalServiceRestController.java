package io.github.egorshramko.externalservice.controller;

import io.github.egorshramko.externalservice.dto.CreditHistoryDto;
import io.github.egorshramko.externalservice.facade.CreditHistoryFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/history")
public class ExternalServiceRestController {

    @Autowired
    private CreditHistoryFacade historyFacade;

    @GetMapping
    public CreditHistoryDto getCreditHistory(@RequestParam("tin") String tin) {
        return historyFacade.getCreditHistory(tin);
    }

}
