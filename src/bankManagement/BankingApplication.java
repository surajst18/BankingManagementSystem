package bankManagement;
import java.sql.*;
import java.util.*;;
public class BankingApplication {

	public static void main(String[] args) throws SQLException {
		
		Scanner sc = new Scanner(System.in);
		//create connection only once
		Connection con = DBConnection.getConnection();
		
		//null connection check
		if(con == null) {
			System.out.println("Application stopped because database connection is null");
			return;
		}
		
		//create tables
		DatabaseSetup.createTables(con);
		
		//create service object
		BankingService service = new BankingService(con);
		int choice;
		
		do {
			
			System.out.println("===== Banking System =====");
			
			System.out.println("1. Add Customer");
			System.out.println("2. View Customer");
			System.out.println("3. Update Customer City");
			System.out.println("4. Delete Customer");
			
			System.out.println("5. Create Account");
			System.out.println("6. View Accounts");
			
			System.out.println("7. Deposit");
			System.out.println("8. Withdraw");
			System.out.println("9. Fund Transfer");
			
			System.out.println("10. Transaction History");
			System.out.println("11. Total Deposits");
			
			System.out.println("0. Exit");
			
			System.out.println("Enter Choice");
			choice=sc.nextInt();
			
			switch (choice) {
			case 1:
				sc.nextLine();
				System.out.println("Enter customer name: ");
				String name = sc.next();
				
				System.out.println("Enter email: ");
				String email=sc.next();
				
				System.out.println("Enter phone: ");
				String phone = sc.next();
				
				System.out.println("Enter city: ");
				String city = sc.next();
				
				service.addCustomer(name, email, phone, city);
				break;
				
			case 2:
				CustomerDAO customerDAO = new CustomerDAO(con);
				customerDAO.viewCustomers();
				break;
				
			case 3:
				System.out.println("Enter customer ID: ");
				int customerId = sc.nextInt();
				
				System.out.println("Enter new city: ");
				String newCity = sc.next();
				
				serviceUpdateCustomer(con, customerId, newCity);
				break;
				
			case 4:
				System.out.println("Enter customer ID: ");
				int deleteId = sc.nextInt();
				
				CustomerDAO deleteDAO = new CustomerDAO(con);
				deleteDAO.deleteCustomer(deleteId);
				break;
				
			case 5:
				System.out.println("Enter customer ID:");
				int cid = sc.nextInt();
				
				System.out.println("Enter account number: ");
				String accountNumber = sc.next();
				
				System.out.println("Enter account type: ");
				String accountType = sc.next().toUpperCase();
				
				service.createAccount(cid, accountNumber, accountType);
				break;
				
			case 6:
				AccountDAO accountDAO = new AccountDAO(con);
				accountDAO.viewAccounts();
				break;
				
			case 7:
				System.out.println("Enter account number: ");
				String depositAccount = sc.next();
				
				System.out.println("Enter amount: ");
				double depositAmount = sc.nextDouble();
				
				service.deposit(depositAccount, depositAmount);
				break;
				
			case 8:
				System.out.println("Enter account number: ");
				String withdrawAccount = sc.next();
				
				System.out.println("Enter Amount: ");
				double withdrawAmount = sc.nextDouble();
				
				service.withdraw(withdrawAccount, withdrawAmount);
				break;
				
			case 9:
				System.out.println("Enter sender account: ");
				String sender = sc.next();
				
				System.out.println("Enter receiver account: ");
				String receiver = sc.next();
				
				System.out.println("Enter Amount: ");
				double transferAmount = sc.nextDouble();
				
				service.transfer(sender, receiver, transferAmount);
				break;
				
			case 10:
				System.out.println("Enter account number: ");
				String historyAccount = sc.next();
				
				TransactionDAO transactionDAO = new TransactionDAO(con);
				transactionDAO.viewTransactionHistroy(historyAccount);
				break;
				
			case 11:
				System.out.println("Enter account number: ");
				String totalAccount = sc.next();
				
				TransactionDAO totalDAO = new TransactionDAO(con);
				totalDAO.findTotalDeposits(totalAccount);
				break;
				
			case 0:
				System.out.println("Thank you for using banking System");
				break;
				
			default:
				System.out.println("Invalid choice");
			}
			
		}while(choice != 0);
		
		//close connection only once
		try {
			if(con != null && !con.isClosed()) {
				con.close();
				System.out.println("Database connection closed");
			}
		}catch (Exception e) {
			System.out.println("Erroe while closing connection");
		}
		
		sc.close();	
		
	}
	
	private static void serviceUpdateCustomer(Connection con,int customerId,String city) {
		if(con == null) {
			System.out.println("Connection is Null");
			return;
		}
		
		CustomerDAO dao = new CustomerDAO(con);
		dao.updateCustomerCity(customerId, city);
	}
}
