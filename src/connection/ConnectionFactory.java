package connection;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConnectionFactory {
    public static Connection getConnection(){
        Properties props = new Properties();

        try{
            FileInputStream fs = new FileInputStream("src/resources/config.properties");
            props.load(fs);

            String url = props.getProperty("db.url");
            String user = props.getProperty("db.user");
            String password = props.getProperty("db.password");

            return DriverManager.getConnection(url, user,password);//responsavel por abrir a conexão

        }catch(IOException | SQLException e){
            e.printStackTrace();
            return null;
        }
    }
}