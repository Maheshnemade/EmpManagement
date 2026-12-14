EMPLOYEE MANAGEMENT SYSTEM
==========================

A full-stack Employee Management application built using Spring Boot, Spring Security, JWT Authentication, React, TypeScript, and MySQL.


1. TECHNOLOGY STACK
-------------------

BACKEND:
- Java 21 Runtime (project Java compatibility is configured separately in Maven)
- Spring Boot 3.5.12
- Spring Security
- Spring Security OAuth2 Resource Server
- JWT Authentication (HS256)
- Spring Data JPA
- Hibernate
- MySQL 8

FRONTEND:
- React
- TypeScript
- Vite
- Axios
- React Router


2. APPLICATION URLS
-------------------

Backend:
http://localhost:8083

Frontend:
http://localhost:3000

Employee API:
http://localhost:8083/api/employees/all


3. FEATURES
-----------

- User Registration
- User Login and Authentication
- JWT Token Generation
- JWT Token Validation
- Protected Employee APIs
- Automatic JWT Attachment Using Axios Request Interceptor
- Automatic Handling of HTTP 401 Responses
- Employee CRUD Functionality


4. JWT AUTHENTICATION FLOW
--------------------------

1. User registers with the application.
2. User logs in using their credentials.
3. Spring Security authenticates the user.
4. JwtService generates a JWT using HS256.
5. Backend returns the token to the frontend.
6. React stores the token in browser session storage.
7. Axios attaches the token to subsequent API requests.
8. Spring Security validates the token using JwtDecoder.
9. Authorized requests reach the employee controller.


JWT TOKEN STORAGE
-----------------

The frontend stores the token using:

    sessionStorage.setItem("token", response.data.token);

Axios retrieves the token using:

    const token = sessionStorage.getItem("token");

The token is sent through the following HTTP header:

    Authorization: Bearer YOUR_JWT_TOKEN

IMPORTANT:
The token is stored in browser session storage, not automatically in the MySQL database.


TOKEN EXPIRATION
----------------

The configured token expiration is 86,400,000 milliseconds (24 hours).

Configuration in application.properties:

    jwt.expiration=86400000

A new token is normally generated on each successful login when the login flow calls JwtService.generateToken().


5. BACKEND SETUP ON A NEW LAPTOP
--------------------------------

PREREQUISITES:

Install the following:

- JDK compatible with the project's Maven configuration
- Apache Maven
- MySQL Server 8
- Git


STEP 1: CLONE THE REPOSITORY
----------------------------

Clone the GitHub repository:

    git clone YOUR_GITHUB_REPOSITORY_URL

Open the backend project in your preferred IDE.


STEP 2: CREATE THE MYSQL DATABASE
---------------------------------

Open MySQL Workbench and execute:

    CREATE DATABASE Employee;

Configure the database connection in application.properties using your local MySQL credentials.


STEP 3: CONFIGURE JWT SECRET
----------------------------

The application uses an environment variable instead of storing the JWT secret directly in the source code.

In application.properties:

    # JWT Configuration
    jwt.secret=${JWT_SECRET}
    jwt.expiration=86400000

Generate a cryptographically random secret on Windows using PowerShell:

    $bytes = New-Object byte[] 32

    $rng = [System.Security.Cryptography.RandomNumberGenerator]::Create()
    $rng.GetBytes($bytes)

    $secret = [Convert]::ToBase64String($bytes)

    [Environment]::SetEnvironmentVariable("JWT_SECRET", $secret, "User")

    $env:JWT_SECRET = $secret

    Write-Host "JWT_SECRET configured successfully."

This generates 32 random bytes and stores their Base64 representation as a Windows user environment variable.

VERIFY JWT SECRET AVAILABILITY:

    if ($env:JWT_SECRET) {
        Write-Host "JWT_SECRET is available."
    } else {
        Write-Host "JWT_SECRET is missing."
    }

IMPORTANT:
- Never commit your actual JWT secret to GitHub.
- Do not paste your secret into source code.
- Restart your IDE after creating a persistent Windows environment variable.
- For multiple backend instances that need to validate the same tokens, configure the same secret securely on each instance.


STEP 4: VERIFY JWT CONFIGURATION
-------------------------------

The application uses HS256.

The Base64-encoded environment variable must be decoded before creating the HMAC signing key.

Java configuration:

    byte[] keyBytes = Base64.getDecoder().decode(secret);

    SecretKey secretKey = new SecretKeySpec(
        keyBytes,
        "HmacSHA256"
    );

The JwtEncoder and JwtDecoder must use the same secret key.


STEP 5: BUILD AND RUN BACKEND
-----------------------------

Open a terminal in the backend project directory.

Build the project:

    mvn clean install

Run the application:

    mvn spring-boot:run

Backend starts at:

    http://localhost:8083


6. FRONTEND SETUP ON A NEW LAPTOP
---------------------------------

PREREQUISITES:

Install:

- Node.js
- npm


STEP 1: OPEN FRONTEND PROJECT
-----------------------------

Open a terminal in the React project directory.


STEP 2: INSTALL DEPENDENCIES
----------------------------

Execute:

    npm install


STEP 3: RUN REACT APPLICATION
-----------------------------

Execute:

    npm run dev -- --port 3000

Frontend starts at:

    http://localhost:3000


AXIOS CONFIGURATION
-------------------

Make sure the Axios base URL points to the backend.

Example:

    const Api = axios.create({
        baseURL: "http://localhost:8083",
        headers: {
            "Content-Type": "application/json"
        }
    });


7. API ENDPOINTS
----------------

POST   /api/auth/register
Purpose: Register a user.

POST   /api/auth/login
Purpose: Authenticate user and obtain JWT.

GET    /api/employees/all
Purpose: Retrieve employees (Protected API).

NOTE:
The exact request and response JSON structures depend on the application's DTOs and controller implementations.


8. TESTING JWT AUTHENTICATION
----------------------------

Use Postman to test the following scenarios.


TEST 1: LOGIN
-------------

HTTP Method: POST

URL:
http://localhost:8083/api/auth/login

Provide the login JSON expected by your login DTO.

Expected Result:
A successful login should return a JWT.


TEST 2: ACCESS PROTECTED API WITH JWT
-------------------------------------

HTTP Method: GET

URL:
http://localhost:8083/api/employees/all

Add the following HTTP header:

    Authorization: Bearer YOUR_JWT_TOKEN

Expected Result:
HTTP 200 OK when the token is valid and the request is authorized.


TEST 3: ACCESS API WITHOUT JWT
------------------------------

HTTP Method: GET

URL:
http://localhost:8083/api/employees/all

Do not provide an Authorization header.

Expected Result:
HTTP 401 Unauthorized.


TEST 4: ACCESS API WITH INVALID JWT
-----------------------------------

HTTP Method: GET

URL:
http://localhost:8083/api/employees/all

Provide an invalid JWT token.

Expected Result:
HTTP 401 Unauthorized.


9. IMPORTANT SECURITY NOTES
---------------------------

- Never commit JWT secrets, database passwords, or other credentials to GitHub.
- Use different secrets for independent development environments.
- Use HTTPS in production.
- Keep JWT expiration appropriate for the application's security requirements.
- Validate JWT signatures and expiration on the backend.
- Do not log actual JWT tokens or signing secrets.
- Browser session storage is accessible to JavaScript. Protect the frontend against XSS vulnerabilities.


10. PROJECT CONFIGURATION CHECKLIST
-----------------------------------

Use this checklist when setting up the project on a new laptop.

[ ] Install compatible JDK
[ ] Install Maven
[ ] Install Node.js and npm
[ ] Install MySQL
[ ] Create Employee database
[ ] Clone GitHub repository
[ ] Configure database credentials
[ ] Generate JWT secret
[ ] Set JWT_SECRET environment variable
[ ] Restart IDE
[ ] Run backend
[ ] Run frontend
[ ] Test user registration
[ ] Test user login
[ ] Test protected employee API


------------------------------------------------------------
NOTE
------------------------------------------------------------

Keep machine-specific configuration and secrets outside the Git repository.

This README documents the local development setup. Production deployments should use a dedicated secret manager or secure environment configuration.


PROJECT TECHNOLOGY SUMMARY
--------------------------

Backend  : Java, Spring Boot, Spring Security, JWT, JPA, Hibernate
Frontend : React, TypeScript, Vite, Axios, React Router
Database : MySQL 8
Security : JWT Authentication (HS256)
Build    : Maven
