package com.example.football.repository;

import com.example.football.model.Standing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StandingRepository extends JpaRepository<Standing, String> {
    //Optional<Standing> findByTeam_NameIgnoreCase(String teamName);
}
