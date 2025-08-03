package com.example.football.repository;

import com.example.football.model.Country;
import com.example.football.model.League;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LeagueRepository extends JpaRepository<League, Integer> {
    Optional<League> findByLeagueNameIgnoreCaseAndCountry(String leagueName, Country country);
}
