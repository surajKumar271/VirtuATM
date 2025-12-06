
package VirtuATM;
import java.sql.*;

public class Conn {
    Connection c;//connection
    Statement s;//statement
    public Conn(){
        try{
            
            //2.create connection
           c = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/bankmanagementsystem",
    "root",
    "suraj@123"
);
            s=c.createStatement();//3.create statement
            
        }catch(Exception e){
            System.out.println(e);
        }
    }
    
}
