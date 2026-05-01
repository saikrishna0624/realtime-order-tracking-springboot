# Real-Time Order Tracking System 🚀

## 📌 Description
A backend-only real-time order tracking system built using Spring Boot, WebSocket, and MySQL. Order status updates are pushed instantly to subscribed clients without polling.

## 🛠 Tech Stack
- Java 17
- Spring Boot
- Spring Web
- WebSocket (STOMP)
- Spring Data JPA
- MySQL
- Postman (for testing)

## ⚙️ Features
- Create orders
- Update order status (PLACED → PREPARING → SHIPPED → DELIVERED)
- Real-time updates using WebSocket
- Persistent storage using MySQL

## 📡 API Endpoints

### Create Order