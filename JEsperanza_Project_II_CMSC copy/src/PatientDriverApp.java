/*
 * Class: CMSC203 
 * Instructor: Prof. Thai
 * Description: This class stores information about a medical procedure, like its name, 
 * date, practitioner, and cost.
 * Due: 10/03/2025
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Jayden A. Esperanza
 */

import java.util.Scanner;

public class PatientDriverApp {
	
	public static void displayPatient(Patient pat) {
		System.out.println(pat.toString());
	}
	public static void displayProcedure (Procedure pro) {
		System.out.println(pro.toString());
	}
	
	public static double calculateTotalCharges(Procedure option1, Procedure option2, Procedure option3) {
		return option1.getCharges() + option2.getCharges() + option3.getCharges();
	}
	
	public static void main(String[] args) {
		
		Scanner keyboard = new Scanner(System.in);
	
		// Input for patient info
		System.out.println("What is the patients first name: ");
		String first = keyboard.nextLine();
		System.out.println("What is the patients middle name: ");
		String middle = keyboard.nextLine();
		System.out.println("What is the patients last name: ");
		String last = keyboard.nextLine();
		System.out.println("What is the patients street address: ");
		String street = keyboard.nextLine();
		System.out.println("What city does the patient live in: ");
		String city = keyboard.nextLine();
		System.out.println("What state does the patient live in: ");
		String state = keyboard.nextLine();
		System.out.println("What is the patients zip code: ");
		String zipC = keyboard.nextLine();
	
		System.out.println("In what Country is the patient located in? : ");
		String countryName = keyboard.nextLine();
	
		System.out.println("What is the patients phone number: ");
		String phoneN = keyboard.nextLine();
		System.out.println("What is the name of the patients emergency contact: ");
		String emergencyN = keyboard.nextLine();
		System.out.println("What is the emergency contact's phone number: ");
		String emergencyPN = keyboard.nextLine();
		
		Patient patient = new Patient(first, middle, last, street, city, state, zipC, countryName, emergencyN, emergencyPN, phoneN);

		// Output for patient info
		System.out.println("\nPatient Information:");
		
		System.out.println(patient.toString());
    
		Procedure option1 = new Procedure("Physical Exam\n", "10/01/2025\n", "Dr. Irvine\n", 1.23);
		Procedure option2 = new Procedure("X-Ray\n", "10/02/2025\n", "Dr. Jamison\n", 1.23);
		Procedure option3 = new Procedure("Blood Test\n", "10/03/2025\n", "Dr. Smith\n", 1.23);
	
    	System.out.println("\n\t" + option1.toString());
    	System.out.println("\n\t" + option2.toString());
    	System.out.println("\n\t" + option3.toString());
    
    	double total = option1.getCharges() + option2.getCharges() + option3.getCharges();
    	System.out.println("\nTotal Charges: $" + String.format("%,.2f\n\n", total));
    
    	keyboard.close();
    
    	System.out.println("Student Name: Jayden Esperanza");
    	System.out.println("MC#: M21199371");
    	System.out.println("Due Date: 10/03/2025");

	}
}
