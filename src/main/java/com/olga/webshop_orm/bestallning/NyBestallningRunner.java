package com.olga.webshop_orm.bestallning;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class NyBestallningRunner implements CommandLineRunner {

    private static final String FUNKTION_ARGUMENT = "--funktion=";
    private static final String NY_BESTALLNING = "ny-bestallning";
    private static final String KUND_ID = "--kund-id=";
    private static final String PRODUKT_1_ID = "--produkt-1-id=";
    private static final String PRODUKT_1_ANTAL = "--produkt-1-antal=";
    private static final String PRODUKT_2_ID = "--produkt-2-id=";
    private static final String PRODUKT_2_ANTAL = "--produkt-2-antal=";

    private final NyBestallningService nyBestallningService;

    public NyBestallningRunner(NyBestallningService nyBestallningService) {
        this.nyBestallningService = nyBestallningService;
    }

    @Override
    public void run(String... args) {
        String funktion = lasArgument(args, FUNKTION_ARGUMENT);
        if (!NY_BESTALLNING.equals(funktion)) {
            return;
        }

        try {
            Integer kundId = lasPositivtHeltal(args, KUND_ID);
            NyBestallningsradDto forstaRad = new NyBestallningsradDto(
                    lasPositivtHeltal(args, PRODUKT_1_ID),
                    lasPositivtHeltal(args, PRODUKT_1_ANTAL)
            );
            NyBestallningsradDto andraRad = new NyBestallningsradDto(
                    lasPositivtHeltal(args, PRODUKT_2_ID),
                    lasPositivtHeltal(args, PRODUKT_2_ANTAL)
            );

            Integer bestallningId = nyBestallningService.skapaBestallning(
                    kundId,
                    List.of(forstaRad, andraRad)
            );

            skrivResultat(bestallningId, kundId, forstaRad, andraRad);
        } catch (IllegalArgumentException | IllegalStateException exception) {
            System.out.println("Beställningen skapades inte: " + exception.getMessage());
        }
    }

    private Integer lasPositivtHeltal(String[] args, String prefix) {
        String varde = lasArgument(args, prefix);
        if (varde == null) {
            throw new IllegalArgumentException(
                    "Argument saknas: " + prefix + "<värde>"
            );
        }

        try {
            int tal = Integer.parseInt(varde);
            if (tal <= 0) {
                throw new IllegalArgumentException(
                        prefix + " måste vara ett positivt heltal."
                );
            }
            return tal;
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(
                    prefix + " måste vara ett positivt heltal."
            );
        }
    }

    private String lasArgument(String[] args, String prefix) {
        return Arrays.stream(args)
                .filter(arg -> arg.startsWith(prefix))
                .map(arg -> arg.substring(prefix.length()))
                .findFirst()
                .orElse(null);
    }

    private void skrivResultat(
            Integer bestallningId,
            Integer kundId,
            NyBestallningsradDto forstaRad,
            NyBestallningsradDto andraRad
    ) {
        System.out.println("Ny beställning skapades.");
        System.out.printf("Beställning-id: %d | Kund-id: %d%n", bestallningId, kundId);
        System.out.printf(
                "Produkt %d | Antal: %d%n",
                forstaRad.produktId(),
                forstaRad.antal()
        );
        System.out.printf(
                "Produkt %d | Antal: %d%n",
                andraRad.produktId(),
                andraRad.antal()
        );
    }
}
