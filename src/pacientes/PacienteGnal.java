package pacientes;

/**
 *
 * @author supervisor
 */
public class PacienteGnal extends Paciente {
    private String motivoConsulta;

    public PacienteGnal(String motivoConsulta,String nombre, int edad) {
        super(nombre, edad);
        this.motivoConsulta = motivoConsulta;
    }
    
    @Override
    public void mostrarInfo() {
        System.out.println("Paciente General: " + getNombre() + " - Edad: " + getEdad() +
                           " - Motivo: " + motivoConsulta);
    }
}
