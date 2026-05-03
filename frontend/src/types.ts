export interface ConstellationMatch {
  name: string;
  type: string;
  matchScore: number;
  description: string;
}

export interface NameGenerationResponse {
  teamNames: string[];
  matches: ConstellationMatch[];
  featuresDetected: number;
}

// Made with Bob
