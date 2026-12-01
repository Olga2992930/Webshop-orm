package com.olga.webshop_orm.bestallning;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class MinaBestallningarRunner implements CommandLineRunner {

    private static final String KUND_ID_ARGUMENT = "--kund-id=";

    private final BestallningService bestallningService;

    public MinaBestallningarRunner(BestallningService bestallningService) {
        this.bestallningService = bestallningService;
    }

    @Override
    public void run(String... args) {
        Integer kundId = lasKundId(args);
        if (kundId == null) {
            return;
        }

        List<MinaBestallningDto> bestallningar =
                bestallningService.hamtaMinaBestallningar(kundId);

        if (bestallningar.isEmpty()) {
            System.out.printf("Inga beställningar hittades för kund %d.%n", kundId);
            return;
        }

        System.out.printf("Mina beställningar för kund %d:%n", kundId);
        for (MinaBestallningDto bestallning : bestallningar) {
            System.out.printf(
                    "Beställning %d | Beställd: %s | Status: %s | Totalt: %s kr%n",
                    bestallning.bestallningId(),
                    bestallning.bestalld(),
                    bestallning.status(),
                    bestallning.totalbelopp().toPlainString()
            );
        }
    }

    private Integer lasKundId(String[] args) {
        String argument = Arrays.stream(args)
                .filter(arg -> arg.startsWith(KUND_ID_ARGUMENT))
                .findFirst()
                .orElse(null);

        if (argument == null) {
            System.out.println("Ange kund-id som programargument, till exempel: --kund-id=1");
            return null;
        }

        try {
            int kundId = Integer.parseInt(argument.substring(KUND_ID_ARGUMENT.length()));
            if (kundId <= 0) {
                System.out.println("Kund-id måste vara ett positivt heltal.");
                return null;
            }
            return kundId;
        } catch (NumberFormatException exception) {
            System.out.println("Kund-id måste vara ett positivt heltal.");
            return null;
        }
    }
}
