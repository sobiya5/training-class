package ok;

import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.SQLException;
import oracle.jdbc.OracleDriver;
import java.sql.*;
import java.util.Scanner;

public class TestDatabase {
/*public static void main(String[] args)throws SQLException {
	DriverManager.registerDriver(new oracle.jdbc.OracleDriver());
	String url = "jdbc:oracle:thin:@ 10.33.62.32:1521:xe";
	Connection conn=DriverManager.getConnection(url,"sobiya","5556");
	System.out.println("connected");

	String qry ="insert into customer values(?,?)";
	PreparedStatement prt = conn.prepareStatement(qry);
	prt.setInt(1,10);
	prt.setString(2,"sutherland");
	//System.out.println("inserted row"+prt.executeUpdate());// shortcut
	
	int rows = prt.executeUpdate();
	System.out.println("inserted"+rows);
	conn.close();
	}
}*/
	//add details to table
	
public static void main(String[] args) throws SQLException {
        DriverManager.registerDriver(new oracle.jdbc.OracleDriver());
        String url = "jdbc:oracle:thin:@10.33.62.32:1521:xe";
        Connection conn = DriverManager.getConnection(url, "sobiya", "5556");
        /*System.out.println("Connected to the database.");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter customer ID (int): ");
        int customerId = scanner.nextInt();
        scanner.nextLine(); // input from keyboad
         System.out.print("Enter customer name: ");
        String customerName = scanner.nextLine();
        String qry = "INSERT INTO customer VALUES (?, ?)";
        PreparedStatement prt = conn.prepareStatement(qry);
        prt.setInt(1, customerId);
        prt.setString(2, customerName);
        int rows = prt.executeUpdate();
        System.out.println("Inserted " + rows + " row(s) into the customer table.");
        prt.close();
        conn.close();
        scanner.close();*/
	
	String abc = "update customer set name + ? where id ?";
	 PreparedStatement prt = conn.prepareStatement(abc);
     prt.setString(2, "sobi");
    
     prt.setInt(2,12);
     prt.execute();
     String qry = "select*from customer";
     PreparedStatement pr = conn.prepareStatement(qry);
     ResultSet rs = pr.executeQuery();
     while(rs.next()) {
    	 System.out.println(rs.getString("id")+" "+rs.getString("Name"));
     }
     
    }
}
