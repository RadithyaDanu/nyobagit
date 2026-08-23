import java.sql.Connection;
import java.sql.DriverManager;

public class MyJDBC {
    public static void main(String[]args){
        Connection connection = DriverManager.getConnection(
                url:"jdbc:mysql://127.0.0.1:3306/"
        );
    }
}
