import java.sql.*;

public class Conexion {

    private static Connection conectar = null;
    private static String driver = "com.mysql.cj.jdbc.Driver";
    private static String url = "jdbc:mysql://localhost:3306/colegio?useSSL=false";
    private static String user = "root";
    private static String pass = "";

    public Connection conecta() {
        try {
            if (conectar == null) {
                Class.forName(driver);
                conectar = DriverManager.getConnection(url, user, pass);
                System.out.println("Conexión establecida con éxito");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return conectar;
    }
}
