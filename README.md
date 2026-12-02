# 🚖 Taxi System (Console-Based)

A simple, text-based simulation of a ride-hailing (taxi) system built with **Java**. This project demonstrates core Object-Oriented Programming (OOP) principles, including encapsulation, classes, and objects.

## ✨ Features

- **Location Management:** Calculates the Euclidean distance between two coordinates (origin and destination).
- **Driver Management:** Stores driver details (name, car, plate number) and their current location.
- **Smart Plate Validation:** Ensures the license plate is exactly 8 characters long, and the 3rd character is a letter.
- **Ride Requests:** Passengers can request a ride by selecting a known location from a predefined list or entering custom coordinates.
- **Save Custom Locations:** Users can save their custom coordinates under a custom name for future rides.
- **Find Nearest Driver:** Automatically finds and assigns the closest available driver to the passenger's origin.
- **Fare Calculation:** Calculates the ride cost based on a base fare plus a rate per unit of distance.

## 📂 Project Structure

- `Location`: Handles (x, y) coordinates and distance calculations.
- `Driver`: Stores driver and vehicle information.
- `Passenger`: Stores passenger information and their route.
- `TaxiSystem`: Core system logic (manages drivers and ride requests).
- `Main`: The entry point of the application, handling user input and the console UI.

## 🛠 Prerequisites

- **Java Development Kit (JDK)** 8 or higher.
- An IDE such as **Eclipse**, IntelliJ IDEA, or VS Code.

## 🚀 How to Run

1. Clone the repository or download the project files.
2. Import the project into your IDE:
   - **Eclipse:** Go to `File > Import > General > Existing Projects into Workspace` and select the project folder.
3. Open `Main.java` and run it.
4. Follow the on-screen menu in the console to add drivers or request a ride.

## 👤 Author

- **[Your Name Here]**
