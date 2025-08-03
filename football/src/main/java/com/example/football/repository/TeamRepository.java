package com.example.football.repository;

import com.example.football.model.League;
import com.example.football.model.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TeamRepository extends JpaRepository<Team, Integer> {
    Optional<Team> findByTeamNameIgnoreCaseAndLeague(
            String teamName, League league);
}
