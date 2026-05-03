# Team Name Generator - Frontend

React frontend for the Team Name Generator application.

## Features

- Drag-and-drop image upload
- Multiple image support
- Real-time preview of uploaded images
- Beautiful, responsive UI
- Integration with backend API

## Prerequisites

- Node.js 18+ and npm

## Setup

1. Navigate to the frontend directory:
```bash
cd frontend
```

2. Install dependencies:
```bash
npm install
```

3. Start the development server:
```bash
npm run dev
```

The application will start on `http://localhost:3000`

## Build for Production

```bash
npm run build
```

The production build will be in the `dist` directory.

## Technology Stack

- React 18
- TypeScript
- Vite (build tool)
- Axios (HTTP client)
- React Dropzone (file upload)

## Project Structure

```
frontend/
├── src/
│   ├── App.tsx           # Main application component
│   ├── App.css           # Application styles
│   ├── main.tsx          # Application entry point
│   ├── api.ts            # API client functions
│   ├── types.ts          # TypeScript type definitions
│   └── vite-env.d.ts     # Vite type definitions
├── index.html            # HTML template
├── package.json          # Dependencies and scripts
├── tsconfig.json         # TypeScript configuration
├── vite.config.ts        # Vite configuration
└── README.md
```

## Usage

1. Click or drag-and-drop images into the upload area
2. Preview your selected images
3. Click "Generate Team Names" to process the images
4. View the generated team names and constellation matches
5. Click "Generate New Names" to start over

## API Integration

The frontend connects to the backend API at `http://localhost:8080/api`. Make sure the backend server is running before using the application.

## Development

The application uses Vite's hot module replacement (HMR) for fast development. Changes to the code will be reflected immediately in the browser.