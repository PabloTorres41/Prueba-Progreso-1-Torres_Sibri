public class Robot {
    private int codigo;
    private String nombre;
    private String faccion;
    private int poder;
    private String funcion;

    public Robot(int codigo, String nombre, String faccion, int poder, String funcion) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.faccion = faccion;
        this.poder = poder;
        this.funcion = funcion;
    }

    public Robot(){
        this.codigo= 1000;
        this.nombre= "Optimus";
        this.faccion= "Autobot";
        this.poder= 80;
        this.funcion= "Volar";
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getFaccion() {
        return faccion;
    }

    public int getPoder() {
        return poder;
    }

    public String getFuncion() {
        return funcion;
    }

    @Override
    public String toString() {
        return String.format("Codigo: %d | Nombre: %s | Faccion: %s | Poder: %d | Funcion: %s", codigo, nombre, faccion, poder, funcion);
    }
}
