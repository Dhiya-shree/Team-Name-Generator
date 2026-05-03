import { useState, useCallback } from 'react';
import { useDropzone } from 'react-dropzone';
import { generateNames } from './api';
import { NameGenerationResponse } from './types';
import './App.css';

function App() {
  const [images, setImages] = useState<File[]>([]);
  const [previews, setPreviews] = useState<string[]>([]);
  const [loading, setLoading] = useState(false);
  const [results, setResults] = useState<NameGenerationResponse | null>(null);
  const [error, setError] = useState<string | null>(null);

  const onDrop = useCallback((acceptedFiles: File[]) => {
    const imageFiles = acceptedFiles.filter(file => file.type.startsWith('image/'));
    
    setImages(prev => [...prev, ...imageFiles]);
    
    // Create preview URLs
    imageFiles.forEach(file => {
      const reader = new FileReader();
      reader.onload = (e) => {
        setPreviews(prev => [...prev, e.target?.result as string]);
      };
      reader.readAsDataURL(file);
    });
  }, []);

  const { getRootProps, getInputProps, isDragActive } = useDropzone({
    onDrop,
    accept: {
      'image/*': ['.png', '.jpg', '.jpeg', '.gif', '.bmp']
    },
    multiple: true
  });

  const removeImage = (index: number) => {
    setImages(prev => prev.filter((_, i) => i !== index));
    setPreviews(prev => prev.filter((_, i) => i !== index));
  };

  const handleGenerate = async () => {
    if (images.length === 0) return;

    setLoading(true);
    setError(null);
    setResults(null);

    try {
      const response = await generateNames(images);
      setResults(response);
    } catch (err) {
      setError(err instanceof Error ? err.message : 'Failed to generate names');
      console.error('Error generating names:', err);
    } finally {
      setLoading(false);
    }
  };

  const handleReset = () => {
    setImages([]);
    setPreviews([]);
    setResults(null);
    setError(null);
  };

  return (
    <div className="app">
      <div className="container">
        <header className="header">
          <h1>✨ Team Name Generator ✨</h1>
          <p>Upload images to generate unique team names based on celestial patterns</p>
        </header>

        {!results && (
          <div className="upload-section">
            <div
              {...getRootProps()}
              className={`dropzone ${isDragActive ? 'active' : ''}`}
            >
              <input {...getInputProps()} />
              <div className="dropzone-content">
                <div className="upload-icon">📸</div>
                {isDragActive ? (
                  <p>Drop the images here...</p>
                ) : (
                  <p>
                    <strong>Click to upload</strong> or drag and drop images here
                  </p>
                )}
                <p style={{ fontSize: '0.9rem', color: '#999' }}>
                  Supports: PNG, JPG, JPEG, GIF, BMP
                </p>
              </div>
            </div>

            {previews.length > 0 && (
              <div className="preview-section">
                <h3>Selected Images ({images.length})</h3>
                <div className="preview-grid">
                  {previews.map((preview, index) => (
                    <div key={index} className="preview-item">
                      <img src={preview} alt={`Preview ${index + 1}`} />
                      <button
                        className="remove-btn"
                        onClick={() => removeImage(index)}
                        title="Remove image"
                      >
                        ×
                      </button>
                    </div>
                  ))}
                </div>
              </div>
            )}

            <button
              className="generate-btn"
              onClick={handleGenerate}
              disabled={images.length === 0 || loading}
            >
              {loading ? 'Generating...' : `Generate Team Names (${images.length} image${images.length !== 1 ? 's' : ''})`}
            </button>

            {error && (
              <div className="error">
                <strong>Error:</strong> {error}
              </div>
            )}
          </div>
        )}

        {loading && (
          <div className="loading">
            <div className="spinner"></div>
            <p>Analyzing images and matching with constellations...</p>
          </div>
        )}

        {results && (
          <div className="results-section">
            <h2>🌟 Generated Team Names</h2>

            <div className="stats">
              <div className="stat-item">
                <div className="stat-value">{results.featuresDetected}</div>
                <div className="stat-label">Features Detected</div>
              </div>
              <div className="stat-item">
                <div className="stat-value">{results.matches.length}</div>
                <div className="stat-label">Constellation Matches</div>
              </div>
              <div className="stat-item">
                <div className="stat-value">{results.teamNames.length}</div>
                <div className="stat-label">Names Generated</div>
              </div>
            </div>

            <div className="team-names">
              <h3>Team Names</h3>
              <div className="names-grid">
                {results.teamNames.map((name, index) => (
                  <div key={index} className="name-card">
                    {name}
                  </div>
                ))}
              </div>
            </div>

            {results.matches.length > 0 && (
              <div className="matches">
                <h3>Constellation Matches</h3>
                <div className="matches-list">
                  {results.matches.map((match, index) => (
                    <div key={index} className="match-card">
                      <div className="match-header">
                        <span className="match-name">{match.name}</span>
                        <span className="match-score">
                          {Math.round(match.matchScore * 100)}% match
                        </span>
                      </div>
                      <div className="match-type">{match.type}</div>
                      <div className="match-description">{match.description}</div>
                    </div>
                  ))}
                </div>
              </div>
            )}

            <button className="reset-btn" onClick={handleReset}>
              Generate New Names
            </button>
          </div>
        )}
      </div>
    </div>
  );
}

export default App;

// Made with Bob
