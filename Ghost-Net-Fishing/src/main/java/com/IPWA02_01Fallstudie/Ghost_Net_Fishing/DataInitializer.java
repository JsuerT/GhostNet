package com.IPWA02_01Fallstudie.Ghost_Net_Fishing;

import com.IPWA02_01Fallstudie.Ghost_Net_Fishing.model.GhostNet;
import com.IPWA02_01Fallstudie.Ghost_Net_Fishing.model.GhostNetStatus;
import com.IPWA02_01Fallstudie.Ghost_Net_Fishing.repository.GhostNetRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(GhostNetRepository repository) {
        return args -> {
            System.out.println("--- Starte Datenbank-Initialisierung ---");
        };
    }
}
