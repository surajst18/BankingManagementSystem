package bankManagement;

public class Validation {

	 public static boolean validateCustomer(
	            String name,
	            String email,
	            String phone,
	            String city) {

	        if (name == null || name.trim().isEmpty()) {
	            System.out.println("Customer name cannot be empty");
	            return false;
	        }

	        if (email == null ||
	                !email.contains("@") ||
	                !email.contains(".")) {

	            System.out.println("Invalid email");
	            return false;
	        }

	        if (phone == null ||
	                phone.length() != 10 ||
	                !phone.matches("[0-9]+")) {

	            System.out.println("Phone must contain exactly 10 digits");
	            return false;
	        }

	        if (city == null || city.trim().isEmpty()) {
	            System.out.println("City cannot be empty");
	            return false;
	        }

	        return true;
	    }

	    public static boolean validateAccountType(String type) {

	        if (type == null) {
	            return false;
	        }

	        if (!type.equals("SAVINGS") &&
	                !type.equals("CURRENT")) {

	            System.out.println(
	                    "Account type must be SAVINGS or CURRENT");

	            return false;
	        }

	        return true;
	    }

	    public static boolean validateAmount(double amount) {

	        if (amount <= 0) {

	            System.out.println(
	                    "Amount must be greater than zero");

	            return false;
	        }

	        return true;
	    }

	    public static boolean validateAccountNumber(
	            String accountNumber) {

	        if (accountNumber == null ||
	                accountNumber.trim().isEmpty()) {

	            System.out.println(
	                    "Account number cannot be empty");

	            return false;
	        }

	        return true;
	    }
}
