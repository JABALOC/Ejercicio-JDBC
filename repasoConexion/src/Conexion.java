import java.sql.*;

public class Conexion {

    private static Connection con = null;
    private static final String driver = "com.mysql.cj.jdbc.Driver";
    private static String url = "jdbc:mysql://localhost:3306/colegio?useSSL=false";
    private static final String user = "root";
    private static final String pass = "";

    public Connection conecta() {
        try {
            if (con == null) {
                Class.forName(driver);
                con = DriverManager.getConnection(url, user, pass);
                System.out.println("Conexión establecida con éxito");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return con;
    }
}
