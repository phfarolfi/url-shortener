# URL Shortener

A full-stack URL shortening application built with Spring Boot backend and vanilla HTML/CSS/JavaScript frontend.

## Project Structure

```
url-shortener/
├── backend/          # Spring Boot REST API
├── frontend/         # Web UI (HTML/CSS/JavaScript)
└── README.md         # This file
```

## Features

- 🎨 Modern, responsive web UI
- ⚡ Fast and lightweight frontend (vanilla HTML/CSS/JavaScript)
- 📋 One-click copy to clipboard
- 🚀 Real-time URL shortening
- 📱 Mobile-friendly design
- ♿ Accessible form inputs
- 🔗 RESTful API backend with Spring Boot
- 🎯 Efficient URL code generation
- ✅ Input validation and error handling

## Prerequisites

- Java 11+ (for backend)
- Maven 3.6+ (for building backend)
- Modern web browser (for frontend)

## Getting Started

### Backend Setup

1. Navigate to the backend directory:
   ```bash
   cd backend
   ```

2. Build and run the Spring Boot application:
   ```bash
   ./mvnw spring-boot:run
   ```
   (On Windows: `mvnw.cmd spring-boot:run`)

3. The backend server will be available at `http://localhost:8080`

### Frontend Setup

1. Navigate to the frontend directory (in a new terminal):
   ```bash
   cd frontend
   ```

2. Serve the frontend using a local web server:
   ```bash
   # Using Python
   python -m http.server 8000
   
   # Using Node.js (http-server)
   npx http-server
   
   # Using PHP
   php -S localhost:8000
   ```

3. Open your browser to `http://localhost:8000` and start shortening URLs!

## How to Use

1. Enter a long URL in the input field
2. Click "Shorten URL"
3. The shortened URL will appear below
4. Click "Copy" to copy the shortened URL to your clipboard
5. Share your shortened URL!

## API Documentation

### Shorten URL

- **Endpoint**: `POST /api/shorten`
- **Request Body**: 
  ```json
  {
    "url": "https://example.com/very/long/url"
  }
  ```
- **Response**: 
  ```json
  {
    "shortUrl": "http://localhost:8080/xyz123",
    "originalUrl": "https://example.com/very/long/url"
  }
  ```

### Redirect to Original URL

- **Endpoint**: `GET /{shortCode}`
- **Response**: Redirects to the original URL

## Technology Stack

- **Backend**: 
  - Spring Boot
  - Spring Data JPA
  - H2 Database (default)

- **Frontend**: 
  - HTML5
  - CSS3
  - Vanilla JavaScript

## Troubleshooting

### Backend Connection Error

If you see an error about failing to shorten the URL:
1. Ensure the backend Spring Boot server is running on `http://localhost:8080`
2. Check browser console (F12) for detailed error messages
3. Verify CORS is enabled in the backend (Spring Boot handles this by default for development)

### Shortened URL Not Redirecting

Simply visit the shortened URL to be redirected to the original URL.

### Port Already in Use

If port 8080 is already in use, you can configure a different port in `backend/src/main/resources/application.properties`:
```properties
server.port=8081
```

Update the frontend API configuration accordingly.

## License

See [LICENSE](LICENSE) file for details.
