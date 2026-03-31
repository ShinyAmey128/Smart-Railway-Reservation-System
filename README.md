read me file 
Student Information
Student Name: Amey Sonkhaskar
Registration Number: 24BAI10256
Program: B.Tech Computer Science and Engineering
Specialization: artificial intelligence and machine learning
University: VIT Bhopal University
Course: JAVA

***** Project Overview *****

A Smart Railway Reservation System (SRRS), which is designed to work in a manner similar to a real-world railway ticket booking system.

The SRRS provides functionality for booking train tickets, as well as cancelling and viewing previously booked train tickets. The system maintains real-time availability of seats on each train and is implemented following the core principles of Object-Oriented Programming (OOP); it demonstrates an example of good, modular, object-oriented (OO) design and makes use of standard Java Collections Framework (ArrayList, HashMap) for fast data storage and retrieval and efficient memory usage.

Highlighted Characteristics
Live Train Status: The system displays all currently operating trains, including real-time seat counts and ticket prices.

Seamless Booking: The user can book a ticket for any currently operating train; once booked, the system automatically updates the associated seat availability.

Instant Cancellations: A customer can instantly cancel a previously booked ticket based on the name of the customer and automatically have that seat available again.

Bookings Dashboard: The user has the ability to view a list of all passengers who have previously booked tickets with the system.

Interactive User Interface (UI): The console-based user interface is interactive due to the built-in Java Scanner class, which allows for seamless interaction between users and the system.

System Algorithm (Workflow)
1. System Initialization
The system pre-loads the train data, including : Train Number , Train Name , Number of seats available per train and Price for each ticket.

2. Main Menu Navigation
The user is given access to an interactive main menu where they can select from the following options: View Trains, Book Ticket

3. Execution of User Operations
User Operation Implementation

View Trains - Iterates through a hashmap to list all of the data ('trains' - or scheduled, upcoming, reserved, etc.) for each train in the system.

Book Ticket - After user inputs the customer name and the train number, checks if there are seats available (greater than zero); If available, saves the booking information to an arraylist and decreases the number of seats on the train.

Cancel Ticket - Iterates through the booked tickets to find the customer Name, and deletes their record, and increases the number of seats to be reserved on the train when the Ticket is deleted.

View Bookings - Displays on the Console all of the active records currently existing in the system.

Exit Exit Java VM Cleanly

Tech Tools/Technologies Name Used 
Programming Language = Java (JDK v8 or greater)

Core Concepts (OC): OOP; Encapsulation.

Data Structure & Collections Framework (Hashmap - O(1) lookup for a Train; ArrayList - Dynamic Storage of Bookings).

Development Environment: Visual Studio Code or any IDE; Command Line or Terminal.

-> Technologies Used

Language: Java

Concepts: Object-Oriented Programming (OOP), Collections Framework

Tools:VS Code


-> How to Run

Open your terminal or preferred Java IDE.

Ensure you have the Java compiler (javac) installed on your system.

Save the source code in a single file named MainSystem.java.

Compile the code using the following command:

javac MainSystem.java


->Compile and run application:

java MainSystem


Sample Output
=== SMART RAILWAY RESERVATION SYSTEM ===
1. View Trains
2. Book Ticket
3. Cancel Ticket
4. View Bookings
5. Exit
Enter your choice: 1

Available Trains:
101 - Chennai Express | Seats: 50 | Price: ₹450.00
202 - Delhi SuperFast | Seats: 60 | Price: ₹600.00
303 - Bangalore Mail  | Seats: 40 | Price: ₹350.00