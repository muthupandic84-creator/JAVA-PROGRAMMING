# CSA09 – Assignment 1: Object-Oriented System Design and Implementation

**Student:** Muthupandi C  
**Register Number:** 192565037  
**Course:** Programming in Java (CSA09)  
**Institution:** SIMATS Engineering

## Requirements
- JDK 17 or later
- Terminal / command prompt

## Compile
From the project root:
```bash
javac -d out $(find src -name "*.java")
```
On Windows PowerShell:
```powershell
Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName } | Set-Content sources.txt
javac -d out @sources.txt
```

## Run
```bash
java -cp out healthcentre.app.HealthCentreApp
```

## Expected sample output
```text
Community Health-Centre System
Appointment allocated: true
Appointment number: 1
Next patient: Ravi
Bill amount: Rs. 225.00
Payment status: PAID
Remaining queue: 2
```

## Project structure
- `src/healthcentre/model`: domain classes and interfaces
- `src/healthcentre/service`: appointment and queue services
- `src/healthcentre/app`: application entry point
- `Assignment_Report.docx`: answers, diagrams, pseudocode and testing discussion

The application is an educational prototype. Date/time values are represented as strings for clarity; a production system should use `LocalDateTime`, persistent storage, authentication and concurrency-safe booking.
