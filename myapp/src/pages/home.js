import React from 'react'
import { useState } from 'react';
import SearchForm from '../components/SearchForm';
import TeamRanking from '../components/TeamRanking';
import { fetchTeamRanking } from '../api/footballApi';

const Home = () => {
   const [rankingData, setRankingData] = useState(null);
  const handleSearch = async (obj) => {
    const { country, league, team } = obj;
    const data = await fetchTeamRanking(obj);
    setRankingData(data);
  };

  return (
    <div className="home">
      <header className="App-header">
        <h1>Football League Team Rankings</h1>
        <SearchForm onSearch={handleSearch} />
      </header>
      <body className="App-body">
        {rankingData && <TeamRanking rankingData={rankingData} />}
      </body>
    </div>
  )
}

export default Home
