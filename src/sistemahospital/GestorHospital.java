package sistemahospital;

import pacientes.Paciente;



/**
 *
 * @author supervisor
 */
public class GestorHospital {
    public void registrar(Paciente p) {
        System.out.println("Registrado: " + p.getNombre());
    }

    public void registrar(Paciente p1, Paciente p2) {
        System.out.println("Registrados: " + p1.getNombre() + " y " + p2.getNombre());
    }

    public void registrar(Paciente[] pacientes) {
        System.out.println("Registrando lista de pacientes:");
        for (Paciente p : pacientes) {
            p.mostrarInfo();
        }
    }
}
