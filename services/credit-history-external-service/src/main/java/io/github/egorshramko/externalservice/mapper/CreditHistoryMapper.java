package io.github.egorshramko.externalservice.mapper;

import io.github.egorshramko.externalservice.dto.CreditHistoryDto;
import io.github.egorshramko.externalservice.entity.CreditHistory;
import io.github.egorshramko.externalservice.entity.enums.CreditHistoryQuality;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface CreditHistoryMapper {

    @Mapping(target = "quality", source = "entity", qualifiedByName = "qualityMapping")
    CreditHistoryDto toDto(CreditHistory entity);

    CreditHistory toEntity(CreditHistoryDto dto);

    @Named("qualityMapping")
    default String quality(CreditHistory entity) {
        final int SCORE = entity.getScore();
        if (SCORE >= 0 && SCORE < 333) {
            return CreditHistoryQuality.BAD.name();
        }
        else if (SCORE >= 333 && SCORE < 667) {
            return CreditHistoryQuality.NORMAL.name();
        }
        else {
            return CreditHistoryQuality.GOOD.name();
        }
    }
}
