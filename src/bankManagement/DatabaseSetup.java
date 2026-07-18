package bankManagement;
import java.sql.*;

public class DatabaseSetup {

	public static void createTables(Connection con) throws SQLException {
		
		if(con == null) {
			System.out.println("Connection is Null");
			return;
		}
		
		try(Statement st = con.createStatement()){
			
			String customerTable = """
					create table if not exists customers (
						customer_id int primary key auto_increment,
					    customer_name varchar(50) not null,
					    email varchar(100) not null unique,
					    phone varchar(10) not null unique,
					    city varchar(50) not null
					)
					""";
			
			String accountTable = """
					create table if not exists accounts (
						account_id int primary key auto_increment,
					    customer_id int not null,
					    account_number varchar(20) not null unique,
					    account_type varchar(20) not null,
					    balance decimal(12,2) not null default 0.00,
					    
					    constraint chk_account_type
					    check (account_type in ('SAVINGS','CURRENT')),
					    
					    constraint chk_balance
					    check (balance >= 0),
					    
					    constraint fk_account_customer
					    foreign key (customer_id)
					    references customers(customer_id)
					    on delete cascade
					)
					""";
			
			String transactionTable = """
					create table if not exists transactions (
						transaction_id int primary key auto_increment,
					    account_id int not null,
					    transaction_type varchar(20) not null,
					    amount decimal(12,2) not null,
					    transaction_date timestamp default current_timestamp,
					    
					    constraint chk_transaction_type
					    check (transaction_type in ('DEPOSIT','WITHDRAW','TRANSFER')),
					    
					    constraint chk_transaction_amount
					    check (amount > 0),
					    
					    constraint fk_transaction_account
					    foreign key (account_id)
					    references accounts(account_id)
					    on delete cascade
					)
					""";
			
			st.executeUpdate(customerTable);
			st.executeUpdate(accountTable);
			st.executeUpdate(transactionTable);
			
			System.out.println("All tables created successfully");
			
		}catch (SQLException e) {
			
			System.out.println("Table creation failed");
			System.out.println(e.getMessage());
		}		
		
	}
	
}
