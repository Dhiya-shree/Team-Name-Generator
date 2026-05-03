package com.namegenerator.service;

import com.namegenerator.model.FeaturePoint;
import lombok.extern.slf4j.Slf4j;
import org.opencv.core.*;
import org.opencv.features2d.ORB;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;
import org.opencv.imgproc.Moments;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class ImageProcessingService {

    /**
     * Extract feature points from an image that could represent moles or unique features
     */
    public List<FeaturePoint> extractFeatures(MultipartFile file) throws IOException {
        log.info("Processing image: {}", file.getOriginalFilename());
        
        // Save file temporarily
        Path tempFile = Files.createTempFile("upload-", file.getOriginalFilename());
        file.transferTo(tempFile.toFile());
        
        try {
            // Read image
            Mat image = Imgcodecs.imread(tempFile.toString());
            if (image.empty()) {
                throw new IOException("Failed to read image");
            }
            
            // Convert to grayscale
            Mat gray = new Mat();
            Imgproc.cvtColor(image, gray, Imgproc.COLOR_BGR2GRAY);
            
            // Apply Gaussian blur to reduce noise
            Mat blurred = new Mat();
            Imgproc.GaussianBlur(gray, blurred, new Size(5, 5), 0);
            
            // Detect dark spots (potential moles) using blob detection
            List<FeaturePoint> features = detectDarkSpots(blurred);
            
            // Also use ORB feature detector for additional unique features
            features.addAll(detectORBFeatures(gray));
            log.info("Detected {} features", features.size());
            
            // Cleanup
            image.release();
            gray.release();
            blurred.release();
            
            return features;
        } finally {
            Files.deleteIfExists(tempFile);
        }
    }
    
    /**
     * Detect dark spots in the image (potential moles)
     */
    private List<FeaturePoint> detectDarkSpots(Mat image) {
        List<FeaturePoint> features = new ArrayList<>();
        
        // Threshold to find dark regions
        Mat binary = new Mat();
        Imgproc.threshold(image, binary, 100, 255, Imgproc.THRESH_BINARY_INV);
        
        // Find contours
        List<MatOfPoint> contours = new ArrayList<>();
        Mat hierarchy = new Mat();
        Imgproc.findContours(binary, contours, hierarchy, Imgproc.RETR_EXTERNAL, Imgproc.CHAIN_APPROX_SIMPLE);
        
        // Process each contour
        for (MatOfPoint contour : contours) {
            double area = Imgproc.contourArea(contour);
            
            // Filter by area (adjust thresholds as needed)
            if (area > 10 && area < 1000) {
                Moments moments = Imgproc.moments(contour);
                if (moments.m00 != 0) {
                    double cx = moments.m10 / moments.m00;
                    double cy = moments.m01 / moments.m00;
                    
                    // Normalize coordinates to 0-1 range
                    double normX = cx / image.cols();
                    double normY = cy / image.rows();
                    
                    features.add(new FeaturePoint(normX, normY, area, (double)1.0));
                }
            }
        }
        
        binary.release();
        hierarchy.release();
        
        return features;
    }
    
    /**
     * Detect ORB features for additional unique points
     */
    private List<FeaturePoint> detectORBFeatures(Mat image) {
        List<FeaturePoint> features = new ArrayList<>();
        
        // Create ORB detector
        ORB orb = ORB.create(50); // Limit to 50 features
        
        // Detect keypoints
        MatOfKeyPoint keypoints = new MatOfKeyPoint();
        Mat descriptors = new Mat();
        orb.detectAndCompute(image, new Mat(), keypoints, descriptors);
        
        // Convert keypoints to feature points
        KeyPoint[] keypointArray = keypoints.toArray();
        for (KeyPoint kp : keypointArray) {
            double normX = kp.pt.x / image.cols();
            double normY = kp.pt.y / image.rows();
            features.add(new FeaturePoint(normX, normY,Double.valueOf(kp.size), Double.valueOf(kp.response)));
        }
        
        keypoints.release();
        descriptors.release();
        
        return features;
    }
    
    /**
     * Process multiple images and combine their features
     */
    public List<FeaturePoint> extractFeaturesFromMultipleImages(List<MultipartFile> files) throws IOException {
        List<FeaturePoint> allFeatures = new ArrayList<>();
        
        for (MultipartFile file : files) {
            allFeatures.addAll(extractFeatures(file));
        }
        
        log.info("Total features from {} images: {}", files.size(), allFeatures.size());
        return allFeatures;
    }
}

// Made with Bob
