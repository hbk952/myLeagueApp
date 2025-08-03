import React, { useEffect, useState } from 'react';

const SearchForm = ({ onSearch }) => {
  const [country, setCountry] = useState('');
  const [countryList, setCountryList] = useState([]);
  const [leagueList, setLeagueList] = useState([]);
  const [league, setLeague] = useState('');
  const [team, setTeam] = useState('');
  const [teamList, setTeamList] = useState([]);
  const [leagueId, setLeagueId] = useState('');

  const getCountryList = async () => {
    let url = `https://apiv3.apifootball.com/?action=get_countries&APIkey=9bb66184e0c8145384fd2cc0f7b914ada57b4e8fd2e4d6d586adcc27c257a978`;
    let response = await fetch(url);
    let data = await response.json();
   setCountryList(data.map(country => country.country_name));
  };
  useEffect(() => {
    getCountryList();
  }, []);

  const getLeagueList = async (selectedCountry) => {
    const url = `https://apiv3.apifootball.com/?action=get_leagues&APIkey=9bb66184e0c8145384fd2cc0f7b914ada57b4e8fd2e4d6d586adcc27c257a978`;
    const response = await fetch(url);
    const data = await response.json();
    // Store both league name and id
    const filteredLeagues = data
      .filter(league => league.country_name === selectedCountry)
      .map(league => ({
        name: league.league_name,
        id: league.league_id
      }));
    setLeagueList(filteredLeagues);
  };

  useEffect(() => {
    if (country) {
      getLeagueList(country);
    } else {
      setLeagueList([]);
      setLeagueId('');
    }
  }, [country]);

  // Update league selection to set leagueId
  const handleLeagueChange = (e) => {
    const selectedLeagueName = e.target.value;
    setLeague(selectedLeagueName);
    const selectedLeague = leagueList.find(l => l.name === selectedLeagueName);
    setLeagueId(selectedLeague ? selectedLeague.id : '');
  };

  useEffect(() => {
    if (leagueId) {
      getTeamList(leagueId);
    } else {
      setTeamList([]);
    }
  }, [leagueId]);

  const getTeamList = async (leagueId) => {
    const url = `https://apiv3.apifootball.com/?action=get_teams&league_id=${leagueId}&APIkey=9bb66184e0c8145384fd2cc0f7b914ada57b4e8fd2e4d6d586adcc27c257a978`;
    const response = await fetch(url);
    const data = await response.json();
    // Filter leagues by selected country

    setTeamList(data.map(team => team.team_name));
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    onSearch({ country, league, team });
  };

  return (
    <form onSubmit={handleSubmit}>
      <select
        value={country}
        onChange={(e) => setCountry(e.target.value)}
        required
      >
        <option value="">Select Country</option>
        {countryList.map((name, idx) => (
          <option key={idx} value={name}>{name}</option>
        ))}
      </select>
      <select
        value={league}
        onChange={handleLeagueChange}
        required
      >
        <option value="">Select League</option>
        {leagueList.map((name, idx) => (
          <option key={idx} value={name.name}>{name.name}</option>
        ))}
      </select>
      <select
        value={team}
        onChange={(e) => setTeam(e.target.value)}
        required
      >
        <option value="">Select Team</option>
        {teamList.map((name, idx) => (
          <option key={idx} value={name}>{name}</option>
        ))}
      </select>
      <button type="submit">Search</button>
    </form>
  );
};

export default SearchForm;