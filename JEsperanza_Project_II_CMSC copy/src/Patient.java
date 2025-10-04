/*
 * Class: CMSC203 
 * Instructor: Prof. Thai
 * Description: This class stores a patient’s personal information,
 * like their name, address, phone number, and emergency contact.
 * Due: 10/03/2025
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: Jayden Esperanza
 */

public class Patient {
	String firstName = "", middleName = "", lastName = "";
	String phoneNumber = "", emergencyName = "", emergencyPhoneNumber = "";
	String street = "", city = "", zipCode = "", state = "", country = "";
	
	public Patient() {
		//default constructor
	}
	//Partial constructor
	public Patient(String first, String middle, String last, String phoneN) {
        firstName = first;
        middleName = middle;
        lastName = last;
        phoneNumber = phoneN;
    }
	// Full constructor
	public Patient(String first, String middle, String last, String phoneN, 
		String emergencyN, String emergencyPN, String streetName, String cityName,
		String zipC, String stateName, String countryName) {
		firstName = first;
		middleName = middle;
		lastName = last;
		phoneNumber = phoneN;
		emergencyName = emergencyN;
		emergencyPhoneNumber = emergencyPN;
		street = streetName;
		city = cityName;
		zipCode = zipC;
		state = stateName;
		country = countryName;
	}
	// getters and setters
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String first) {
		firstName = first;
	}
	public String getMiddleName() {
		return middleName;
	}
	public void setMiddleName(String middle) {
		middleName = middle;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String last) {
		lastName = last;
	}
	
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber (String phoneN) {
		phoneNumber = phoneN;
	}
	public String getEmergencyName () {
		return emergencyName;
	}
	public void setEmergencyName(String emergencyN) {
		emergencyName = emergencyN;
	}
	public String getEmergencyPhoneNumber () {
		return emergencyPhoneNumber;
	}
	public void setEmergencyPhoneNumber (String emergencyPN) {
		emergencyPhoneNumber = emergencyPN;
	}
	public String getStreet () {
		return street;
	}
	public void setStreet (String streetName) {
		street = streetName;
	}
	public String getCity () {
		return city;
	}
	public void setCity(String cityName) {
		city = cityName;
	}
	public String getZipCode () {
		return zipCode;
	}
	public void setZipCode(String zipC) {
		zipCode = zipC;
	}
	public String getState() {
		return state;
	}
	public void setState(String stateName) {
		state = stateName;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String countryName) {
		country = countryName;
	}
	
	
	
	// Helper methods
	public String buildFullName() {
		return firstName + " " + middleName + " " + lastName;
	}
	public String buildAddress() {
		return street + " " + city + " " + state + " " + zipCode + " " + country;
	}
	public String buildEmergencyContact() {
		return emergencyName + " (" + emergencyPhoneNumber + ")";
	}
	// toString from instructions
	public String toString() {
		return "Patient Name: " + buildFullName() + "\nPhone Number: " + phoneNumber + "\nAddress: " + buildAddress() + "\nEmergency Contacts: " + buildEmergencyContact();
	}
}
