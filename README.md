# HVAC Project Management System

## Student Information

- Name: Jacob Segura
- Course: BDA 552
- University: Texas A&M University-Texarkana
- Semester: Fall 2026

## Project Overview

The HVAC Project Management System is a Java application designed to help organize and manage HVAC construction and refrigeration projects.

The idea for this project came from my experience working as an HVAC superintendent. Managing employees, materials, equipment, and work orders is an important part of completing projects successfully.

## System Features

- Create and manage multiple HVAC projects.
- Search for existing projects.
- Update project statuses.
- Add and manage employee information.
- Assign employees to projects.
- Create and assign work orders.
- Search and update work orders.
- Track materials and quantities.
- Track equipment and installation statuses.
- Save and load project information.
- Validate user input.

## Technologies Used

- Java
- Eclipse IDE
- GitHub
- ArrayList
- Scanner
- Object-Oriented Programming
- Java Serialization
- File Input and Output

## Project Structure

| File | Description |
| --- | --- |
| Main.java | Main application and interactive menu |
| Project.java | Manages project information |
| Employee.java | Manages employee information |
| WorkOrder.java | Manages work orders |
| Material.java | Tracks materials and quantities |
| Equipment.java | Tracks HVAC equipment |
| DataStorage.java | Saves and loads application data |

## How to Run the Application

1. Download the Java source files.
2. Open Eclipse IDE.
3. Create a new Java project.
4. Add all seven Java files to the src folder.
5. Open Main.java.
6. Select Run As Java Application.
7. Follow the instructions displayed in the console.

## Data Storage

The application uses Java serialization to save information in a local file named hvac_data.dat.

Saved information is loaded when the application starts. Users can save their information through the menu or by selecting the exit option.

## Current Limitations

- The application uses a console-based interface.
- Information is stored locally instead of in a database.
- The application does not support multiple users.
- Status values are entered manually.

## Future Improvements

- Develop a graphical user interface.
- Connect the application to a MySQL database.
- Add project cost tracking.
- Add employee work hours.
- Generate daily project reports.
- Add user accounts and login functionality.

## Conclusion

This project demonstrates how Java programming and object-oriented programming can be applied to real-world HVAC project management. The system provides a centralized way to organize project information, employee assignments, work orders, materials, and equipment.
