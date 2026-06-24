import axios from 'axios'

const api = axios.create({
  baseURL: '/api',
  timeout: 5000
})

export function getMusicList() {
  return api.get('/music')
}

export function getArtists() {
  return api.get('/artists')
}
