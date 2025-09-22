package bank.management.system;

import java.sql.*;

public class connect {
    Statement statement;
    Connection connection;
    public connect(){
        try {
            connection= DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/bankSystem ","root","Momdad@1");
            statement= connection.createStatement(); // here our project got connected to the database now whatever user will give data it will be stored.

        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
