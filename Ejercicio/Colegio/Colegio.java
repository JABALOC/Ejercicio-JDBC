import java.sql.*;

public class Colegio {

    // Declaramos variables con el Driver, bbdd y usuario
    static Connection conex = null;
    private static final String driver = "com.mysql.cj.jdbc.Driver";
    private static final String bbdd = "jdbc:mysql://localhost:3306/colegio?useSSL=false";
    private static final String usuario = "root";
    private static final String clave = "";


    /* Creamos método para conectarnos a la base de datos. Este método devuelve un
    objeto de tipo Conecction*/
    public static Connection conexion() {

        //Controlamos excepciones que puedan surgir al conectarnos a la bbdd
        try {
            // Registrar el driver
            Class.forName(driver);
            // Creamos conexión a la base de datos
            conex = DriverManager.getConnection(bbdd, usuario, clave);

        // Si hay errores informamos al usuario
        } catch (Exception e) {
            System.out.println("Error al conectar a la base de datos" + e.getMessage().toString());
        }
        //Devolvemos la conexión
        return conex;

    }

    // Método para consultar alumnos

    public Connection consulta() {

        try {
            // Creamos objeto Statement para poder consultar
            Statement stmt = conex.createStatement();

            // Ejecutamos consulta SQL
            ResultSet rs = stmt.executeQuery("select * from alumno");

            // Imprimimos resultados
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " " + rs.getString(2));
            }

            // Cerramos conexión
            stmt.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        return conex;

    }

    // Método para insertar datos

    public Connection insertar() {
        try {
            PreparedStatement stmt = conex.prepareStatement("INSERT INTO alumno (id, nombre), VALUES (?, ?)");
            stmt.setInt(1, 3);
            stmt.setString(2, "Carlos");
            stmt.executeUpdate();
        } catch (Exception e) {
            System.out.println(e);
        }
        return conex;
    }




    public static void main(String[] args) {

        /* Declaramos una variable para almacenar la conexión que nos va a devolver el
        método conexion(). Primero la iniciamos en null */


        /* Almacenamos lo que nos devuelve el m´todo conexion() en la variable conex */
        conex = conexion();

        // Si la variable objeto conex es diferente de nulo
        if (conex != null) {
            //Inforamos de que la conexión es correcta
            System.out.println("Conectado correctamente");
        } else {
            // En caso dontrario informamos que no se ha podido conectar
            System.out.println("No has podido conectarte");
        }

        Colegio alumnos = new Colegio();
        alumnos.consulta();
        alumnos.insertar();

        //Alumnos alumno = new Alumnos(1, "Jorge");

        //System.out.println(alumno.get_nombre());
        

    }
}