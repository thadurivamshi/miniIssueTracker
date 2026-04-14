# miniIssueTracker

A lightweight Spring Boot REST API for tracking issues in memory. The API supports two issue types:
- `BUG` (requires `severity`)
- `STORY`

## Tech Stack
- Java 21
- Spring Boot 3
- Maven

## Run the Application
```bash
mvn spring-boot:run
```

The service starts on the default Spring Boot port:
- `http://localhost:8080`

## Health Check
- `GET /health`

Response example:
```json
{
  "status": "UP",
  "service": "miniIssueTracker"
}
```

## Issue APIs
Base path: `/issues`

### Create Issue
- `POST /issues`

#### Create BUG request example
```json
{
  "title": "Login fails on Safari",
  "description": "User cannot login with valid credentials",
  "assignee": "alex",
  "issueType": "BUG",
  "severity": "HARD"
}
```

> Note: valid severity values in this project are `LOW`, `MEDIUM`, `HARD`.

#### Create STORY request example
```json
{
  "title": "Add dark mode",
  "description": "As a user, I want dark mode support",
  "assignee": "sam",
  "issueType": "STORY"
}
```

Validation rules:
- Only `BUG` and `STORY` are allowed.
- `severity` is required only when `issueType` is `BUG`.

### Update Issue
- `PUT /issues/{issueId}`

You can update:
- `description`
- `status`
- `assignee`

### Get All Issues
- `GET /issues`

### Filter by Status and Assignee
- `GET /issues/filter?status=OPEN&assignee=alex`

Both query params are optional.

## Status Transition Rules
Allowed transitions:
- `OPEN -> IN_PROGRESS`
- `IN_PROGRESS -> CLOSED`
- same status to same status (no-op) is allowed

All other transitions are rejected.

## Storage
Data is stored in-memory (`ConcurrentHashMap`) and is reset when the app restarts.