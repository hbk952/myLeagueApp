package com.example.football.schedular;

import com.example.football.model.Standing;
import com.example.football.repository.StandingRepository;
import com.example.football.service.FootballService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class StandingSchedular {

    @Autowired
    private StandingRepository repo;

    @Autowired
    private FootballService service;

    @Scheduled(fixedRate = 3600000) // Every hour
    public void refreshAll() {
        System.out.println("🔁 Refreshing standings from API...");

        for (Standing entity : repo.findAll()) {
            try {
                service.getTeamStanding(entity.getTeam().getLeague().getCountry().getCountryName(), entity.getTeam().getLeague().getLeagueName(), entity.getTeam().getTeamName());
            } catch (Exception e) {
                System.err.println("Failed to refresh: " + entity.getTeam());
            }
        }
    }
}
