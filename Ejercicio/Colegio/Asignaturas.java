public class Asignaturas {
    
    private int id;
    private String nombre;

    public Asignaturas(int id, String nombre) {
        this.nombre = nombre;
        this.id = id;
    }

    public int get_id() {
        return id;
    }
    public String get_nombre() {
        return nombre;
    }
    public void set_nombre(String nombre) {
        this.nombre = nombre;
    }
}
