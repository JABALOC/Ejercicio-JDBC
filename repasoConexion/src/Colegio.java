import java.util.*;
import java.lang.*;

public class Colegio {

    public static void main(String[] args) {

        Conexion c = new Conexion();
        InsertarDatos i = new InsertarDatos();
        Scanner sc = new Scanner(System.in);

        System.out.println("Selecciona la opción que quieras: Consultar/Insertar/Eliminar");
        String seleccion = sc.nextLine();
        String seleccion1 = seleccion.toLowerCase();
        if (seleccion1.equals("consultar")) {
            i.consultarDatos();
        } else if (seleccion1.equals("insertar")) {
            System.out.println("Que dato quieres insertar: Tabla/Fila/Columna");
            String seleccionInsertar = sc.nextLine();
            String seleccionInsertar1 = seleccionInsertar.toLowerCase();
            if (seleccionInsertar1.equals("tabla")) {
                i.insertarTabla();
            } else if (seleccionInsertar1.equals("fila")) {
                i.insertarFila();
            } else if(seleccionInsertar1.equals("columna")) {
                i.insertarColumna();
            } else {
                System.out.println("Ese dato no existe o no se ha introducido aún");
            }
        } else if (seleccion.equals("eliminar")) {
            i.eliminar();
        } else {
            System.out.println("Ese dato no existe o no se ha introducido aún");
        }

    }
}
