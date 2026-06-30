/* 
Class: CMSC203 CRN 40539 

Program: Assignment 2 

Instructor: Dr. Grinberg 

Summary of Description: The code has 3 methods that manages patient data and medical procedures. It gives the procedure, the date of the procedure, the name of patient and doctor, the charge, the patient personal information. 

Due Date: 6/29/26  

Integrity Pledge: I pledge that I have completed the programming assignment independently. 

I have not copied the code from a student or any source. 

Student Name: Alex Nizeyimana 

*/ 
public class Patient 
{
	//Different fields for the different data
    String firstName;
    String middleName;
    String lastName;
    String streetAddress;
    String city;
    String state;
    String zipCode;
    String phoneNumber;
    String emergencyContactName;
    String emergencyContactPhone;

    // No-arg constructor
    public Patient() 
    {
        this.firstName = "";
        this.middleName = "";
        this.lastName = "";
        this.streetAddress = "";
        this.city = "";
        this.state = "";
        this.zipCode = "";
        this.phoneNumber = "";
        this.emergencyContactName = "";
        this.emergencyContactPhone = "";
    }

    // Constructor with name only
    public Patient(String first, String middle, String last) 
    {
        this.firstName = first;
        this.middleName = middle;
        this.lastName = last;
    }

    // Full constructor
    public Patient(String first, String middle, String last, String address, String city,
    String state, String zip, String phone, String emergencyName, String emergencyPhone)
    {
        this.firstName = first;
        this.middleName = middle;
        this.lastName = last;
        this.streetAddress = address;
        this.city = city;
        this.state = state;
        this.zipCode = zip;
        this.phoneNumber = phone;
        this.emergencyContactName = emergencyName;
        this.emergencyContactPhone = emergencyPhone;
    }

    // Getters and Setters
    public void setFirstName(String first) 
    {
    	this.firstName = first; 
    }
    public String getFirstName() { return firstName; }
    
    public void setMiddleName(String middle) 
    {
    	this.middleName = middle; 
    }
    public String getMiddleName() { return middleName; }
    
    public void setLastName(String last) 
    { 
    	this.lastName = last;
    }
    public String getLastName() { return lastName; }
    
    public void setStreetAddress(String address) 
    { 
    	this.streetAddress = address;
    }
    public String getStreetAddress() { return streetAddress; }
    
    public void setCity(String cityN)
    {
    	this.city = cityN;
    }
    public String getCity() { return city; }
    
    public void setState(String stateN) 
    { 
    	this.state = stateN;
    }
    public String getState() { return state; }
    
    public void setZipCode(String zip) 
    { 
    	this.zipCode = zip; 
    }
    public String getZipCode() { return zipCode; }
    
    public void setPhoneNumber(String phone)
    {
    	this.phoneNumber = phone; 
    }
    public String getPhoneNumber() { return phoneNumber; }
    
    public void setEmergencyContactName(String emergencyName)
    { 
    	this.emergencyContactName = emergencyName;
    }
    public String getEmergencyContactName() { return emergencyContactName; }
    
    public void setEmergencyContactPhone(String emergencyPhone) 
    { 
    	this.emergencyContactPhone = emergencyPhone;
    }
    public String getEmergencyContactPhone() { return emergencyContactPhone; }
    

    public String buildFullName() {
        return firstName + " " + middleName + " " + lastName;
    }

    public String buildAddress() {
        return streetAddress + " " + city + ", " + state + ", " + zipCode;
    }

    public String buildEmergencyContact() {
        return emergencyContactName + " (" + emergencyContactPhone + ")";
    }
    
    @Override
   public String toString()
   {
	   String display = "\tName: " + buildFullName() +
			   "\n\tAddress: " + buildAddress() +
			   "\n\tPhone Number: " + phoneNumber  +
			   "\n\tEmergency Contact: " + buildEmergencyContact();
	   return display;
   }
}
