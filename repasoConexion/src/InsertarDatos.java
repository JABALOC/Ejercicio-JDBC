import java.sql.*;
import java.util.*;
import java.lang.*;


public class InsertarDatos {

    private final Conexion conexion;
    private Connection con;
    private Statement stmt;
    private Scanner sc;

    public InsertarDatos() {
        conexion = new Conexion();

    }

    public void consultarDatos() {
        try {
            con = conexion.conecta();
            stmt = con.createStatement();
            sc = new Scanner(System.in);
            String tablaA;
            String tablaB;
            String tablaIntermedia;

            System.out.println("Que quieres consultar: tabla/relacion");
            String escoger = sc.nextLine();
            String escoger1 = escoger.toLowerCase();
            if (escoger1.equals("tabla")) {
                sc = new Scanner(System.in);
                System.out.println("Que tabla quieres consultar:");
                ResultSet rs = stmt.executeQuery("SHOW TABLES");
                while (rs.next()) {
                    System.out.println(rs.getString(1));
                }
                String selecciona = sc.nextLine();
                String selecciona1 = selecciona.toLowerCase();
                rs = stmt.executeQuery("SELECT * FROM " + selecciona1);
                while (rs.next()) {
                    System.out.println(rs.getInt(1) + " " + rs.getString(2));
                }
            } else if (escoger.equals("relacion")) {
                System.out.println("De que tablas quieres ver la relación: ");
                ResultSet rs = stmt.executeQuery("SHOW TABLES WHERE tables_in_colegio NOT LIKE '%Y%';");
                while(rs.next()) {
                    System.out.println(rs.getString(1));
                }
                System.out.println("Escribe el nombre de la primera tabla");
                tablaA = sc.nextLine();
                String tabla1 = tablaA.toLowerCase();
                System.out.println("Escribe el nombre de la segunda tabla");
                tablaB = sc.nextLine();
                String tabla2 = tablaB.toLowerCase();

                if ((tabla1.equals("alumno") && tabla2.equals("asignatura") || (tabla1.equals("asignatura") && tabla2.equals("alumno")))) {
                    System.out.println("Escribe el nombre de la tabla intermedia");
                    ResultSet rsInt = stmt.executeQuery("SHOW TABLES WHERE tables_in_colegio LIKE '%Y%';");
                    tablaIntermedia="";
                    while(rsInt.next()) {
                        tablaIntermedia=rsInt.getString(1);
                    }
//                    tablaIntermedia = sc.nextLine();
                    String tablaIntermedia1 = tablaIntermedia.toLowerCase();
                    if (tablaA.equals("alumno") && tablaB.equals("asignatura")) {
                        ResultSet rsj = stmt.executeQuery("SELECT al.nombre AS alumno, asig.nombre AS asignatura FROM "
                                + tabla1 + " al JOIN " + tablaIntermedia1 + " aa ON al.id_alumno = aa.id_alumno JOIN "
                                + tabla2 + " asig ON asig.id_asignatura = aa.asignatura_id ORDER BY al.nombre;");
                        while (rsj.next()) {
                            System.out.println(rsj.getString(1) + " " + rsj.getString(2));
                        }
                    } else if (tabla1.equals("asignatura") && tabla2.equals("alumno")) {
                        ResultSet rsj = stmt.executeQuery("SELECT asig.nombre AS asignatura, al.nombre AS alumno FROM "
                                + tabla1 +" asig JOIN " + tablaIntermedia1 +" aa ON asig.id_asignatura = aa.asignatura_id JOIN "
                                + tabla2 + " al ON al.id_alumno = aa.id_alumno ORDER BY asig.nombre");
                        while (rsj.next()) {
                            System.out.println(rsj.getString(1) + " " + rsj.getString(2));
                        }
                    }

                } else {
                    System.out.println("esas tablas no tienen relación entre sí");
                }

            } else {
                System.out.println("No has seleccionado correctamente");
            }

            stmt.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void insertarTabla() {
        try {
            con = conexion.conecta();
            stmt = con.createStatement();
            sc = new Scanner(System.in);
            System.out.println("Escribe el nombre de la tabla");
            String nombreTabla = sc.nextLine();
            String nombreTabla1 =nombreTabla.toLowerCase();
            stmt.executeUpdate("CREATE TABLE " + nombreTabla1 + " (id_ " + nombreTabla1 + " INT PRIMARY KEY, nombre VARCHAR(50))");
            System.out.println("Tabla insertada con éxito");

            stmt.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void insertarFila() {
        try {
            con = conexion.conecta();
            stmt = con.createStatement();
            sc = new Scanner(System.in);
            System.out.println("De las tablas que hay a continuación, escribe el nombre en la que quieras introducir el dato:");
            ResultSet rs = stmt.executeQuery("SHOW TABLES;");
            while (rs.next()) {
                System.out.println(rs.getString(1));
            }
            String seleccion1 = sc.nextLine();
            String seleccion = seleccion1.toLowerCase();
            System.out.println("Has elegido la tabla " + seleccion);
            PreparedStatement stmt = con.prepareStatement(("INSERT INTO " + seleccion + " (nombre) VALUES (?);"));
            System.out.println("Escribe un nombre para la fila que vas a introducir en " + seleccion);
            String nombreFila1 = sc.nextLine();
            String nombreFila = nombreFila1.toLowerCase();
            stmt.setString(1, nombreFila);
            stmt.executeUpdate();
            System.out.println("Dato introducido con éxito");

            stmt.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void insertarColumna() {
        try {
            con = conexion.conecta();
            stmt = con.createStatement();
            sc = new Scanner(System.in);

            System.out.println("Escribe la tabla en la que quieres insertar una columna: ");
            ResultSet rs = stmt.executeQuery("SHOW TABLES");
            while(rs.next()) {
                System.out.println(rs.getString(1));
            }
            String selccion1 = sc.nextLine();
            String seleccion = selccion1.toLowerCase();
            System.out.println("¿Añadir columna con PRIMARY KEY? SI/NO");
            String respuesta1 = sc.nextLine();
            String respuesta = respuesta1.toLowerCase();
            if (respuesta.equals("si")) {
                System.out.println("Introduce el nombre de la columna");
                String nombreColumnaP1 = sc.nextLine();
                String nombreColumnaP = nombreColumnaP1.toLowerCase();
                stmt.executeUpdate("ALTER TABLE " + seleccion + " ADD COLUMN " + nombreColumnaP + " (id_"
                        + nombreColumnaP + " INT PRIMARY KEY AUTO_INCREMENT, nombre VARCHAR(50))");
                System.out.println("Tabla insertada con éxito");

            } else if (respuesta.equals("no")) {
                System.out.println("Escribe si quieres una tabla INT o VARCHAR");
                String intOvarchar1 = sc.nextLine();
                String intOvarchar = intOvarchar1.toUpperCase();
                if (intOvarchar.equals("INT")) {
                    System.out.println("Escribe el nombre de la columna");
                    String nombreColumna1 = sc.nextLine();
                    String nombreColumna = nombreColumna1.toLowerCase();
                    stmt.executeUpdate("ALTER TABLE " + seleccion + " ADD COLUMN " + nombreColumna
                            + " INT ");
                    System.out.println("Columna introducida con éxito");
                } else if (intOvarchar.equals("VARCHAR")){
                    System.out.println("Escribe el nombre de la columna");
                    String nombreColumna1 = sc.nextLine();
                    String nombreColumna = nombreColumna1.toLowerCase();
                    stmt.executeUpdate("ALTER TABLE " + seleccion + " ADD COLUMN " + nombreColumna
                            + " VARCHAR(50)");
                    System.out.println("Columna introducida con éxito");
                } else {
                    System.out.println("Algo ha salido mal");
                }
            }

            stmt.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void eliminar() {
        try {
            con = conexion.conecta();
            stmt = con.createStatement();
            sc = new Scanner(System.in);
            System.out.println("Escribe que quieres eliminar: Columna/Fila/Tabla: ");
            String eligeEliminar1 = sc.nextLine();
            String eligeEliminar = eligeEliminar1.toLowerCase();
            if (eligeEliminar.equals("columna")) {
                System.out.println("Escribe el nombre de la tabla donde está la columna que quieres eliminar: ");
                ResultSet rst = stmt.executeQuery("SHOW TABLES;");
                while(rst.next()) {
                    System.out.println(rst.getString(1));
                }
                String nombreTabla1 = sc.nextLine();
                String nombreTabla = nombreTabla1.toLowerCase();
                System.out.println("Elige una columna que quieras eliminar");
                ResultSet rsc = stmt.executeQuery("SHOW COLUMNS FROM " + nombreTabla);
                while (rsc.next()) {
                    System.out.println(rsc.getString(1));
                }
                String columnaEliminar1 = sc.nextLine();
                String columnaEliminar = columnaEliminar1.toLowerCase();
                System.out.println("¿Estas seguro de querer eliminar la columna " + columnaEliminar + "? SI/NO");
                String siOno1 = sc.nextLine();
                String siOno = siOno1.toLowerCase();
                if (siOno.equals("si")) {
                    stmt.executeUpdate("ALTER TABLE " + nombreTabla + " DROP COLUMN " + columnaEliminar);
                    System.out.println("Columna eliminada con éxito");
                } else {
                    System.out.println("Se ha cancelado la eliminación de la columna");
                }

            } else if (eligeEliminar.equals("fila")) {
                System.out.println("Escribe el nombre de la tabla donde está la fila que quieres eliminar: ");
                ResultSet rst = stmt.executeQuery("SHOW TABLES");
                while(rst.next()) {
                    System.out.println(rst.getString(1));
                }
                String seleccionTabla1 = sc.nextLine();
                String seleccionTabla = seleccionTabla1.toLowerCase();
                System.out.println("Escribe el nombre de la columna dnde está la fila que quieres eliminar: ");
                ResultSet rsc = stmt.executeQuery("SHOW COLUMNS FROM " + seleccionTabla);
                while (rsc.next()) {
                    System.out.println(rsc.getString(1));
                }
                String seleccionColumna1 = sc.nextLine();
                String seleccionColumna = seleccionColumna1.toLowerCase();
                System.out.println("Escribe el nombre de la fila que quiers eliminar");
                ResultSet rsf = stmt.executeQuery("SELECT * FROM " + seleccionTabla);
                while (rsf.next()) {
                    System.out.println(rsf.getString(1));
                }
                String nombreFila1 = sc.nextLine();
                String nombreFila = nombreFila1.toLowerCase();
                System.out.println("La fila que quieres eliminar es: " + nombreFila);
                System.out.println("¿Estás seguro? SI/NO");
                String siOno1 = sc.nextLine();
                String siOno = siOno1.toLowerCase();
                if (siOno.equals("si")) {
                    stmt.executeUpdate("DELETE FROM " + seleccionTabla + " WHERE nombre = '" + nombreFila + "'");
                    System.out.println("fila eliminada con éxito");
                } else {
                    System.out.println("Se ha cancelado la eliminación de fila");
                }
            } else if (eligeEliminar.equals("tabla")){
                System.out.println("Escribe el nombre de la tabla que quieras eliminar");
                ResultSet rst = stmt.executeQuery("SHOW TABLES");
                while (rst.next()) {
                    System.out.println(rst.getString(1));
                }
                String tablaEliminar = sc.nextLine();
                System.out.println("La tabla que quiere eliminar es: " + tablaEliminar);
                System.out.println("¿Estás seguro? SI/NO");
                String siOno = sc.nextLine();
                String siOno1 = siOno.toLowerCase();
                if (siOno1.equals("si")) {
                    stmt.executeUpdate("DROP TABLE " + tablaEliminar);
                    System.out.println("Tabla eliminada con éxito");
                } else {
                    System.out.println("Se ha cancelado la eliminación de la tabla");
                }
            }


            stmt.close();
        } catch (Exception e) {
            System.out.println(e);
        }

    }
}
