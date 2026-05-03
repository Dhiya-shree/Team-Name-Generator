# Team Name Generator - Complete Setup Guide

This guide will help you set up and run the Team Name Generator application.

## Quick Start

### Step 1: Start the Backend

```bash
# Navigate to backend directory
cd backend

# Build and run (Maven will download dependencies automatically)
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

### Step 2: Start the Frontend

Open a new terminal:

```bash
# Navigate to frontend directory
cd frontend

# Install dependencies
npm install

# Start development server
npm run dev
```

The frontend will start on `http://localhost:3000`

### Step 3: Use the Application

1. Open your browser and go to `http://localhost:3000`
2. Upload one or more images
3. Click "Generate Team Names"
4. View your generated team names!

## Detailed Setup Instructions

### Backend Setup

#### Prerequisites
- Java 17 or higher ([Download](https://adoptium.net/))
- Maven 3.6+ ([Download](https://maven.apache.org/download.cgi))

#### Verify Installation
```bash
java -version
mvn -version
```

#### Build and Run
```bash
cd backend

# Clean and build
mvn clean install

# Run the application
mvn spring-boot:run

# Alternative: Run the JAR directly
mvn clean package
java -jar target/name-generator-1.0.0.jar
```

#### Backend Endpoints
- Health Check: `http://localhost:8080/api/health`
- Generate Names: `http://localhost:8080/api/generate-names` (POST)

### Frontend Setup

#### Prerequisites
- Node.js 18+ ([Download](https://nodejs.org/))
- npm (comes with Node.js)

#### Verify Installation
```bash
node -version
npm -version
```

#### Install and Run
```bash
cd frontend

# Install dependencies
npm install

# Start development server
npm run dev

# Build for production
npm run build

# Preview production build
npm run preview
```

## Troubleshooting

### Backend Issues

**Problem**: `JAVA_HOME not set`
```bash
# Windows
set JAVA_HOME=C:\Program Files\Java\jdk-17

# Linux/Mac
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk
```

**Problem**: Port 8080 already in use
- Change port in `backend/src/main/resources/application.properties`:
```properties
server.port=8081
```
- Update frontend API URL in `frontend/src/api.ts`

**Problem**: OpenCV native library not found
- The application uses `openpnp` OpenCV which includes native libraries
- If issues persist, ensure Maven downloaded all dependencies: `mvn clean install -U`

### Frontend Issues

**Problem**: `npm install` fails
```bash
# Clear npm cache
npm cache clean --force

# Delete node_modules and package-lock.json
rm -rf node_modules package-lock.json

# Reinstall
npm install
```

**Problem**: Port 3000 already in use
- Vite will automatically try the next available port (3001, 3002, etc.)
- Or specify a port in `frontend/vite.config.ts`:
```typescript
server: {
  port: 3001
}
```

**Problem**: CORS errors
- Ensure backend is running on port 8080
- Check CORS configuration in `backend/src/main/java/com/namegenerator/config/CorsConfig.java`

### Common Issues

**Problem**: Images not processing
- Ensure images are valid formats (PNG, JPG, JPEG, GIF, BMP)
- Check image file size (max 10MB per file)
- Check backend logs for errors

**Problem**: No team names generated
- This can happen if no features are detected in the images
- Try images with more distinct features or patterns
- Check backend logs for feature detection results

## Testing the Application

### Manual Testing

1. **Test with a single image**:
   - Upload one image with visible spots or patterns
   - Verify team names are generated

2. **Test with multiple images**:
   - Upload 2-3 images
   - Verify all images are processed

3. **Test error handling**:
   - Try uploading a non-image file
   - Try uploading without selecting files

### API Testing with curl

```bash
# Health check
curl http://localhost:8080/api/health

# Generate names (replace with actual image path)
curl -X POST http://localhost:8080/api/generate-names \
  -F "images=@/path/to/image1.jpg" \
  -F "images=@/path/to/image2.jpg"
```

## Development Tips

### Backend Development

- **Hot Reload**: Use Spring Boot DevTools for automatic restart
- **Logging**: Check logs in console for debugging
- **Database**: Currently uses in-memory constellation data (no database needed)

### Frontend Development

- **Hot Module Replacement**: Changes reflect immediately in browser
- **React DevTools**: Install browser extension for debugging
- **TypeScript**: Check for type errors in IDE

## Production Deployment

### Backend

```bash
cd backend
mvn clean package
java -jar target/name-generator-1.0.0.jar
```

### Frontend

```bash
cd frontend
npm run build
# Deploy the 'dist' folder to your web server
```

## Architecture Overview

```
User Browser (React)
    ↓
Frontend (Vite Dev Server :3000)
    ↓ HTTP Request
Backend (Spring Boot :8080)
    ↓
Image Processing (OpenCV)
    ↓
Feature Detection
    ↓
Constellation Matching
    ↓
Name Generation
    ↓ Response
Frontend (Display Results)
```

## Next Steps

- Add more constellations to `backend/src/main/resources/constellations.json`
- Enhance image processing algorithms
- Add user authentication
- Store generated names in a database
- Add social sharing features

## Support

For issues or questions:
1. Check the logs (backend console and browser console)
2. Review this setup guide
3. Check individual README files in backend/ and frontend/ directories