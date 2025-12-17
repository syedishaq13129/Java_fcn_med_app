# MovieFlix - Netflix Clone

A full-stack Netflix-style streaming application built with Spring Boot and JavaScript.

## Features

- 🎬 Netflix-style UI with movie grid
- 🔐 User authentication system
- 🖼️ Auto-generated movie thumbnails
- 💾 H2 database with persistent storage
- 🐳 Docker containerized deployment
- ☁️ AWS ECR integration

## Tech Stack

- **Backend:** Spring Boot 2.7.18, Java 17
- **Frontend:** Vanilla JavaScript, HTML5, CSS3
- **Database:** H2 File Database
- **Containerization:** Docker
- **Cloud:** AWS ECR (ap-south-1)
- **CI/CD:** Jenkins Pipeline

## Quick Start

### Local Development
```bash
mvn clean package
docker build -t movieflix .
docker run -p 8080:8080 movieflix
```

### Access Application
- URL: http://localhost:8080
- Users: syedishaq13129, saraswathy56295, tanmay12345, varunesh099987, meenal88712

## AWS ECR Images

### Frontend App
```bash
docker pull 737185589565.dkr.ecr.ap-south-1.amazonaws.com/app_front_repo:app_front_ecr
```

### Database
```bash
docker pull 737185589565.dkr.ecr.ap-south-1.amazonaws.com/app_db_repo:mysql_8.0
```

## Jenkins Pipeline

The project includes a complete CI/CD pipeline that:
1. Builds the Spring Boot application
2. Creates Docker images
3. Pushes to AWS ECR
4. Deploys the application

## Project Structure

```
├── src/main/java/com/example/
│   ├── MediaApplication.java      # Main Spring Boot application
│   ├── AuthController.java       # REST API for authentication
│   ├── ThumbnailController.java  # Thumbnail generation
│   ├── User.java                 # User entity
│   ├── Movie.java                # Movie entity
│   └── DataLoader.java           # Initial data setup
├── src/main/resources/
│   ├── static/
│   │   ├── index.html            # Login page
│   │   └── app.js                # Frontend JavaScript
│   └── application.properties    # Database configuration
├── Dockerfile                    # Container configuration
├── Jenkinsfile                   # CI/CD pipeline
└── pom.xml                       # Maven dependencies
```

## Database Schema

### Users Table
- id (Primary Key)
- username (Unique)

### Movies Table  
- id (Primary Key)
- title
- genre
- filename
- thumbnail

## API Endpoints

- `POST /api/login` - User authentication
- `GET /api/movies` - Get all movies
- `POST /api/thumbnail` - Generate movie thumbnail
- `GET /api/thumbnails/{filename}` - Serve thumbnail images

## Contributing

1. Fork the repository
2. Create feature branch
3. Commit changes
4. Push to branch
5. Create Pull Request

## License

MIT License - see LICENSE file for details
