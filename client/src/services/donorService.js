import api from './api';

export const donorService = {
  // Get available requests for donors
  getAvailableRequests: async () => {
    const response = await api.get('/donor/requests');
    return response.data;
  },

  // Donate resources
  donateResource: async (requestId, donationData) => {
    const response = await api.put(`/donor/requests/${requestId}/donate`, donationData);
    return response.data;
  },

  // Apply for volunteer work
  applyForVolunteer: async (volunteerData) => {
    const response = await api.post('/donor/volunteer/apply', volunteerData);
    return response.data;
  }
};