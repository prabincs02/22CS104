# URL Shortener Microservice

This project is a simple HTTP URL shortener microservice built with Spring Boot. It allows users to shorten long URLs and retrieve the original URLs using the shortened versions.

## Features

- Shorten long URLs
- Retrieve original URLs from shortened versions
- RESTful API for easy integration

## Project Structure

```
url-shortener-microservice
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── example
│   │   │           └── urlshortener
│   │   │               ├── UrlShortenerApplication.java
│   │   │               ├── controller
│   │   │               │   └── UrlController.java
│   │   │               ├── service
│   │   │               │   └── UrlService.java
│   │   │               └── model
│   │   │                   └── Url.java
│   │   └── resources
│   │       └── application.properties
│   └── test
│       └── java
│           └── com
│               └── example
│                   └── urlshortener
│                       └── UrlShortenerApplicationTests.java
├── pom.xml
└── README.md
```

## Setup Instructions

1. Clone the repository:
   ```
   git clone <repository-url>
   ```

2. Navigate to the project directory:
   ```
   cd url-shortener-microservice
   ```

3. Build the project using Maven:
   ```
   mvn clean install
   ```

4. Run the application:
   ```
   mvn spring-boot:run
   ```

## Usage

- To shorten a URL, send a POST request to `/api/shorten` with the original URL in the request body.
- To retrieve the original URL, send a GET request to `/api/original/{shortUrl}`.

## License

This project is licensed under the MIT License.