package com.olga.webshop_orm.bestallning;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record MinaBestallningDto(
        Integer bestallningId,
        OffsetDateTime bestalld,
        String status,
        BigDecimal totalbelopp
) {
}
