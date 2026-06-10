# Event-Driven Notification Engine

## Overview

This project is an event-driven notification system built using Spring Boot, Apache Kafka, PostgreSQL, and Docker.

The objective was to design a scalable backend capable of processing different types of financial events and routing notifications through multiple delivery channels based on user preferences.

Instead of directly sending notifications from the application, events are published to Kafka and processed asynchronously by consumers. This approach improves scalability, reliability, and fault tolerance.

---

## Features

* Event-driven architecture using Apache Kafka
* Multi-channel notification delivery

  * Email
  * SMS
  * Push Notifications
  * In-App Notifications
* User preference management
* Template-based notification generation
* Retry mechanism for failed notifications
* Dead Letter Queue (DLQ) handling
* Delivery logging and tracking
* Basic analytics APIs
* DND (Do Not Disturb) support
* Frequency capping
* Quiet hours enforcement

---

## System Flow

1. A notification request is received through the REST API.
2. The event is published to a Kafka topic.
3. A Kafka consumer processes the event.
4. User preferences and notification rules are evaluated.
5. A notification template is generated.
6. The notification is routed to the appropriate delivery channel.
7. Delivery status is recorded in PostgreSQL.
8. Failed deliveries are retried and eventually moved to a Dead Letter Queue if retries are exhausted.

---

## Technology Stack

Backend:

* Java
* Spring Boot

Messaging:

* Apache Kafka

Database:

* PostgreSQL

Containerization:

* Docker
* Docker Compose

---

## Database Entities

### UserPreference

Stores channel preferences and notification settings for each user.

### NotificationLog

Stores notification delivery history, status, channel information, and timestamps.

---

## Reliability Features

### Retry Mechanism

Failed notifications are retried before being marked as failed.

### Dead Letter Queue

Messages that cannot be processed successfully after retries are routed to a dedicated DLQ for further inspection.

### Frequency Capping

Prevents excessive notifications from being sent to users.

### Quiet Hours

Blocks notifications during configured quiet periods.

---

## Analytics

The system maintains notification logs that can be used to generate:

* Total notifications sent
* Successful deliveries
* Failed deliveries
* Channel-wise distribution
* Event-wise statistics

---

## Future Improvements

* WhatsApp integration
* Localization support
* Redis-based rate limiting
* Real email and SMS providers
* Administrative dashboard

---

## Author

Aritra Guha

Built as part of my exploration of event-driven backend systems, distributed messaging, and scalable notification architectures.
