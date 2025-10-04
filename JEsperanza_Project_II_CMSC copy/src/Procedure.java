/*
 * Class: CMSC203 
 * Instructor: Prof. Thai
 * Description: This class runs the program. It makes a patient
 * and three procedures, then shows their information and
 * total charges.
 * Due: 10/03/2025
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Jayden A. Esperanza
 */

public class Procedure {
	String procedureName = "", procedureDate ="", practitionerName = "";
	double charges = 0.0;
	
	public Procedure() {
		//default constructor
	}
	
	// Partial constructor
	public Procedure(String name, String date) {
		procedureName = name; 
		procedureDate = date;
	}
	//Full constructor
	public Procedure(String name, String date, String practitioner, double ch) {
		procedureName = name;
		procedureDate = date;
		practitionerName = practitioner;
		charges = ch;
	}
	// Getters and setters
	public String getPractitionerName() {
		return practitionerName;
	}
	public void setPractitionerName(String practitioner) {
		practitionerName = practitioner;
	}
	public String getProcedureDate() {
		return procedureDate;
	}
	public void setProcedureDate(String date) {
		procedureDate = date;
	}
	public String getProcedureName () {
		return procedureName;
	}
	public void setProcedureName(String name) {
		procedureName = name;
	}
	public double getCharges() {
		return charges;
	}
	public void setCharges(double ch) {
		charges = ch;
	}
	
	
	
	
	// toString from instructions
	public String toString() {
		String output = "Procedure: " + procedureName + "\t";
		output += "Date: " + procedureDate + "\t";
		output += "Practitioner: " + practitionerName + "\t";
		output += "Charges: $" + String.format("%.2f", charges);
		return output;
	}	
}