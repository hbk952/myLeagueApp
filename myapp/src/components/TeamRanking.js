import React from 'react';

const TeamRanking = ({ rankingData }) => {

  if (!rankingData || rankingData.length === 0) {
    return <div>No ranking data available.</div>;
  }

  return (
    <div className="team-ranking">
      <h2>Team Ranking</h2>
      <table>
        <thead>
          <tr>
            <th>Position</th>
            <th>Team Name</th>
            <th>Points</th>
            <th>Played</th>
            <th>Won</th>
            <th>Drawn</th>
            <th>Lost</th>
          </tr>
        </thead>
        <tbody>
            <tr key={rankingData.id}>
              <td>{rankingData.overallLeaguePosition}</td>
              <td>{rankingData.team.teamName}</td>
              <td>{rankingData.overallLeaguePoints}</td>
              <td>{rankingData.overallLeaguePlayed}</td>
              <td>{rankingData.overallLeagueWin}</td>
              <td>{rankingData.overallLeagueDraw}</td>
              <td>{rankingData.overallLeagueLose}</td>
            </tr>
        </tbody>
      </table>
    </div>
  );
};

export default TeamRanking;