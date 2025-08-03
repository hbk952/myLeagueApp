package com.example.football.service;
import com.example.football.cache.FootballCache;
import com.example.football.model.Country;
import com.example.football.model.League;
import com.example.football.model.Standing;
import com.example.football.model.Team;
import com.example.football.repository.CountryRepository;
import com.example.football.repository.LeagueRepository;
import com.example.football.repository.StandingRepository;
import com.example.football.repository.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONArray;
//import org.springframework.boot.configurationprocessor.json.JSONArray;
//import org.springframework.boot.configurationprocessor.json.JSONException;
//import org.springframework.boot.configurationprocessor.json.JSONObject;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
@Component
public class FootballService {

    @Value("${api.football.base-url}")
    private String baseUrl;

    @Value("${api.football.key}")
    private String apiKey;

    @Autowired
    private CountryRepository countryRepo;

    @Autowired
    private LeagueRepository leagueRepo;

    @Autowired
    private TeamRepository teamRepo;

    @Autowired
    private StandingRepository standingRepo;

    @Autowired
    private RestClient restClient;

    @Autowired
    private FootballCache cache;

    public List<Country> getCountries() throws JSONException {
        System.out.println("inside getCountires()");
        List<Country> countriesList = new ArrayList<>();
        JSONArray countriesArray = new JSONArray(call("?action=get_countries"));
        for (int i = 0; i < countriesArray.length(); i++) {
            JSONObject obj = countriesArray.getJSONObject(i);
            Country c = new Country();
            c.setCountryId(Integer.parseInt(obj.getString("country_id")));
            c.setCountryName(obj.getString("country_name"));
            c.setCountryLogo(obj.getString("country_logo"));
            if(countryRepo.findById(c.getCountryId()).isEmpty()){
                countryRepo.save(c);
            }
            countriesList.add(i,c);
        }
        return countriesList;
    }

    public Standing getTeamStanding(String countryName, String leagueName, String teamName) {
        String cacheKey = countryName + "-" + leagueName + "-" + teamName;

        try {
            //.getCountry
            Country country = countryRepo.findByCountryNameIgnoreCase(countryName)
                    .orElseGet(() -> {
                        JSONArray countries = new JSONArray(call("?action=get_countries"));
                        JSONObject countryObj = findByName(countries, "country_name", countryName);
                        Country c = new Country();
                        try {
                            c.setCountryId(Integer.parseInt(countryObj.getString("country_id")));
                        } catch (JSONException e) {
                            throw new RuntimeException(e);
                        }
                        try {
                            c.setCountryName(countryObj.getString("country_name"));
                        } catch (JSONException e) {
                            throw new RuntimeException(e);
                        }
                        try {
                            c.setCountryLogo(countryObj.getString("country_logo"));
                        } catch (JSONException e) {
                            throw new RuntimeException(e);
                        }
                        return countryRepo.save(c);
                    });

            // 2. Get leagues
            League league = leagueRepo.findByLeagueNameIgnoreCaseAndCountry(leagueName,country)
                    .orElseGet(() -> {
                        JSONArray leagues = new JSONArray(call("?action=get_leagues&country_id=" + country.getCountryId()));
                        JSONObject leagueObj = findByName(leagues, "league_name", leagueName);
                        League l = new League();
                        try {
                            l.setLeagueId(Integer.parseInt(leagueObj.getString("league_id")));
                        } catch (JSONException e) {
                            throw new RuntimeException(e);
                        }
                        try {
                            l.setLeagueName(leagueObj.getString("league_name"));
                        } catch (JSONException e) {
                            throw new RuntimeException(e);
                        }
                        try {
                            l.setLeagueSeason(leagueObj.getString("league_season"));
                        } catch (JSONException e) {
                            throw new RuntimeException(e);
                        }
                        try {
                            l.setLeagueLogo(leagueObj.getString("league_logo"));
                        } catch (JSONException e) {
                            throw new RuntimeException(e);
                        }

                        l.setCountry(country);
                        return leagueRepo.save(l);
                    });

            // 3. Get standings
            JSONArray standings = new JSONArray(call("?action=get_standings&league_id=" + league.getLeagueId()));
            JSONObject teamObj = findByName(standings, "team_name", teamName);

            int teamId = Integer.parseInt(teamObj.getString("team_id").toLowerCase());
            Team team = teamRepo.findById(teamId)
                    .orElseGet(() -> {
                        Team t = new Team();
                        t.setTeamId(teamId);
                        try {
                            t.setTeamName(teamObj.getString("team_name"));
                        } catch (JSONException e) {
                            throw new RuntimeException(e);
                        }
                        try {
                            t.setTeamBadge(teamObj.getString("team_badge"));
                        } catch (JSONException e) {
                            throw new RuntimeException(e);
                        }
                        t.setLeague(league);
                        return teamRepo.save(t);
                    });

            Standing standing = new Standing();
            standing.setId(cacheKey);
            standing.setTeam(team);
            standing.setOverallLeaguePosition(Integer.parseInt(teamObj.getString("overall_league_position")));
            standing.setOverallLeaguePlayed(Integer.parseInt(teamObj.getString("overall_league_payed")));
            standing.setOverallLeagueWin(Integer.parseInt(teamObj.getString("overall_league_W")));
            standing.setOverallLeagueDraw(Integer.parseInt(teamObj.getString("overall_league_D")));
            standing.setOverallLeagueLose(Integer.parseInt(teamObj.getString("overall_league_L")));
            standing.setOverallLeagueGoals(Integer.parseInt(teamObj.getString("overall_league_GF")));
            standing.setOverallLeaguePoints(Integer.parseInt(teamObj.getString("overall_league_PTS")));

            cache.put(cacheKey, standing);
            return standingRepo.save(standing);

        } catch (Exception e) {
            if (cache.contains(cacheKey)) {
                System.out.println("API failed. Using cached data.");
                return cache.get(cacheKey);
            } else {
                throw new RuntimeException("API call failed and no cached data available.", e);
            }
        }
    }

    private String call(String query) {
        return restClient.get()
                .uri(baseUrl + query + "&APIkey=" + apiKey)
                .retrieve()
                .body(String.class);
    }

    private JSONObject findByName(JSONArray array, String field, String name) throws JSONException {
        for (int i = 0; i < array.length(); i++) {
            JSONObject obj = array.getJSONObject(i);
            if (obj.getString(field).equalsIgnoreCase(name)) {
                return obj;
            }
        }
        throw new RuntimeException("No match found for " + name);
    }
}
