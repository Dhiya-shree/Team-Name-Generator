package com.namegenerator.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.namegenerator.model.ConstellationData;
import com.namegenerator.model.ConstellationMatch;
import com.namegenerator.model.FeaturePoint;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class ConstellationMatchingService {

    private List<ConstellationData> constellations;
    private final ObjectMapper objectMapper = new ObjectMapper();
    private static Comparator<ConstellationMatch> constellationCompareByScore= (o1, o2) -> (int) (o2.getMatchScore() - o1.getMatchScore());

    @PostConstruct
    public void init() throws IOException {
        // Load constellation data from JSON file
        ClassPathResource resource = new ClassPathResource("constellations.json");
        constellations = objectMapper.readValue(
            resource.getInputStream(),
            new TypeReference<List<ConstellationData>>() {}
        );
        log.info("Loaded {} constellations/stars", constellations.size());
    }

    /**
     * Match detected features with constellations based on the number of points
     */
    public List<ConstellationMatch> matchConstellations(List<FeaturePoint> features) {
        List<ConstellationMatch> matches = new ArrayList<>();
        int featureCount = features.size();
        
        log.info("Matching {} features with constellations", featureCount);
        
        for (ConstellationData constellation : constellations) {
            double matchScore = calculateMatchScore(featureCount, constellation.getStars());
            
            if (matchScore > 0.3) { // Only include matches with score > 30%
                matches.add(new ConstellationMatch(
                    constellation.getName(),
                    constellation.getType(),
                    matchScore,
                    constellation.getDescription()
                ));
            }
        }
        // Sort by match score descending
        matches.sort(constellationCompareByScore);
        
        // Return top 10 matches
        return matches.stream()
            .limit(10)
            .collect(Collectors.toList());
    }

    /**
     * Calculate match score based on feature count similarity
     * Uses a Gaussian-like function for scoring
     */
    private double calculateMatchScore(int featureCount, int starCount) {
        // Perfect match = 1.0
        // Score decreases as difference increases
        double difference = Math.abs(featureCount - starCount);
        double maxDifference = Math.max(featureCount, starCount);
        
        if (maxDifference == 0) {
            return 1.0;
        }
        
        // Gaussian-like scoring: e^(-(diff^2)/(2*sigma^2))
        double sigma = maxDifference * 0.5;
        double score = Math.exp(-(difference * difference) / (2 * sigma * sigma));
        
        return Math.round(score * 100.0) / 100.0; // Round to 2 decimal places
    }

    /**
     * Analyze spatial distribution of features for better matching
     * This could be enhanced to compare actual constellation patterns
     */
    public double analyzePatternSimilarity(List<FeaturePoint> features) {
        if (features.size() < 3) {
            return 0.5; // Not enough points for pattern analysis
        }

        // Calculate spread of points
        double minX = features.stream().mapToDouble((f)->f.getX()).min().orElse(0);
        double maxX = features.stream().mapToDouble((f)->f.getX()).max().orElse(1);
        double minY = features.stream().mapToDouble((f)->f.getX()).min().orElse(0);
        double maxY = features.stream().mapToDouble((f)->f.getX()).max().orElse(1);
        
        double spreadX = maxX - minX;
        double spreadY = maxY - minY;
        
        // Well-distributed points get higher scores
        double distribution = Math.min(spreadX, spreadY) / Math.max(spreadX, spreadY);
        
        return distribution;
    }
}

// Made with Bob
