package com.olga.webshop_orm.bestallning;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class BestallningService {

    private final BestallningRepository bestallningRepository;

    public BestallningService(BestallningRepository bestallningRepository) {
        this.bestallningRepository = bestallningRepository;
    }

    @Transactional(readOnly = true)
    public List<MinaBestallningDto> hamtaMinaBestallningar(Integer kundId) {
        return bestallningRepository.findByKundIdWithBestallningsrader(kundId)
                .stream()
                .map(this::skapaDto)
                .toList();
    }

    private MinaBestallningDto skapaDto(Bestallning bestallning) {
        BigDecimal totalbelopp = bestallning.getBestallningsrader()
                .stream()
                .map(rad -> rad.getStyckpris().multiply(BigDecimal.valueOf(rad.getAntal())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new MinaBestallningDto(
                bestallning.getBestallningId(),
                bestallning.getBestalld(),
                bestallning.getStatus(),
                totalbelopp
        );
    }
}
