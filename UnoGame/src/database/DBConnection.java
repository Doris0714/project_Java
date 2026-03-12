package database;

import java.sql.*;

public class DBConnection {

    public static Connection getConnection(){

        try{

            return DriverManager.getConnection(
                    "jdbc:sqlserver://localhost:1433;databaseName=UNO",
                    "sa",
                    "123456"
            );

        }catch(Exception e){
            e.printStackTrace();
        }

        return null;

    }

}