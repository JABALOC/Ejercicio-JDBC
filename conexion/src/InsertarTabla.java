import java.sql.Connection;

public class InsertarTabla {

    private Conexion conectar;
    private Connection con;

    public InsertarTabla() {
        conectar = new Conexion();

    }
    public void insertar() {
        try {
            con = conectar.conecta();
            System.out.println("Ahora puedes insertar datos");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
