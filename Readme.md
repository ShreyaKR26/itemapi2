# Item API – Spring Boot Application

This project is a simple Spring Boot RESTful API for managing items using in-memory storage.
It is created as a sample task for the Freelance Java Developer opportunity.

---

## Tech Stack
- Java 17
- Spring Boot
- Maven
- REST API

---

## Features
- Add a new item
- Get item by ID
- Get all items
- Input validation
- In-memory data storage using ArrayList

---

## Project Structure
- controller – Handles REST API endpoints
- repository – Manages in-memory data storage
- model – Defines the Item entity

---

## API Endpoints

### 1. Add Item
**POST** `/api/items`

Request Body:
```json
{
  "id": 1,
  "name": "Laptop",
  "description": "Dell laptop",
  "price": 55000
}
