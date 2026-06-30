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
public class Procedure 
{
    String procedureName;
    String procedureDate;
    String practitionerName;
    double procedureCharge;

    // No-arg constructor
    public Procedure() {
        procedureName = "";
        procedureDate = "";
        practitionerName = "";
        procedureCharge = 0.0;
    }

    // Constructor that initializes the procedure's name and date
    public Procedure(String ProcedureN, String ProcedureD) {
        this();
        this.procedureName = ProcedureN;
        this.procedureDate = ProcedureD;
        practitionerName = "";
        procedureCharge= 0.0;
        
    }

    // Full constructor
    public Procedure(String ProcedureN, String ProcedureD, String practitioner, double charge) {
        this.procedureName = ProcedureN;
        this.procedureDate = ProcedureD;
        this.practitionerName = practitioner;
        this.procedureCharge = charge;
    }

    // Getters and Setters 
    public String getProcedureName() {return procedureName;}
    public void setProcedureName(String procedure) 
    { 
    	this.procedureName= procedure; 
    }
    
    public String getProcedureDate() { return procedureDate; }
    public void setProcedureDate(String date) 
    { 
    	this.procedureDate = date; 
    }
    
    public String getPractitionerName() { return practitionerName; }
    public void setPractitionerName(String pratitioner) 
    { 
    	this.practitionerName = pratitioner;
    }
    
    public double getProcedureCharge() { return procedureCharge; }
    public void setProcedureCharge(double Charge) 
    { 
    	this.procedureCharge = Charge; 
    }
    @Override
    public String toString() {
        return "\n\tProcedure: " + procedureName + "\n\tProcedureDate: " + procedureDate +
        		"\n\tPractitionerName:  " + practitionerName +
                "\n\tProcedureCharge=" + procedureCharge;
    }
}
