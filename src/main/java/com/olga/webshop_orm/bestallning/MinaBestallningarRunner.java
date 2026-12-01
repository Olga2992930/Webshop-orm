package com.olga.webshop_orm.bestallning;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class MinaBestallningarRunner implements CommandLineRunner {

    private static final String FUNKTION_ARGUMENT = "--funktion=";
    private static final String MINA_BESTALLNINGAR = "mina-bestallningar";
    private static final String NY_BESTALLNING = "ny-bestallning";
    private static final String KUND_ID_ARGUMENT = "--kund-id=";

    private final BestallningService bestallningService;

    public MinaBestallningarRunner(BestallningService bestallningService) {
        this.bestallningService = bestallningService;
    }

    @Override
    public void run(String... args) {
        String funktion = lasArgument(args, FUNKTION_ARGUMENT);
        if (NY_BESTALLNING.equals(funktion)) {
            return;
        }
        if (funktion != null && !MINA_BESTALLNINGAR.equals(funktion)) {
            System.out.printf(
                    "Okänd funktion: %s. Använd %s eller %s.%n",
                    funktion,
                    MINA_BESTALLNINGAR,
                    NY_BESTALLNING
            );
            return;
        }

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
        String argument = lasArgument(args, KUND_ID_ARGUMENT);

        if (argument == null) {
            System.out.println(
                    "Ange kund-id som programargument, till exempel: "
                            + "--funktion=mina-bestallningar --kund-id=1"
            );
            return null;
        }

        try {
            int kundId = Integer.parseInt(argument);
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

    private String lasArgument(String[] args, String prefix) {
        return Arrays.stream(args)
                .filter(arg -> arg.startsWith(prefix))
                .map(arg -> arg.substring(prefix.length()))
                .findFirst()
                .orElse(null);
    }
}
