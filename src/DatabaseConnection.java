import java.sql.Connection;
import  java.sql.DriverManager;
class DatabaseConnection
{
    private static final String URL = "jdbc:postgresql://localhost:5432/student_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "root";

    public static Connection getConnection() throws Exception
    {
        return DriverManager.getConnection(URL,USER,PASSWORD);
    }
}
