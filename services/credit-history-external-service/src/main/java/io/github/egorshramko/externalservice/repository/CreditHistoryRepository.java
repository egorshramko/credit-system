package io.github.egorshramko.externalservice.repository;

import io.github.egorshramko.externalservice.entity.CreditHistory;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface CreditHistoryRepository extends CrudRepository<CreditHistory, Long> {
    Optional<CreditHistory> findByTin(String tin);
}
