package com.example.football.controller;

import com.example.football.model.Country;
import com.example.football.model.Standing;
import com.example.football.service.FootballService;
import org.springframework.beans.factory.annotation.Autowired;
import org.json.JSONException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/v1")
public class FootballController {

    @Autowired
    private FootballService service;

    @GetMapping("/getCountry")
    public ResponseEntity<?> getCountry() {

        List<Country> countries = null;
        try {
            countries = service.getCountries();
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
        if(countries.isEmpty()) {
            return new ResponseEntity<String>("Countries not found", HttpStatus.BAD_REQUEST);
        }
        else {
            return new ResponseEntity<List<Country>>(countries,HttpStatus.FOUND);
        }
    }

    @GetMapping("/getStandings")
    public ResponseEntity<?> getStanding(@RequestParam("country") String country,
                                @RequestParam("league") String league,
                                @RequestParam("team") String team) {
        Standing s = service.getTeamStanding(country, league, team);
        if(s == null) {
            System.out.println("Standing object is null");
            return new ResponseEntity<String>("Not found",HttpStatus.BAD_REQUEST);


        }
        else {
            System.out.println("Standing object is not null");
            System.out.println(s);
            return new ResponseEntity<Standing>(s,HttpStatus.FOUND);
        }
    }

}
