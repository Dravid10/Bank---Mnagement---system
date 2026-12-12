package bank.management.system;
import java.sql.*;

public class Con {
    Connection connection;

    Statement statement;

    public Con(){
        try{
            // Database settings come from environment variables so no password is stored in the code.
            String url = System.getenv().getOrDefault("BANK_DB_URL", "jdbc:mysql://localhost:3306/bankSystem");
            String user = System.getenv().getOrDefault("BANK_DB_USER", "root");
            String password = System.getenv().getOrDefault("BANK_DB_PASSWORD", "");
            connection = DriverManager.getConnection(url, user, password);
            statement = connection.createStatement();


        }catch(Exception e){
            e.printStackTrace();

        }

    }
}
