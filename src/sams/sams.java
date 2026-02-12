
package sams;
import java.sql.DriverManager;

import java.sql.Connection;
public class sams {

    
    public static void main(String[] args) {
       Connection conn = null;
       try{
           
          Class.forName("com.mysql.cj.jdbc.Driver");

          conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/sams","root","mdmpp2001@1015");
          if(conn!= null)
          {
             System.out.println("connected to database successfully");
           }
       }  catch(Exception e) {
    System.out.println("Not connected to database");
    e.printStackTrace();  // This will show the real error
}
 
           }
           
           
    }
    

