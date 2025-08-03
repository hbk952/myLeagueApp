package com.example.football.repository;

import com.example.football.model.Country;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CountryRepository extends JpaRepository<Country, Integer> {
//    Optional<Country> findByNameIgnoreCase(String name);
    Optional<Country> findByCountryNameIgnoreCase(String countryName);
}
