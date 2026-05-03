# Team Name Generator - Backend

Java Spring Boot backend for the Team Name Generator application.

## Features

- Image upload and processing using OpenCV
- Feature detection (moles, unique spots) from images
- Constellation/star matching algorithm
- Team name generation based on celestial objects

## Prerequisites

- Java 17 or higher
- Maven 3.6+

## Setup

1. Navigate to the backend directory:
```bash
cd backend
```

2. Build the project:
```bash
mvn clean install
```

3. Run the application:
```bash
mvn spring-boot:run
```

The server will start on `http://localhost:8080`

## API Endpoints

### Generate Team Names
- **POST** `/api/generate-names`
- **Content-Type**: `multipart/form-data`
- **Parameters**: 
  - `images`: One or more image files
- **Response**: JSON with team names, constellation matches, and feature count

Example using curl:
```bash
curl -X POST http://localhost:8080/api/generate-names \
  -F "images=@image1.jpg" \
  -F "images=@image2.jpg"
```

### Health Check
- **GET** `/api/health`
- **Response**: Status message

## Technology Stack

- Spring Boot 3.2.0
- OpenCV 4.8.1
- Java 17
- Maven

## Project Structure

```
backend/
├── src/
│   ├── main/
│   │   ├── java/com/namegenerator/
│   │   │   ├── config/          # Configuration classes
│   │   │   ├── controller/      # REST controllers
│   │   │   ├── model/           # Data models
│   │   │   ├── service/         # Business logic
│   │   │   └── NameGeneratorApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── constellations.json
│   └── test/
└── pom.xml
```

## How It Works

1. **Image Upload**: User uploads one or more images
2. **Feature Extraction**: OpenCV detects dark spots (moles) and unique features
3. **Pattern Matching**: Features are compared with constellation patterns
4. **Name Generation**: Team names are generated based on matched constellations