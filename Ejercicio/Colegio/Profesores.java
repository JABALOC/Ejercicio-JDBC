public class Profesores {

    private int id;
    private String nombre;

    public Profesores(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int get_id() {
        return id;
    }
    public String getNombre() {
        return nombre;
    }
    public void set_nombre(String nombre) {
        this.nombre = nombre;
    }
}
