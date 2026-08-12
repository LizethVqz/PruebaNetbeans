package pacientes;

/**
 *
 * @author supervisor
 */
public class PacienteUrgencia extends Paciente{
    private String nivelUrgencia;

    public PacienteUrgencia(String nombre, int edad, String nivelUrgencia) {
        super(nombre, edad);
        if(nivelUrgencia.toUpperCase().equals("ALTA") || nivelUrgencia.equals("Media") || nivelUrgencia.equals("Baja")){
            this.nivelUrgencia = nivelUrgencia;
        }else{
            System.out.println("No es un nivel válido");
        }
        
    }

    public String getNivelUrgencia() {
        return nivelUrgencia;
    }
    
    @Override
    public void mostrarInfo() {
        System.out.println("Paciente Urgencia: " + getNombre() + " - Edad: " + getEdad() +
                           " - Nivel: " + nivelUrgencia);
    }
}
