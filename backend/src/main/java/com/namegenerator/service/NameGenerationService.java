package com.namegenerator.service;

import com.namegenerator.model.ConstellationMatch;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

@Slf4j
@Service
public class NameGenerationService {

    private final Random random = new Random();
    
    private static final List<String> PREFIXES = Arrays.asList(
        "Team", "Squad", "Crew", "Alliance", "Legion", "Guild", "Order", "Circle"
    );
    
    private static final List<String> SUFFIXES = Arrays.asList(
        "Guardians", "Warriors", "Seekers", "Explorers", "Voyagers", "Pioneers", 
        "Champions", "Defenders", "Rangers", "Knights"
    );
    
    private static final List<String> ADJECTIVES = Arrays.asList(
        "Stellar", "Cosmic", "Celestial", "Astral", "Galactic", "Nebular",
        "Radiant", "Luminous", "Brilliant", "Shining"
    );

    /**
     * Generate team names based on constellation matches
     */
    public List<String> generateTeamNames(List<ConstellationMatch> matches) {
        List<String> teamNames = new ArrayList<>();
        
        if (matches.isEmpty()) {
            // Generate generic cosmic names if no matches
            teamNames.addAll(generateGenericNames());
            return teamNames;
        }
        
        // Generate names from top matches
        for (int i = 0; i < Math.min(5, matches.size()); i++) {
            ConstellationMatch match = matches.get(i);
            
            // Direct constellation name
            teamNames.add(match.getName() + " " + getRandomSuffix());
            
            // With prefix
            if (i < 3) {
                teamNames.add(getRandomPrefix() + " " + match.getName());
            }
            
            // With adjective
            if (i < 2) {
                teamNames.add(getRandomAdjective() + " " + match.getName() + " " + getRandomSuffix());
            }
        }
        
        // Add some creative combinations
        if (matches.size() >= 2) {
            teamNames.add(matches.get(0).getName() + " & " + matches.get(1).getName());
        }
        
        log.info("Generated {} team names", teamNames.size());
        return teamNames;
    }
    
    /**
     * Generate generic cosmic-themed names
     */
    private List<String> generateGenericNames() {
        List<String> names = new ArrayList<>();
        
        names.add(getRandomAdjective() + " " + getRandomSuffix());
        names.add(getRandomPrefix() + " Cosmos");
        names.add("Stellar " + getRandomSuffix());
        names.add(getRandomPrefix() + " Nebula");
        names.add("Cosmic " + getRandomSuffix());
        
        return names;
    }
    
    private String getRandomPrefix() {
        return PREFIXES.get(random.nextInt(PREFIXES.size()));
    }
    
    private String getRandomSuffix() {
        return SUFFIXES.get(random.nextInt(SUFFIXES.size()));
    }
    
    private String getRandomAdjective() {
        return ADJECTIVES.get(random.nextInt(ADJECTIVES.size()));
    }
}

// Made with Bob
