package bankManagement;
import java.sql.*;

//DAO contains only SQL operations.
public class CustomerDAO {
	
	private Connection con;
	
	public CustomerDAO(Connection con) {
		
		if(con == null) {
			throw new IllegalArgumentException("Connection cannot be Null");
		}
		
		this.con = con;
	}
	
	//create
	public void addCustomer(String name, String email,String phone, String city) {
		
		String sql = """
				insert into customers
				(customer_name,email,phone,city)
				values (?,?,?,?)
				""";
		
		try(PreparedStatement ps = con.prepareStatement(sql)){
			ps.setString(1, name);
			ps.setString(2, email);
			ps.setString(3, phone);
			ps.setString(4, city);
			
			ps.executeUpdate();
			
			System.out.println("Customer added Successfully");
			
		}catch (SQLException e) {
			System.out.println("Customer insertion failed");
			System.out.println(e.getMessage());
		}
	}
	
	//read
	public void viewCustomers() throws SQLException {
		
		String sql = "select * from customers";
		
		try(Statement st = con.createStatement();ResultSet rs = st.executeQuery(sql)){
			
			while(rs.next()) {
				
				System.out.println("ID      : "+rs.getInt("customer_id"));
				System.out.println("Name    : "+rs.getString("customer_name"));
				System.out.println("Email   : "+rs.getString("email"));
				System.out.println("Phone   : "+rs.getString("phone"));
				System.out.println("City    : "+rs.getString("city"));
				
				System.out.println("-------------------------");
			}
			
		}catch(SQLException e) {
			System.out.println(e.getMessage());
		}	
	}
	
	//update
	public void updateCustomerCity(int customerId, String city) {
		
		String sql = """
				update customers
				set city = ?
				where customer_id = ?
				""";
		
		try(PreparedStatement ps = con.prepareStatement(sql)){
			
			ps.setString(1, city);
			ps.setInt(2, customerId);
			
			int rows = ps.executeUpdate();
			
			if(rows > 0) {
				System.out.println("Customer updated successfully");
			}else {
				System.out.println("Customer not found");
			}
		}catch (SQLException e) {
			System.out.println(e.getMessage());
		}
	}
	
	//delete
	public void deleteCustomer(int customerId) {
		
		String sql = """
				delete from customers
				where customer_id = ?
				""";
		
		try(PreparedStatement ps = con.prepareStatement(sql)){
			
			ps.setInt(1, customerId);
			int rows = ps.executeUpdate();
			
			if(rows>0) {
				System.out.println("Customer deleted successfully");
			}else {
				System.out.println("Customer not found");
			}
			
		}catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		
	}
	
	//custom query
	public void findCustomersByCity(String city) {
		
		String sql = """
				select customer_name,email,city
				from customers
				where city = ?
				""";
		
		try(PreparedStatement ps = con.prepareStatement(sql)){
			
			ps.setString(1, city);
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				System.out.println(rs.getString("customer_name")+ " - "+rs.getString("email"));
			}
			
		}catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		
	}
	
	
	
	

}
