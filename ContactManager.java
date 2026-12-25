import java.time.LocalDate;
import java.io.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.*;


public class ContactManager {
	String name;
	String phone;
	String email;
	String address;
	String gender;
	LocalDate dob;
	int numOfContacts = 0;
	Contact[] contacts = new Contact[100];
	Tag t = new Tag();

	public void contactMenu() {
		

		try {

			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

			File file = new File("Contacts.xml");

			StringBuilder data = new StringBuilder();

			if(file.exists()) {

				BufferedReader bfis = new BufferedReader(new FileReader(file));

				String line;

				while((line = bfis.readLine()) != null) {
					data.append(line);
				}
				// System.out.println(data);

				Tag root = t.RecursiveExtraction(data.toString(),null);
				// System.out.println(root);
				if(root != null) {
					// System.out.println("a");
					// printVector(root.children);
					for(Tag contact: root.children) {
						// System.out.println(contact);
						// printVector(contact.children);

						Contact c = new Contact();
						for(Tag attr: contact.children) {
							String attrName = attr.tagName;
							String content = attr.content;
							// System.out.println(attrName + " - " + content);

							switch(attrName) {
								case "name" :{
									c.setName(content);
									break;
								}
								case "phone" :{
									c.setPhone(content);
									break;
								}
								case "email" :{
									c.setEmail(content);
									break;
								}
								case "address" :{
									c.setAddress(content);
									break;
								}
								case "gender" :{
									c.setGender(content);
									break;
								}
								case "dob" :{
									c.setDob(LocalDate.parse(content));
									break;
								}
							}
						}
						contacts[numOfContacts] = c;
						numOfContacts++;
					}
			}

		}
				
			
			

			while(true) {

                System.out.println("\n====== CONTACT MANAGEMENT SYSTEM ======");
                System.out.println("1. Create Contact");
                System.out.println("2. Search Contact");
                System.out.println("3. Update Contact");
                System.out.println("4. Display Contact");
                System.out.println("5. Delete Contact");
                System.out.println("6. Exit");

                System.out.println("Enter your Option:");

                int option = Integer.parseInt(br.readLine());
                boolean search_found = false;

                switch(option) {

                    case 1: {

                        System.out.println("Enter Contact Name:");
                        name = br.readLine();

                        System.out.println("Enter Phone Number:");
                        phone = br.readLine();
                        if(!ValidatePhoneNumber(phone)) {
                        	System.out.println("Invalid Phone Number");
                     		break;
                        }
                        if(!UniquePhoneNumber(phone)) {
                        	System.out.println("Phone number already exists");
                        	break;
                        }


                        System.out.println("Enter Email");
                        email = br.readLine();
                        if(!ValidateEmail(email)) {
                        	System.out.println("Invalid Email");
                        	break;
                        }
                        if(!UniqueEmail(email)) {
                        	System.out.println("Email already exists");
                        	break;
                        }


                        System.out.println("Enter Address:");
                        address = br.readLine();

                        System.out.println("Enter Gender:");
                        gender = br.readLine();

                        System.out.println("Enter Date of Birth:");
                        LocalDate dob = LocalDate.parse(br.readLine());

                        contacts[numOfContacts] = new Contact(name,phone,email,address,gender,dob);
                        numOfContacts++;

                        System.out.println("Contact Added Successfully");

                        break;
                    }    

                    case 2: {

                    	System.out.println("\nChoose the attribute you want to use for searching :");
			            System.out.println("1. Name");
			            System.out.println("2. Phone Number");
			            System.out.println("3. Email");

			            int attributeNo = Integer.parseInt(br.readLine());

			            if(attributeNo == 1) {
			            	System.out.println("Enter Contact Name to Search:");
                        	String search_name = br.readLine();

                        	search_found = false;

                        	for(int i=0;i<numOfContacts;i++){
                            	if(contacts[i] != null && contacts[i].name.equals(search_name)) {

	                                System.out.println("\nContact Found:");
	                                System.out.println(contacts[i]);

	                                search_found = true;
	                                break;
	                            }
                        	}
			            }
			            else if(attributeNo == 2) {
			            	System.out.println("Enter Phone Number to Search:");
	                        String search_phone = br.readLine();

	                        if(ValidatePhoneNumber(search_phone)) {
	                        	search_found = false;

	                        	for(int i=0;i<numOfContacts;i++){
	                            	if(contacts[i] != null && contacts[i].phone.equals(search_phone)) {

		                                System.out.println("\nContact Found:");
		                                System.out.println(contacts[i]);

		                                search_found = true;
		                                break;
		                            }
	                        	}
	                        }
	                        else {
	                        	System.out.println("Invalid Phone Number");
	                        }

	                        
			            }
			            else if(attributeNo == 3) {
			            	System.out.println("Enter Email to Search:");
	                        String search_email = br.readLine();

	                        if(ValidateEmail(search_email)) {
	                        	search_found = false;

	                        	for(int i=0;i<numOfContacts;i++){
	                            	if(contacts[i] != null && contacts[i].email.equals(search_email)) {

		                                System.out.println("\nContact Found:");
		                                System.out.println(contacts[i]);

		                                search_found = true;
		                                break;
		                            }
	                        	}

	                        }

	                        
			            }
			            else {
			            	System.out.println("Invalid attribute choice");
			            }
                        
                        if(!search_found){
                            System.out.println("Contact Not Found");
                        }

                        break;
                    }

                    case 3: {

                        System.out.println("\nChoose the attribute you want to use to Search the contact to be updated :");
			            System.out.println("1. Name");
			            System.out.println("2. Phone Number");
			            System.out.println("3. Email");
			         
			            int attributeNo = Integer.parseInt(br.readLine());

			            if(attributeNo == 1) {
			            	System.out.println("Enter Contact Name :");
                        	String search_name = br.readLine();

                        	search_found = false;

                        	for(int i=0;i<numOfContacts;i++){
                            	if(contacts[i] != null && contacts[i].name.equals(search_name)) {

	                                System.out.println("\nContact Found");

	                                search_found = true;
	                                
	                            }

	                            while(search_found) {
	                        		System.out.println("\nChoose the attribute you want to update :");
						            System.out.println("1. Name");
						            System.out.println("2. Phone Number");
						            System.out.println("3. Email");
						            System.out.println("4. Address");
						            System.out.println("5. Gender");
						            System.out.println("6. Date of Birth");
						            System.out.println("7. Exit");


						            int updateAttributeNo = Integer.parseInt(br.readLine());

						            if(updateAttributeNo == 1) {
						            	System.out.println("Enter New Contact Name:");
	                                	contacts[i].name = br.readLine();

	                                	System.out.println("Contact Updated Successfully");
	                                	break;

						            }
						            else if(updateAttributeNo == 2) {
						            	System.out.println("Enter Phone Number:");
	                                	contacts[i].phone = br.readLine();
	                                	if(!ValidatePhoneNumber(contacts[i].phone)) {
				                        	System.out.println("Invalid Phone Number");
				                        	break;
				                        }
				                        if(!UniquePhoneNumber(contacts[i].phone)) {
				                        	System.out.println("Phone number already exists");
				                        	break;
				                        }

	                                	System.out.println("Contact Updated Successfully");
	                                	break;

						            }
						            else if(updateAttributeNo == 3) {
						            	System.out.println("Enter New Email:");
	                                	contacts[i].email = br.readLine();
	                                	if(!ValidateEmail(contacts[i].email)) {
				                        	System.out.println("Invalid Email");
				                        	break;
				                        }
				                        if(!UniqueEmail(contacts[i].email)) {
				                        	System.out.println("Email already exists");
				                        	break;
				                        }

	                                	System.out.println("Contact Updated Successfully");
	                                	break;

						            }
						            else if(updateAttributeNo == 4) {
						            	System.out.println("Enter New Address:");
	                                	contacts[i].address = br.readLine();

	                                	System.out.println("Contact Updated Successfully");
	                                	break;

						            }
						            else if(updateAttributeNo == 5) {
						            	System.out.println("Enter New Gender:");
	                                	contacts[i].gender = br.readLine();

	                                	System.out.println("Contact Updated Successfully");
	                                	break;

						            }
						            else if(updateAttributeNo == 6) {
						            	System.out.println("Enter New Date fo Birth:");
	                                	contacts[i].dob = LocalDate.parse(br.readLine());

	                                	System.out.println("Contact Updated Successfully");
	                                	break;

						            }
						          	else if(updateAttributeNo == 7) {

	                                	System.out.println("Contact Updated Successfully");
	                                	break;

						            }
						            else{
						            	
	                                	System.out.println("Invalid Atrribute choice");
	                                	break;

						            }

                        		}
                        	}
			            }
			            else if(attributeNo == 2) {
			            	System.out.println("Enter Phone Number :");
                        	String search_phone = br.readLine();
                        	if(!ValidatePhoneNumber(search_phone)) {
								System.out.println("Invalid Phone Number");
								break;
							}
							

                        	search_found = false;

                        	for(int i=0;i<numOfContacts;i++){
                            	if(contacts[i] != null && contacts[i].phone.equals(search_phone)) {
	                                System.out.println("\nContact Found:");

	                                search_found = true;
	                                
	                            }
	                        

	                            while(search_found) {
	                        		System.out.println("\nChoose the attribute you want to update :");
						            System.out.println("1. Name");
						            System.out.println("2. Phone Number");
						            System.out.println("3. Email");
						            System.out.println("4. Address");
						            System.out.println("5. Gender");
						            System.out.println("6. Date of Birth");
						            System.out.println("7. Exit");


						            int updateAttributeNo = Integer.parseInt(br.readLine());

						            if(updateAttributeNo == 1) {
						            	System.out.println("Enter New Contact Name:");
	                                	contacts[i].name = br.readLine();

	                                	System.out.println("Contact Updated Successfully");
	                                	break;

						            }
						            else if(updateAttributeNo == 2) {
						            	System.out.println("Enter Phone Number:");
	                                	contacts[i].phone = br.readLine();
	                                	if(!ValidatePhoneNumber(contacts[i].phone)) {
											System.out.println("Invalid Phone Number");
											break;
										}
										if(!UniquePhoneNumber(contacts[i].phone)) {
											System.out.println("Phone number already exists");
											break;
										}


	                                	System.out.println("Contact Updated Successfully");
	                                	break;

						            }
						            else if(updateAttributeNo == 3) {
						            	System.out.println("Enter New Email:");
	                                	contacts[i].email = br.readLine();
	                                	if(!ValidateEmail(contacts[i].email)) {
											System.out.println("Invalid Email");
											break;
										}
										if(!UniqueEmail(contacts[i].email)) {
											System.out.println("Email already exists");
											break;
										}


	                                	System.out.println("Contact Updated Successfully");
	                                	break;

						            }
						            else if(updateAttributeNo == 4) {
						            	System.out.println("Enter New Address:");
	                                	contacts[i].address = br.readLine();

	                                	System.out.println("Contact Updated Successfully");
	                                	break;

						            }
						            else if(updateAttributeNo == 5) {
						            	System.out.println("Enter New Gender:");
	                                	contacts[i].gender = br.readLine();

	                                	System.out.println("Contact Updated Successfully");
	                                	break;

						            }
						            else if(updateAttributeNo == 6) {
						            	System.out.println("Enter New Date fo Birth:");
	                                	contacts[i].dob = LocalDate.parse(br.readLine());

	                                	System.out.println("Contact Updated Successfully");
	                                	break;

						            }
						          	else if(updateAttributeNo == 7) {

	                                	System.out.println("Contact Updated Successfully");
	                                	break;

						            }
						            else{
						            	
	                                	System.out.println("Invalid Atrribute choice");
	                                	break;

						            }

                        		}
                        	
                        	}
			            }
			            else if(attributeNo == 3) {
			            	System.out.println("Enter Email :");
                        	String search_email = br.readLine();
                        	if(!ValidateEmail(search_email)) {
								System.out.println("Invalid Email");
								break;
							}
										

                        	search_found = false;

                        	for(int i=0;i<numOfContacts;i++){
                            	if(contacts[i] != null && contacts[i].email.equals(search_email)) {

	                                System.out.println("\nContact Found");

	                                search_found = true;
	                                
	                            }

	                            while(search_found) {
	                        		System.out.println("\nChoose the attribute you want to update :");
						            System.out.println("1. Name");
						            System.out.println("2. Phone Number");
						            System.out.println("3. Email");
						            System.out.println("4. Address");
						            System.out.println("5. Gender");
						            System.out.println("6. Date of Birth");
						            System.out.println("7. Exit");


						            int updateAttributeNo = Integer.parseInt(br.readLine());

						            if(updateAttributeNo == 1) {
						            	System.out.println("Enter New Contact Name:");
	                                	contacts[i].name = br.readLine();

	                                	System.out.println("Contact Updated Successfully");
	                                	break;

						            }
						            else if(updateAttributeNo == 2) {
						            	System.out.println("Enter New Phone Number:");
	                                	contacts[i].phone = br.readLine();
	                                	if(!ValidatePhoneNumber(contacts[i].phone)) {
											System.out.println("Invalid Phone Number");
											break;
										}
										if(!UniquePhoneNumber(contacts[i].phone)) {
											System.out.println("Phone number already exists");
											break;
										}

	                                	System.out.println("Contact Updated Successfully");
	                                	break;

						            }
						            else if(updateAttributeNo == 3) {
						            	System.out.println("Enter New Email:");
	                                	contacts[i].email = br.readLine();
	                                	if(!ValidateEmail(contacts[i].email)) {
											System.out.println("Invalid Email");
											break;
										}
										if(!UniqueEmail(contacts[i].email)) {
											System.out.println("Email already exists");
											break;
										}

	                                	System.out.println("Contact Updated Successfully");
	                                	break;

						            }
						            else if(updateAttributeNo == 4) {
						            	System.out.println("Enter New Address:");
	                                	contacts[i].address = br.readLine();

	                                	System.out.println("Contact Updated Successfully");
	                                	break;

						            }
						            else if(updateAttributeNo == 5) {
						            	System.out.println("Enter New Gender:");
	                                	contacts[i].gender = br.readLine();

	                                	System.out.println("Contact Updated Successfully");
	                                	break;

						            }
						            else if(updateAttributeNo == 6) {
						            	System.out.println("Enter New Date fo Birth:");
	                                	contacts[i].dob = LocalDate.parse(br.readLine());

	                                	System.out.println("Contact Updated Successfully");
	                                	break;

						            }
						          	else if(updateAttributeNo == 7) {

	                                	System.out.println("Contact Updated Successfully");
	                                	break;

						            }
						            else{
						            	
	                                	System.out.println("Invalid Atrribute choice");
	                                	break;

						            }

                        		}
                        	}
			            }
			            else {
			            	System.out.println("Invalid attribute choice");
			            }
                        
                        if(!search_found){
                            System.out.println("Contact Not Found");
                        }

                        break;

                    }

                    case 4: {

                        if(numOfContacts == 0){
                            System.out.println("No Contacts to Display");
                        }
                        else{
                            System.out.println("\nList of Contacts:");

                            for(int i=0;i<numOfContacts;i++){
                                if(contacts[i] != null){
                                    System.out.println(contacts[i]);
                                }
                            }
                        }

                        break;
                    }

                    case 5: {

                    	if(numOfContacts == 0) {
			            	System.out.println("No Contacts are there to delete!!");
			            	break;
			            }

                    	System.out.println("\nChoose the attribute you want to use to Search the contact to be deleted :");
			            System.out.println("1. Name");
			            System.out.println("2. Phone Number");
			            System.out.println("3. Email");
			          
			            int attributeNo = Integer.parseInt(br.readLine());


			            if(attributeNo == 1) {
			            	System.out.println("Enter Name of the Contact to be deleted:");
                        	String search_name = br.readLine();

                        	search_found = false;

	                        for(int i=0;i<numOfContacts;i++){

	                            if(contacts[i] != null && contacts[i].name.equals(search_name)) {

	                                for(int j=i;j<numOfContacts-1;j++){
	                                    contacts[j] = contacts[j+1];
	                                }

	                                contacts[numOfContacts-1] = null;
	                                numOfContacts--;

	                                search_found = true;
	                                System.out.println("Contact Deleted Successfully");
	                                break;
	                            }
	                     
	                      	}
			            }
			            else if(attributeNo == 2) {
			            	System.out.println("Enter Phone Number of the Contact to be deleted:");
                        	String search_phone = br.readLine();
                        	if(!ValidatePhoneNumber(search_phone)) {
								System.out.println("Invalid Phone Number");
								break;
							}
									

                        	search_found = false;

	                        for(int i=0;i<numOfContacts;i++){

	                            if(contacts[i] != null && contacts[i].phone.equals(search_phone)) {

	                                for(int j=i;j<numOfContacts-1;j++){
	                                    contacts[j] = contacts[j+1];
	                                }

	                                contacts[numOfContacts-1] = null;
	                                numOfContacts--;

	                                search_found = true;
	                                System.out.println("Contact Deleted Successfully");
	                                break;
	                            }
	                        }
			            }
			            else if(attributeNo == 3) {
			            	System.out.println("Enter Email of the Contact to be deleted:");
                        	String search_email = br.readLine();
                        	if(!ValidateEmail(search_email)) {
								System.out.println("Invalid Email");
								break;
							}

                        	search_found = false;

	                        for(int i=0;i<numOfContacts;i++){

	                            if(contacts[i] != null && contacts[i].email.equals(search_email)) {

	                                for(int j=i;j<numOfContacts-1;j++){
	                                    contacts[j] = contacts[j+1];
	                                }

	                                contacts[numOfContacts-1] = null;
	                                numOfContacts--;

	                                search_found = true;
	                                System.out.println("Contact Deleted Successfully");
	                                break;
	                            }
	                        }
			            }
			            else {
			            	System.out.println("Invalid Atrribute Choice");
			            }

                        if(!search_found){
                            System.out.println("Contact Not Found");
                        }

                        break;
                    }

                    case 6: {

                        // try{

                        //     //PrintWriter pw = new PrintWriter(new FileOutputStream("Student.txt"));

                        //     for(int i=0;i<numOfContacts;i++){
                        //         if(contacts[i] != null){
                        //             pw.println(contacts[i]);
                        //         }
                        //     }

                        //     pw.close();

                        // }catch(IOException e){
                        //     e.printStackTrace();
                        // }
                        writeXml(contacts);

                        System.out.println("Exiting Program...");
                        return;
                    }

                    default:
                        System.out.println("Invalid Choice");

                }
            }

        } catch(IOException e){
            e.printStackTrace();
        }
	}

	public void writeXml(Contact contacts[]) {
		StringBuilder writeData = new StringBuilder();
		writeData.append("<Contacts>");
		for(int i=0; i<numOfContacts; i++) {
			writeData.append("<Contact>");
			writeData.append("<name>"+contacts[i].name+"</name>");
			writeData.append("<phone>"+contacts[i].phone+"</phone>");
			writeData.append("<email>"+contacts[i].email+"</email>");
			writeData.append("<address>"+contacts[i].address+"</address>");
			writeData.append("<gender>"+contacts[i].gender+"</gender>");
			writeData.append("<dob>"+contacts[i].dob+"</dob>");
			writeData.append("</contact>");
		}
		writeData.append("</Contacts>");
		// System.out.println(writeData);

		 try{

            PrintWriter pw = new PrintWriter(new FileOutputStream("Contacts.xml"));

            pw.println(writeData); 

            pw.close();

        }catch(IOException e){
            e.printStackTrace();
        }


	}

	public boolean ValidatePhoneNumber (String phone) {
		String phoneNumberRegex = "^[5-9]\\d{9}$";
		Matcher phoneNumberMatcher = Pattern.compile(phoneNumberRegex).matcher(phone);

		if(phoneNumberMatcher.matches()) {
			return true;
		}
		else{
			return false;
		}
	}

	public boolean ValidateEmail (String email) {
		String emailRegex = "^[a-z0-9]+@[a-z0-9]+\\.[a-z]{2,}\\.?[a-z]{0,2}$";
		Matcher emailMatcher = Pattern.compile(emailRegex).matcher(email);

		if(emailMatcher.matches()) {
			return true;
		}
		else{
			return false;
		}
	}

	public boolean UniquePhoneNumber (String phone) {
		if(numOfContacts == 0){
            return true;
        }
        else{
            
            for(int i=0;i<numOfContacts;i++){
                if(contacts[i] != null && contacts[i].phone.equals(phone)){
                    return false;
                }
            }
            return true;
        }
	}

	public boolean UniqueEmail (String email) {
		if(numOfContacts == 0){
            return true;
        }
        else{
            
            for(int i=0;i<numOfContacts;i++){
                if(contacts[i] != null && contacts[i].email.equals(email)){
                    return false;
                }
            }
            return true;
        }
	}

	public void printVector(Vector<Tag> v){
		if(v != null) {
			for(Tag t: v) {
				System.out.print(t);
			}
			System.out.println();
		}
	}

	public static void main(String args []) {
		ContactManager cm = new ContactManager();
		cm.contactMenu();
	}


} 