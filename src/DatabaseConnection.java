import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {
   static Connection getConnection() {
	   Connection con=null;
	   try {
		   Class.forName("com.mysql.cj.jdbc.Driver");
		   con=DriverManager.getConnection(
				 "jdbc:mysql://localhost:3306/quizdb",
				 "root",
				 "root@29"
				 );
		   System.out.println("Database Connected");
		   }catch(Exception e) {
			   System.out.print("Connection failed"+e.getMessage());
		   }
	   return con;
   }
}
