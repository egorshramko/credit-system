package io.github.egorshramko.externalservice.utils.impl;

import io.github.egorshramko.externalservice.utils.CreditHistoryGenerator;
import org.springframework.stereotype.Component;

import java.util.Random;

/*
* Класс-заглушка некой логики формирования отчета о кредитной истории
* */
@Component
public class CreditHistoryGeneratorImpl implements CreditHistoryGenerator {

    @Override
    public int generateScore() {
        Random random = new Random();
        return random.nextInt(1001);
    }

}
