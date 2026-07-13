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

public class ManagementCompany {
    private String name;
    private String taxId;

    private Property[] properties; // fixed-size array
    private int propertyCount;

    public static final int MAX_PROPERTIES = 5;

    // Parameterized constructor
    public ManagementCompany(String name, String taxId) {
        this.name = name;
        this.taxId = taxId;
        this.properties = new Property[MAX_PROPERTIES];
        this.propertyCount = 0;
    }

    // Copy constructor (deep copy)
    public ManagementCompany(ManagementCompany other) {
        if (other == null) {
            this.name = "";
            this.taxId = "";
            this.properties = new Property[MAX_PROPERTIES];
            this.propertyCount = 0;
            return;
        }

        this.name = other.name;
        this.taxId = other.taxId;

        this.properties = new Property[MAX_PROPERTIES];
        this.propertyCount = other.propertyCount;

        for (int i = 0; i < other.propertyCount; i++) {
            this.properties[i] = (other.properties[i] == null) ? null : new Property(other.properties[i]);
        }
    }

    // Adds a property to the array (copy into the array)
    // Returns index on success, -1 if full, -2 if null
    public int addProperty(Property p) {
        if (p == null) return -2;
        if (propertyCount >= properties.length) return -1;

        properties[propertyCount] = new Property(p); // copy into internal array
        return propertyCount++;
    }

    public double totalRent() {
        double sum = 0.0;
        for (int i = 0; i < propertyCount; i++) {
            if (properties[i] != null) sum += properties[i].getRentAmount();
        }
        return sum;
    }

    public int getPropertyCount() {
        return propertyCount;
    }

    // Used by your test for deep-copy reference inequality checks
    public Property getProperty(int index) {
        if (index < 0 || index >= propertyCount) return null;
        return properties[index];
    }

    public String getName() {
        return name;
    }

    public String getTaxId() {
        return taxId;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Management Company: ").append(name)
          .append("(Tax ID:").append(taxId)
          .append(")\n")
          .append("Properties: ")
          .append("\n");

        for (int i = 0; i < propertyCount; i++) {
            sb.append(" ").append(i).append(":").append(properties[i]).append("\n");
        }
        return sb.toString();
    }
}
 