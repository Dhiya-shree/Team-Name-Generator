package com.namegenerator.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConstellationMatch {
    private String name;
    private String type; // "constellation", "star", "planet"
    private double matchScore;
    private String description;


}

// Made with Bob
