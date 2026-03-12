import java.sql.Connection;
import java.sql.DriverManager;

public class TestConnection {

    public static void main(String[] args) {

        try {

            String url="jdbc:sqlserver://localhost;instanceName=SQLEXPRESS;databaseName=UNO_GAME;encrypt=false";
String user="sa";
String password="123456";

Connection conn = DriverManager.getConnection(url,user,password);
            System.out.println("Ket noi thanh cong");

        } catch (Exception e) {

            System.out.println("Ket noi that bai");
            e.printStackTrace();

        }

    }

}