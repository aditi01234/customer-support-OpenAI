# Customer Support Assistant – AI Powered Spring Boot Backend

This project is a **Customer Support Assistant OpenAI API** built using Spring Boot that demonstrates how AI can be integrated into a backend system to help customer support teams process complaints faster and more efficiently.

The system uses AI to:
- Summarize customer complaints
- Correct grammar of customer complaints before assigning them to agents

The AI integration is designed in a clean, extensible way and supports:
- Real AI using OpenAI APIs
- Mock AI fallback when OpenAI is unavailable or quota is exhausted

This ensures the application is always functional and demonstrates production-grade backend design.

## Problem Statement
Customer support teams often receive:
- Long complaints
- Poorly structured text
- Grammatically incorrect messages

This increases processing time and slows down ticket resolution.

This application:
- Uses AI to summarize complaints
- Cleans and corrects grammar
- Makes complaints easier for support agents to understand quickly

## Architecture Overview
Client → Controller → Service → AI Client → (OpenAI / Mock)

The AI layer is abstracted using an interface so real AI providers can be
replaced or mocked without affecting business logic.

Controller

↓

Service (Fallback logic)

↓

AiClient (OpenAI / Mock)

--- 

Key design principles:
- Clean separation of layers
- AI treated as an external dependency
- Interface-based abstraction
- Graceful fallback mechanism
- Production-ready exception handling

## Technologies Used

- Java 17
- Spring Boot
- Spring Web
- Bean Validation
- Lombok
- REST APIs
- OpenAI API (optional, real AI)
- Postman for API testing

## AI Service Integration

### Primary AI:
- **OpenAI API** (Chat Completion API)
- **Model:** `gpt-4o-mini`

### Fallback AI:
- **MockAiClient**
- Returns deterministic, simulated AI responses
- Used when:
    - OpenAI quota is exhausted
    - Network issues occur
    - Billing is not enabled

This makes the system resilient and suitable for demo & development.

---

## Setup Instructions
### 1. Prerequisites
- Java 17+
- Maven
- Git
- (Optional) OpenAI API Key

### 2. Clone the Repository
```
git clone https://github.com/aditi01234/customer-support-OpenAI.git
cd customer-support-OpenAI
```
### 3. Configure OpenAI (Optional)

If you want real AI responses:

Edit `application.properties:`
    
    openai.api.key=sk-your-real-api-key

If you don’t want to use OpenAI:

- The system will automatically use Mock AI fallback.

### 4. Build and Run
    mvn clean install
    mvn spring-boot:run


Application will start at:

    http://localhost:8080

---

## API Endpoint
Base URL:
    
    /api/support/complaint

## Sample Request / Response
### 1. Summarize Complaint

POST 

    /api/support/complaint/summarize

Request:

    {
    "text": "The product was delivered late and the support team did not respond properly even after several follow ups."
    }


Response (OpenAI available):

    {
    "originalText": "...",
    "aiResponse": "The customer is unhappy due to delayed delivery and poor support response.",
    "type": "SUMMARY_OPENAI"
    }


Response (Fallback Mock):

    {
    "originalText": "...",
    "aiResponse": "Customer is complaining about delayed delivery and poor support response.",
    "type": "SUMMARY_MOCK"
    }

### 2. Grammar Correction

POST

    /api/support/complaint/grammar

Request:

    {
    "text": "product delivered late and support not responding properly"
    }

Response (OpenAI available):

    {
    "originalText": "...",
    "aiResponse": "The customer is upset because their order was delayed and support did not respond promptly.",
    "type": "GRAMMAR_OPENAI"
    }

Response (Fallback Mock):

    {
    "originalText": "...",
    "aiResponse": "The product was delivered late and the support team did not respond properly.",
    "type": "GRAMMAR_MOCK"
    }
---
## Validation
- Text must not be empty
- Length: 10–5000 characters
- Invalid input → 400 Bad Request

## Error Handling
- OpenAI failure → automatic fallback to Mock AI
- Other errors → handled globally using RestControllerAdvice

## Design Decisions

- **AI is treated like any external service**
- Easy to replace OpenAI with any other AI provider
- Interface-based abstraction
- Clean layered architecture
- Mock fallback ensures:
  - No dependency on billing for demo 
  - System stability 
  - Graceful degradation

