package org.example;

import java.sql.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() throws ClassNotFoundException, SQLException {
        // Step-1 : Load the Driver class (Not needed in modern drivers )
        Class.forName("org.postgresql.Driver");

        //Step-2 : Connect to the database using DriverManager and obtain a connection
        Connection connection= DriverManager.getConnection("jdbc:postgresql://192.168.137.84:5432/winter_training","soham","admin");

        IO.print("Connected .... "+connection.getClass().getName());
        Statement stmt=connection.createStatement();
        ResultSet resultSet = stmt.executeQuery("select * from tbl_student");
       while(resultSet.next()){
           IO.println("Record : "+resultSet.getString("name")
           +" "+resultSet.getString("email")
           );
       }
    }
}
