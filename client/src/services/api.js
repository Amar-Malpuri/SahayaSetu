import axios from "axios";

const api = axios.create({
  baseURL: "http://localhost:8081/api",
  headers: {
    "Content-Type": "application/json",
  },
});

// Add JWT token automatically
api.interceptors.request.use(
  (config) => {
    const user = localStorage.getItem("sahayasetu_user");
    if (user) {
      const data = JSON.parse(user);
      if (data.token) {
        config.headers.Authorization = `Bearer ${data.token}`;
      }
    }
    return config;
  },
  (error) => Promise.reject(error)
);

export default api;
