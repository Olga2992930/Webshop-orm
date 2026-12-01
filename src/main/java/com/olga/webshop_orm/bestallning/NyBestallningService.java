package com.olga.webshop_orm.bestallning;

import com.olga.webshop_orm.kund.Kund;
import com.olga.webshop_orm.kund.KundRepository;
import com.olga.webshop_orm.produkt.Produkt;
import com.olga.webshop_orm.produkt.ProduktRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class NyBestallningService {

    private final KundRepository kundRepository;
    private final BestallningRepository bestallningRepository;
    private final BestallningsradRepository bestallningsradRepository;
    private final ProduktRepository produktRepository;

    public NyBestallningService(
            KundRepository kundRepository,
            BestallningRepository bestallningRepository,
            BestallningsradRepository bestallningsradRepository,
            ProduktRepository produktRepository
    ) {
        this.kundRepository = kundRepository;
        this.bestallningRepository = bestallningRepository;
        this.bestallningsradRepository = bestallningsradRepository;
        this.produktRepository = produktRepository;
    }

    @Transactional
    public Integer skapaBestallning(
            Integer kundId,
            List<NyBestallningsradDto> rader
    ) {
        valideraIndata(kundId, rader);

        Kund kund = kundRepository.findById(kundId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Kund saknas: " + kundId
                ));

        List<NyBestallningsradDto> sorteradeRader = rader.stream()
                .sorted(Comparator.comparing(NyBestallningsradDto::produktId))
                .toList();

        Bestallning bestallning = bestallningRepository.saveAndFlush(
                new Bestallning(kund)
        );

        List<Bestallningsrad> bestallningsrader = new ArrayList<>();
        for (NyBestallningsradDto rad : sorteradeRader) {
            bestallningsrader.add(skapaBestallningsrad(bestallning, rad));
        }

        bestallningsradRepository.saveAll(bestallningsrader);
        return bestallning.getBestallningId();
    }

    private Bestallningsrad skapaBestallningsrad(
            Bestallning bestallning,
            NyBestallningsradDto rad
    ) {
        Produkt produkt = produktRepository.findById(rad.produktId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Produkt saknas: " + rad.produktId()
                ));

        int uppdateradeRader = produktRepository.minskaLagersaldo(
                rad.produktId(),
                rad.antal()
        );

        if (uppdateradeRader != 1) {
            throw new IllegalStateException(
                    "Otillräckligt lagersaldo för produkt " + rad.produktId()
            );
        }

        return new Bestallningsrad(
                bestallning,
                produkt,
                rad.antal(),
                produkt.getPris()
        );
    }

    private void valideraIndata(
            Integer kundId,
            List<NyBestallningsradDto> rader
    ) {
        if (kundId == null || kundId <= 0) {
            throw new IllegalArgumentException("Kund-id måste vara ett positivt heltal.");
        }

        if (rader == null || rader.size() != 2) {
            throw new IllegalArgumentException(
                    "Beställningen måste innehålla exakt två produkter."
            );
        }

        for (NyBestallningsradDto rad : rader) {
            if (rad == null || rad.produktId() == null || rad.produktId() <= 0) {
                throw new IllegalArgumentException(
                        "Produkt-id måste vara ett positivt heltal."
                );
            }
            if (rad.antal() == null || rad.antal() <= 0) {
                throw new IllegalArgumentException(
                        "Antal måste vara ett positivt heltal."
                );
            }
        }

        long antalProdukter = rader.stream()
                .map(NyBestallningsradDto::produktId)
                .distinct()
                .count();

        if (antalProdukter != 2) {
            throw new IllegalArgumentException(
                    "Beställningen måste innehålla två olika produkter."
            );
        }
    }
}
