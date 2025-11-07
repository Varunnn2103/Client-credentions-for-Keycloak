# Client-Credentials for Keycloak

This repository contains sample code for implementing the Client Credentials flow using Keycloak. It includes two modules:

- **ResourceServer** – A secured REST API service.
- **ResourceClient** – A client application that obtains a token from Keycloak using client credentials and accesses the ResourceServer.

---

## Table of Contents

- [Features](#features)  
- [Technologies](#technologies)  
- [Architecture](#architecture)  
- [Getting Started](#getting-started)  
- [Configuration](#configuration)  
- [Usage](#usage)  
- [Future Enhancements](#future-enhancements)  
- [License](#license)  

---

## Features

- Demonstrates OAuth 2.0 Client Credentials grant type  
- Integration of Keycloak as Authorization Server  
- Secure ResourceServer validated by tokens  
- Clean modular structure for learning and extension  

---

## Technologies

- Java  
- Spring Boot  
- Spring Security OAuth2  
- Keycloak (Authorization Server)  
- Maven  

---

## Architecture

+----------------------+
|    ResourceClient    |
|  (Requests Token)    |
+----------+-----------+
           |
       1. Client Credentials
           |
           v
+----------------------+
|  Keycloak Server     |
| (Auth / Token Issuer)|
+----------+-----------+
           |
       2. Access Token
           |
           v
+----------------------+
|   ResourceServer     |
| (Protected API)      |
+----------------------+


yaml
Copy code

- The ResourceClient requests a token using its client credentials.  
- The ResourceServer validates that token to allow access to protected endpoints.  
- Both modules are included for full end-to-end demonstration.  

---

## Getting Started

### Prerequisites  
- Java 17 (or the version your project uses)  
- Maven  
- Keycloak server installed or available (locally or remote)  
- Git  

### Clone the repository  
```bash

git clone https://github.com/Varunnn2103/Client-credentions-for-Keycloak.git
cd Client-credentions-for-Keycloak
Configure Keycloak
Create a realm (e.g., demo‐realm)

Create a client (e.g., resource‐client) with Client Credentials flow enabled

Set the client’s Service Account role and assign a role that the ResourceServer requires (e.g., ROLE_API_USER)

Create a confidential client for the ResourceServer (if using separate client) and configure its settings

Note the following values:

auth-server-url

realm

client-id and client-secret

Configure the applications
In each module (ResourceServer, ResourceClient), open src/main/resources/application.properties (or .yml) and configure:

properties
Copy code
keycloak.auth-server-url=<KEYCLOAK_URL>
keycloak.realm=<REALM>
keycloak.resource=<CLIENT_ID>
keycloak.credentials.secret=<CLIENT_SECRET>
Additionally specify the URL of the ResourceServer and token endpoint if needed.

Build & Run
bash
Copy code
mvn clean install
cd ResourceServer && mvn spring-boot:run  # Launch API server first
cd ../ResourceClient && mvn spring-boot:run  # Launch client
Usage
Once both services are running:

The ResourceClient obtains an access token via Client Credentials.

That token is used to call a protected endpoint on the ResourceServer.

The ResourceServer checks the token’s validity and scopes/roles and returns a successful response or error.

You can test with cURL or Postman:

bash
Copy code
# Get token
curl -X POST 'https://<KEYCLOAK_URL>/realms/<REALM>/protocol/openid-connect/token' \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d 'grant_type=client_credentials&client_id=<CLIENT_ID>&client_secret=<CLIENT_SECRET>'

# Use token
curl -H "Authorization: Bearer <ACCESS_TOKEN>" \
  https://localhost:8081/api/protected
Replace <ACCESS_TOKEN> with the token value received, adapt URL and ports accordingly.


---
###Future Enhancements

Add user-based flows (Authorization Code, Implicit)

Introduce refresh tokens and token revocation

Use Docker and docker-compose for full stack

Improve security with scopes and fine-grained policies

Add CI/CD annotations and tests

---

###License

This project is provided for learning and demonstration purposes. Use freely under the terms of the MIT License.


