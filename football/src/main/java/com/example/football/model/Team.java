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
public class Team {
    @Id
    private int teamId; // Could be team_name or a custom ID
    private String teamName;
    private String teamBadge;

    @ManyToOne
    private League league;
}