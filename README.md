📘 Java Lab Assignment 3
Exception Handling, Multithreading, and Wrapper Classes
Enhanced Student Management System
📌 Project Overview

This assignment enhances the Student Management System by integrating:

Exception Handling (try–catch–finally)

Custom Exceptions (StudentNotFoundException)

Multithreading to simulate loading and improve responsiveness

Wrapper Classes (Integer, Double) with autoboxing & unboxing

Validation for safe input handling

The system allows adding, searching, updating, and viewing student records while ensuring reliability and responsiveness.

🧱 Key Concepts Implemented
✔ 1. Exception Handling

Input validation using try–catch

finally block for guaranteed message output

Custom exception:

class StudentNotFoundException extends Exception

✔ 2. Multithreading

A loading animation is simulated using a thread:

class Loader implements Runnable


Used to simulate:

Loading.....

✔ 3. Wrapper Classes & Autoboxing

Uses Integer for roll numbers

Uses Double for marks

Uses HashMap<Integer, Student> to store data

Automatic conversion between primitive and wrapper types

✔ 4. Data Validation

Roll number must be a valid integer

Name, email, and course cannot be empty

Marks must be between 0 and 100

📂 Files in This Project
File Name	Description
StudentManagementSystem3.java	Full implementation (single-file version)
README.md	Project documentation
▶️ How to Run the Program
1. Compile
javac StudentManagementSystem3.java

2. Run
java StudentManagementSystem3

📝 Sample Input
Enter Roll No (Integer): 102
Enter Name: Karan
Enter Email: karan@mail.com
Enter Course: BCA
Enter Marks: 77.5

📤 Sample Output
Loading.....
Roll No: 102
Name: Karan
Email: karan@mail.com
Course: BCA
Marks: 77.5
Grade: B
Program execution completed.

🎯 Learning Outcomes

After completing this lab, you should be able to:

Implement robust exception handling

Create and use custom exceptions

Use multithreading for background tasks

Apply wrapper classes for data conversions

Build safer and more responsive applications

🛠 Technologies Used

Java 8+

Multithreading (Thread, Runnable)

Exception Handling

Wrapper Classes

Data Structures (HashMap)

🧑‍💻 Author

Sabir Ali
Java Programming Lab — Assignment 3
