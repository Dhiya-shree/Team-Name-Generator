package com.namegenerator.controller;

import com.namegenerator.model.ConstellationMatch;
import com.namegenerator.model.FeaturePoint;
import com.namegenerator.model.NameGenerationResponse;
import com.namegenerator.service.ConstellationMatchingService;
import com.namegenerator.service.ImageProcessingService;
import com.namegenerator.service.NameGenerationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class NameGeneratorController {

    private final ImageProcessingService imageProcessingService;
    private final ConstellationMatchingService constellationMatchingService;
    private final NameGenerationService nameGenerationService;

    @PostMapping("/generate-names")
    public ResponseEntity<?> generateNames(@RequestParam("images") List<MultipartFile> images) {
        try {
            log.info("Received request to generate names from {} images", images.size());
            
            // Validate input
            if (images == null || images.isEmpty()) {
                return ResponseEntity.badRequest().body("No images provided");
            }
            
            // Validate file types
            for (MultipartFile image : images) {
                String contentType = image.getContentType();
                if (contentType == null || !contentType.startsWith("image/")) {
                    return ResponseEntity.badRequest()
                        .body("Invalid file type: " + image.getOriginalFilename());
                }
            }
            
            // Step 1: Extract features from images
            List<FeaturePoint> features = imageProcessingService.extractFeaturesFromMultipleImages(images);
            
            if (features.isEmpty()) {
                return ResponseEntity.ok(new NameGenerationResponse(
                    nameGenerationService.generateTeamNames(List.of()),
                    null,
                    0
                ));
            }
            
            // Step 2: Match features with constellations
            List<ConstellationMatch> matches = constellationMatchingService.matchConstellations(features);
            
            // Step 3: Generate team names
            List<String> teamNames = nameGenerationService.generateTeamNames(matches);
            
            // Step 4: Return response
            NameGenerationResponse response = new NameGenerationResponse(
                teamNames,
                matches,
                features.size()
            );
            
            log.info("Successfully generated {} team names", teamNames.size());
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            log.error("Error generating names", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error processing images: " + e.getMessage());
        }
    }
    
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Name Generator API is running");
    }
}

// Made with Bob
