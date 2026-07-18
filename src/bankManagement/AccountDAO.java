package bankManagement;
import java.sql.*;

public class AccountDAO {

	private Connection con;
	
	public AccountDAO(Connection con) {
		if(con == null) {
			throw new IllegalArgumentException("Connection cannot be Null");
		}
		this.con=con;
	}
	
	// create account
	public void createAccount(int customerId, String accountNumber, String accountType) {
		
		String sql = """
				insert into accounts
				(customer_id,account_number,account_type)
				values(?,?,?)
				""";
		
		try(PreparedStatement ps = con.prepareStatement(sql)){
			
			ps.setInt(1, customerId);
			ps.setString(2, accountNumber);
			ps.setString(3, accountType);
			
			ps.executeUpdate();
			System.out.println("Account created successfully");
		}catch (SQLException e) {
			System.out.println("Account creation failed");
			System.out.println(e.getMessage());
		}
			
	}
	
	//read account
	public void viewAccounts() {
		
		String sql = """
				select a.account_id,c.customer_name, a.account_number,
					a.account_type,a.balance
				from accounts a
				join customers c
				on a.customer_id = c.customer_id
				""";
		
		try(Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)){
			
			while(rs.next()) {
				System.out.println("Account ID      : "+rs.getInt("account_id"));
				System.out.println("Customer        : "+rs.getString("customer_name"));
				System.out.println("Account Number  : "+rs.getString("account_number"));
				System.out.println("Type            : "+rs.getString("account_type"));
				System.out.println("Balance         : "+rs.getDouble("balance"));
				
				System.out.println("------------------------");
			}
			
		}catch (SQLException e) {
			System.out.println(e.getMessage());
		}	
	}
	
	
	//check account exists
	public boolean accountExists(String accountNumber) throws SQLException {
		
		String sql = """
				select account_id
				from accounts
				where account_number = ?
				""";
		
		try(PreparedStatement ps = con.prepareStatement(sql)){
			
			ps.setString(1, accountNumber);
			ResultSet rs = ps.executeQuery();
			return rs.next();
			
		}
	}
	
	//check balance
	public double getBalance(String accountNumber) throws SQLException {
		
		String sql = """
				select balance from accounts
				where account_number = ?
				""";
		
		try(PreparedStatement ps = con.prepareStatement(sql)){
			ps.setString(1, accountNumber);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				return rs.getDouble("balance");
			}
			
			throw new SQLException("Account not found");
		}
		
	}
	
	//update balance
	public void updateBalance(String accountNumber, double amount) throws SQLException {
		
		String sql = """
				update accounts
				set balance = balance + ?
				where account_number = ?
				""";
		
		try(PreparedStatement ps = con.prepareStatement(sql)){
			ps.setDouble(1, amount);
			ps.setString(2, accountNumber);
			
			int rows = ps.executeUpdate();
			if(rows == 0) {
				throw new SQLException("Account not found");
			}
		}
	}
	
	//withdraw only if balance is sufficient
	public void withdraw(String accountNumber, double amount) throws SQLException {
		
		String sql ="""
				update accounts set balance = balance - ?
				where account_number = ?
				and balance >= ?
				""";
		
		try(PreparedStatement ps = con.prepareStatement(sql)){
			ps.setDouble(1, amount);
			ps.setString(2, accountNumber);
			ps.setDouble(3, amount);
			int rows = ps.executeUpdate();
			
			if(rows == 0) {
				throw new SQLException("Insufficient balance or account not found");
			}
		}
		
	}
		
}
