# TravelList — Full-Stack Travel Itinerary & Booking System

A full-stack web application designed to manage travel destinations, trip itineraries, activities, and day-by-day bookings using a layered RESTful architecture.

## Tech Stack
* **Backend:** Java, Spring Boot, Spring Data JPA, Hibernate, REST API
* **Frontend:** React, Vite, Axios, HTML5, CSS3
* **Database:** MySQL

## Architecture & Key Features
* **Layered Backend Structure:** Clean separation of concerns across Entity, Repository, Service, and REST Controller layers.
* **Relational Data Modeling:** Implements `@OneToMany`, `@ManyToMany`, and custom join entity relationships (`Booking` entity tracking `dayNumber` per traveler itinerary).
* **Cross-Origin API Integration:** Configured with `@CrossOrigin` controllers communicating seamlessly with a reactive Vite/React single-page interface.

## Project Structure
```text
TravelList-FullStack/
├── backend/       # Spring Boot REST API
├── frontend/      # React + Vite web interface
└── docs/          # Architecture documentation (PDF) & MySQL schema dump