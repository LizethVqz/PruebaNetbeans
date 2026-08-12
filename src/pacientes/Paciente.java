package pacientes;
/**
 *
 * @author supervisor
 */
public abstract class Paciente {
    private String nombre;
    private int edad;

    public Paciente(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() { 
        return nombre; 
    }
    public int getEdad() { 
        return edad; 
    }

    public abstract void mostrarInfo();
}
