# Hotel Reservation System

## Overview

The Hotel Reservation System is a Java-based console application that simulates real-world hotel booking operations. It is built using Object-Oriented Programming principles and includes persistent data storage, allowing booking records to be saved and retrieved across sessions.

The system provides an interactive menu-driven interface for managing hotel room reservations efficiently.

---

## Features

* View available hotel rooms
* Book rooms with customer details
* Cancel existing reservations
* View all confirmed bookings
* Room categories:

  * Standard
  * Deluxe
  * Suite
* Payment confirmation simulation
* Persistent data storage for bookings
* Automatic room availability updates
* Input validation for reliable user interaction

---

## Technologies Used

* Java (JDK 8+)
* Object-Oriented Programming (OOP)
* File Handling
* ArrayList Collection Framework
* Scanner Class
* Console-based Application Design

---

## Project Structure

```text id="kq9m2p"
HotelReservationSystem/
│
├── Room.java
├── Booking.java
├── HotelReservationSystem.java
└── README.md
```

---

## How It Works

1. The system initializes predefined hotel rooms.
2. The user selects an option from the menu.
3. Based on user input:

   * Available rooms are displayed
   * Bookings are created with confirmation
   * Reservations can be cancelled
   * All bookings can be viewed
4. Room availability updates automatically after each action.
5. Booking data is stored persistently, so records remain available even after restarting the program.

---

## Menu Options

```
1. View Rooms
2. Book Room
3. Cancel Booking
4. View Bookings
5. Exit
```

---

## Sample Output

```
===== HOTEL SYSTEM =====
1. View Rooms
2. Book Room
3. Cancel Booking
4. View Bookings
5. Exit

Enter choice: 2

Enter Name: Ali
Enter Room Number: 201
Confirm payment (yes/no): yes

Booking Successful
```

---

## Key Learning Outcomes

This project demonstrates:

* Object-Oriented Programming (OOP) principles
* Class design and encapsulation
* ArrayList data handling
* File handling and persistent storage
* Input validation techniques
* Menu-driven application development
* Real-world system simulation

---

## Future Enhancements

* Admin and user login system
* Booking ID generation
* Date-based reservations (check-in/check-out system)
* Room search and filtering by category
* GUI version using JavaFX or Swing
* Database integration for scalability

---

## Author

Developed as a Java OOP project to demonstrate real-world system design, data persistence, and software engineering fundamentals.
