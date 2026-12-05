package com.start.startup;

import com.start.service.NarudzbinaServiceImpl;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StatusPrinter {

    private final NarudzbinaServiceImpl narudzbinaService;

    @PostConstruct
    public void startPrintingThread() {
        Thread thread = new Thread(() -> {
            try {
                Thread.sleep(5000);
                System.out.println("----------- Statusi narudzbina -----------");

                narudzbinaService.getAllNarudzbine()
                        .forEach(narudzbina -> {
                            System.out.println("ID narudzbine: " + narudzbina.getId() +
                                    " | Status: " + narudzbina.getStatus());
                        });

                System.out.println("------------------------------------------");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        thread.start();
    }
}
