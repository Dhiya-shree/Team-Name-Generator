import axios from 'axios';
import { NameGenerationResponse } from './types';

const API_BASE_URL = 'http://localhost:8080/api';

export const generateNames = async (images: File[]): Promise<NameGenerationResponse> => {
  const formData = new FormData();
  
  images.forEach((image) => {
    formData.append('images', image);
  });

  const response = await axios.post<NameGenerationResponse>(
    `${API_BASE_URL}/generate-names`,
    formData,
    {
      headers: {
        'Content-Type': 'multipart/form-data',
      },
    }
  );

  return response.data;
};

export const checkHealth = async (): Promise<string> => {
  const response = await axios.get<string>(`${API_BASE_URL}/health`);
  return response.data;
};

// Made with Bob
