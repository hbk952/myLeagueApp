package com.example.football.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class League {
    @Id
    int leagueId;

    String leagueName;
    String leagueLogo;
    String leagueSeason;

    @ManyToOne
    Country country;
}
