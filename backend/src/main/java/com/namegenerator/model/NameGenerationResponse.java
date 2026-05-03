package com.namegenerator.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NameGenerationResponse {
    private List<String> teamNames;
    private List<ConstellationMatch> matches;
    private int featuresDetected;
}

// Made with Bob
