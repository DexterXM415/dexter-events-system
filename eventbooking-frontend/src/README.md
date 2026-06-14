# DEXTER.EVENTS : Event Booking System

A full-stack, enterprise-grade event booking and management platform. This system provides secure user authentication, real-time ticket management, and an administrative dashboard powered by MongoDB aggregation.

## 🚀 Tech Stack

**Frontend (User Interface):**
* React.js (Vite)
* LocalStorage for state and token management

**Backend (Engine & API):**
* Java Spring Boot
* Spring Security (JWT Authentication)
* RESTful API Architecture

**Database:**
* MongoDB (NoSQL)
* Aggregation Pipeline (for real-time revenue reporting)

---

## ✨ Core Features

* **Secure Authentication:** JSON Web Token (JWT) based login and registration system.
* **Dynamic Event Catalog:** Users can browse available workshops, view available seats, and check pricing.
* **Ticket Management:** Users can book events and cancel their reservations, with the UI dynamically updating to reflect changes.
* **Admin Intelligence Panel:** A protected dashboard displaying real-time revenue metrics and ticket sales cross-referenced with active events.
* **Orphaned Data Handling:** Graceful fallback UI for tickets associated with deleted or modified events.

---

## 🛠️ Installation & Setup

### Prerequisites
* Java Development Kit (JDK) 17 or higher
* Node.js & npm (Node Package Manager)
* MongoDB (Running locally on port 27017 or via MongoDB Atlas)

### 1. Backend Setup (Spring Boot)
1. Open the project root in your IDE.
2. Ensure your `application.properties` is configured to connect to your MongoDB instance:
   ```properties
   spring.data.mongodb.uri=mongodb://localhost:27017/event_booking_db