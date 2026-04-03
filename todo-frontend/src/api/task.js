import axios from 'axios'

const API_BASE = 'http://localhost:8080/tasks'

export const getTasks = () => {
  return axios.get(API_BASE)
}

export const createTask = (title) => {
  return axios.post(API_BASE, { title })
}

export const updateTask = (id, data) => {
  return axios.put(`${API_BASE}/${id}`, data)
}

export const deleteTask = (id) => {
  return axios.delete(`${API_BASE}/${id}`)
}