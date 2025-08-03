
const API_BASE_URL = 'http://localhost:8080/api/v1'; // Update with your Spring Boot API base URL

export const fetchTeamRanking = async (props) => {
  const username = 'football'; // Replace with your username
  const password = 'football'; // Replace with your password
  const basicAuth = 'Basic ' + btoa(`${username}:${password}`);
  const { country, league, team } = props;
  const url = `${API_BASE_URL}/getStandings?country=${encodeURIComponent(country)}&league=${encodeURIComponent(league)}&team=${encodeURIComponent(team)}`;
  try {
    const response = await fetch(url, {
      method: 'GET',
      headers: {
        'Authorization': basicAuth,
        'Content-Type': 'application/json',
      },
    });
  
    return await response.json();
  } catch (error) {
    console.error('Error fetching team rankings:', error);
    throw error;
  }
};