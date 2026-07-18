package bankManagement;
import java.sql.*;

import com.mysql.cj.jdbc.exceptions.SQLExceptionsMapping;
public class BankingService {

	private Connection con;
	
	private CustomerDAO customerDAO;
	private AccountDAO accountDAO;
	private TransactionDAO transactionDAO;
	
	public BankingService(Connection con) {
		if(con == null) {
			throw new IllegalArgumentException("Connection cannot ne null");
		}
		this.con=con;
		
		customerDAO = new CustomerDAO(con);
		accountDAO = new AccountDAO(con);
		transactionDAO = new TransactionDAO(con);
	}
	
	
	// add customer
	public void addCustomer(String name, String email, String phone, String city) {
		
		if(!Validation.validateCustomer(name, email, phone, city)) {
			return;
		}
		customerDAO.addCustomer(name, email, phone, city);
	}
	
	//create account
	public void createAccount(int customerId, String accountNumber, String accountType) {
		if(!Validation.validateAccountNumber(accountNumber)) {
			return;
		}
		
		if(!Validation.validateAccountType(accountType)) {
			return;
		}
		
		accountDAO.createAccount(customerId, accountNumber, accountType);
	}
	
	//deposit
	public void deposit(String accountNumber, double amount) {
		if(!Validation.validateAmount(amount)) {
			return;
		}
		
		try {
			
			con.setAutoCommit(false);
			
			if(!accountDAO.accountExists(accountNumber)) {
				throw new SQLException("Account does not exists");
			}
			
			accountDAO.updateBalance(accountNumber, amount);
			transactionDAO.addTransaction(accountNumber, "DEPOSIT" , amount);
			
			con.commit();
			System.out.println("Deposit successful");
		}catch (SQLException e) {
			try {
				con.rollback();
				System.out.println("Transaction rolled back");
			}catch (SQLException rollbackError) {
				System.out.println("Rollback failed");
			}
			
			System.out.println(e.getMessage());
		}
	}
	
	//withdraw
	public void withdraw(String accountNumber, double amount) {
		
		if(!Validation.validateAmount(amount)) {
			return;
		}
		
		try {
			con.setAutoCommit(false);
			
			accountDAO.withdraw(accountNumber, amount);
			transactionDAO.addTransaction(accountNumber, "WITHDRAW" , amount);
			
			con.commit();
			System.out.println("Withdrawal successful");
		}catch (SQLException e) {
			
			try {
				con.rollback();
				System.out.println("Withdrawal rolled back");
			}catch (SQLException roolbackError) {
				System.out.println("Rollback failed");
			}
			System.out.println(e.getMessage());
		}	
	}
	
	// fund transfer
	public void transfer(String fromAccount, String toAccount, double amount) {
		
		if(!Validation.validateAmount(amount)) {
			return;
		}
		
		if(fromAccount.equals(toAccount)) {
			System.out.println("Source and destination accounts cannot be same");
			return;
		}
		
		try {
			
			con.setAutoCommit(false);
			
			//step1 deduct money from sender
			accountDAO.withdraw(fromAccount, amount);
			
			//step2 add money to receiver
			accountDAO.updateBalance(toAccount, amount);
			
			//step3 insert sender transaction
			transactionDAO.addTransaction(fromAccount, "TRANSFER", amount);
			
			//step4 insert receiver transaction
			transactionDAO.addTransaction(toAccount, "TRANSFER", amount);
			
			//step5 commit only when all operation succed
			con.commit();
			System.out.println("Fund transfer successful");
			
		}catch (SQLException e) {
			//if any operation fail
			//all previous changes are cancelled
			try {
				
				con.rollback();
				System.out.println("Transfer failed");
				System.out.println("Money deduction rolled back");
				
			}catch (SQLException rollbackError) {
				System.out.println("Rollback failed");
			}
			
			System.out.println(e.getMessage());
		}
		
	}	
}
