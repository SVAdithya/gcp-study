import axios from 'axios';

const API_URL = 'http://localhost:8080';

export const register = (user) => {
    return axios.post(`${API_URL}/users/register`, user);
};

export const login = (username, password) => {
    return axios.post(`${API_URL}/login`, { username, password });
};

export const createTask = (task, assigneename, token) => {
    return axios.post(`${API_URL}/tasks?assigneename=${assigneename}`, task, {
        headers: { Authorization: `Bearer ${token}` }
    });
};

export const getTasks = (token) => {
    return axios.get(`${API_URL}/tasks`, {
        headers: { Authorization: `Bearer ${token}` }
    });
};

export const getTask = (id, token) => {
    return axios.get(`${API_URL}/tasks/${id}`, {
        headers: { Authorization: `Bearer ${token}` }
    });
};

export const updateTask = (id, task, token) => {
    return axios.put(`${API_URL}/tasks/${id}`, task, {
        headers: { Authorization: `Bearer ${token}` }
    });
};

export const deleteTask = (id, token) => {
    return axios.delete(`${API_URL}/tasks/${id}`, {
        headers: { Authorization: `Bearer ${token}` }
    });
};
