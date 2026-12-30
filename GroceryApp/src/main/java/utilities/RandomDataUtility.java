package utilities;

import com.github.javafaker.Faker;

public class RandomDataUtility {
	Faker f = new Faker();
	public String GenerateRandomUserName() {
		return f.name().username();
	}
	public String GenerateRandomPassword() {
		return f.internet().password();
	}
	public String GenerateRandomName() {
		return f.name().name();
	}
	public String GenerateRandomAddress()
	{
		return f.address().fullAddress();
	}
	public String GenerateRandomFirstName() {
		return f.name().firstName();
	}
	public String GenerateRandomLastName() {
		return f.name().lastName();
	}
	
	public String GenerateRandomEmail() {
		return f.internet().emailAddress();
	}
	public String GeneratePhoneNumber() {
		return f.phoneNumber().cellPhone();
	}
	public String GenerateRandomTitle() {
		return f.book().title();
	}
	public String GenerateRandomDescription() {
		return f.lorem().sentence();
	}public String GenerateRandomPage() {
		return f.lorem().paragraph();
	}

}
