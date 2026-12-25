import java.time.LocalDate;

public class Contact {
	String name;
	String phone;
	String email;
	String address;
	String gender;
	LocalDate dob;
	int numOfContacts = 0;
	static Contact[] contacts = new Contact[100];
	StringBuilder data = new StringBuilder();

	public Contact() {

	}

	public Contact(String name, String phone, String email,String address, String gender, LocalDate dob) {

		    this.name = name;
		    this.phone = phone;
		    this.email = email;
		    this.address = address;
		    this.gender = gender;
		    this.dob = dob;
	}

	public String toString() {

	    return "\nName: " + name +
	           "\nPhone: " + phone +
	           "\nEmail: " + email +
	           "\nAddress: " + address +
	           "\nGender: " + gender +
	           "\nDOB: " + dob;
	}

	public void setName(String name) {
		this.name = name;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public void setDob(LocalDate dob) {
		this.dob = dob;
	}

}
