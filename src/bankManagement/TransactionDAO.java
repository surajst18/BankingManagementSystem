package bankManagement;
import java.sql.*;

public class TransactionDAO {

	private Connection con;
	
	public TransactionDAO(Connection con) {
		if(con == null) {
			throw new IllegalArgumentException("Connection cannot be null");
		}
		this.con=con;
	}
	
	public void addTransaction(String accountNumber,String type,double amount) throws SQLException {
		
		String sql = """
				insert into transactions
				(account_id, transaction_type,amount)
				select account_id,?,?
				from accounts
				where account_number = ?
				""";
		
		try(PreparedStatement ps = con.prepareStatement(sql)){
			ps.setString(1, type);
			ps.setDouble(2, amount);
			ps.setString(3, accountNumber);
			
			int rows = ps.executeUpdate();
			if(rows == 0) {
				throw new SQLException("Transaction account not found");
			}
		}	
	}
	
	
	public void viewTransactionHistroy(String accountNumber) throws SQLException {
		
		String sql = """
				select t.transaction_id, t.transaction_type,
						t.amount, t.transaction_date
				from transactions t
				join accounts a
				on t.account_id = a.account_id
				where a.account_number = ?
				order by t.transaction_date desc
				""";
		
		try(PreparedStatement ps = con.prepareStatement(sql)){
			ps.setString(1, accountNumber);
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				
				System.out.println("Transaction ID  : "+rs.getInt("transaction_id"));
				System.out.println("Type            : "+rs.getString("transaction_type"));
				System.out.println("Amount          : "+rs.getDouble("amount"));
				System.out.println("Date            : "+rs.getTimestamp("transaction_date"));
				
				System.out.println("---------------------");
			}
		}catch(SQLException e) {
			System.out.println(e.getMessage());
		}
		
	}
	
	
	//custom query
	public void findTotalDeposits(String accountNumber) {
		
		String sql = """
				select sum(t.amount) as total_deposit
				from transactions t
				join accounts a
				on t.account_id = a.account_id
				where a.account_number = ?
				and t.transaction_type = 'DEPOSIT'
				""";
		
		try(PreparedStatement ps = con.prepareStatement(sql)){
			ps.setString(1, accountNumber);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				System.out.println("Total Deposit : "+rs.getDouble("total_deposit"));
			}
		}catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		
	}	
}
