package com.example.football.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "standings")
public class Standing {

    @Id
    private String id; // key like: countryId-leagueId-teamId

    @OneToOne
    private Team team;

    int overallLeaguePosition;
    int overallLeaguePlayed;
    int overallLeagueWin;
    int overallLeagueDraw;
    int overallLeagueLose;
    int overallLeagueGoals;
    int overallLeaguePoints;

//    int homeLeaguePosition;
//    int homeLeaguePlayed;
//    int homeLeagueWin;
//    int homeLeagueDraw;
//    int homeLeagueLose;
//    int homeLeagueGoals;
//    int homeLeaguePoints;
//
//    int awayLeaguePosition;
//    int awayLeaguePlayed;
//    int awayLeagueWin;
//    int awayLeagueDraw;
//    int awayLeagueLose;
//    int awayLeagueGoals;
//    int awayLeaguePoints;
}
