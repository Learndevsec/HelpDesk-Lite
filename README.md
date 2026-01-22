# 🛠️ HelpDesk Lite

**A "Single Source of Truth" Ticketing System for Small MSPs.**

HelpDesk Lite is designed to eliminate the chaos of managing customer requests across WhatsApp and Email. It provides a clean, self-hosted dashboard for 5–10 person teams to track, assign, and resolve tickets without the overhead of enterprise software.

---

## 🎯 The Core Value

* **Centralized Inbox:** Stop losing requests in personal WhatsApp chats.
* **Clear Ownership:** Every ticket is assigned to a specific Agent.
* **SLA Awareness:** Visual indicators show which clients need a response **now**.
* **Self-Hosted:** Full data privacy and no "per-user" monthly fees.

---

## 🏗️ Technical Stack

* **Backend:** Java 17 / Spring Boot 3 / Spring Security
* **Database:** PostgreSQL (with H2 for rapid development)
* **Frontend:** Thymeleaf / Bootstrap 5 (Responsive UI)
* **Integration:** SMTP for Email notifications; WhatsApp (Source Tracking)

---

## 📂 Project Structure

```text
helpdesk-lite/
├── src/main/java/com/helpdesk/
│   ├── config/      # Security & App Configuration
│   ├── controller/  # Web Endpoints (Dashboard, Tickets)
│   ├── model/       # Entities (User, Ticket, Client)
│   ├── repository/  # Database Access (JPA)
│   └── service/     # Business Logic (SLA, Email Logic)
├── src/main/resources/
│   ├── templates/   # UI Pages (Thymeleaf)
│   ├── static/      # CSS/JS assets
│   └── data.sql     # Initial Demo Data (Admin user)
└── README.md

```

---

## 🚀 Getting Started (MVP Build)

### 1. Prerequisites

* Java 17 or higher
* Maven 3.8+
* PostgreSQL (Production) or H2 (Development)

### 2. Launching the App

In your terminal (Codespaces or Local), run:

```bash
./mvnw spring-boot:run

```

### 3. Accessing the System

* **Web UI:** `http://localhost:8080/`
* **System Status:** `http://localhost:8080/api/v1/status`
* **Default Credentials:** * **User:** `admin@helpdesklite.com`
* **Password:** `admin123`



---

## 📅 Roadmap to "Sold"

* [x] **Day 1:** Project setup & Authentication
* [ ] **Day 2-3:** Ticket Dashboard & CRUD (Create, Read, Update, Delete)
* [ ] **Day 4:** Client Management & SLA Logic
* [ ] **Day 5:** Inbound Email Integration
* [ ] **Day 7:** Production Deployment (Docker)

---

## 🔐 Security Roles

* **ADMIN:** Can manage clients, agents, and see all tickets.
* **AGENT:** Can view and update tickets assigned to them.

## 📄 License

MIT License - Developed for MSP operational excellence.

