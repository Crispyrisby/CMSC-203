/*
Class: CMSC203 CRN 40539 
Program: Assignment 4
Instructor: Dr. Grinberg 
Summary of Description: this is a code that takes Property Management application in Java that manages multiple properties owned or managed by a company
Due Date: 07/13/2026 
Integrity Pledge: I pledge that I have completed the programming assignment independently. 
I have not copied the code from a student or any source. 
Student Name: Alex Nizeyimana 
 */

public class Property {
    private String propertyName;
    private String city;
    private double rentAmount;
    private String owner;

    // Default constructor
    public Property() {
        this.propertyName = "";
        this.city = "";
        this.rentAmount = 0.0;
        this.owner = "";
    }

    // Parameterized constructor
    public Property(String propertyName, String city, double rentAmount, String owner) {
        this.propertyName = propertyName;
        this.city = city;
        this.rentAmount = rentAmount;
        this.owner = owner;
    }

    // Copy constructor
    public Property(Property other) {
        if (other == null) {
            this.propertyName = "";
            this.city = "";
            this.rentAmount = 0.0;
            this.owner = "";
        } else {
            this.propertyName = other.propertyName;
            this.city = other.city;
            this.rentAmount = other.rentAmount;
            this.owner = other.owner;
        }
    }

    // Getters and setters
    public String getPropertyName() { return propertyName; }
    public void setPropertyName(String propertyName) { this.propertyName = propertyName; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public double getRentAmount() { return rentAmount; }
    public void setRentAmount(double rentAmount) { this.rentAmount = rentAmount; }

    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }

    @Override
    public String toString() {
        return propertyName + ", " + city + ", Rent: $" + String.format("%.2f", rentAmount)
                + ", Owner: " + owner;
    };
 }

