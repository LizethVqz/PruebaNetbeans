package sistemahospital;

import java.util.Scanner;
import pacientes.Paciente;
import pacientes.PacienteGnal;
import pacientes.PacienteUrgencia;
/**
 *
 * @author supervisor
 */
public class SistemaHospital {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese nombre del paciente general: ");
        String nombreGeneral = sc.nextLine();
        System.out.print("Ingrese edad: ");
        int edadGeneral = sc.nextInt();
        sc.nextLine();
        System.out.print("Ingrese motivo de consulta: ");
        String motivo = sc.nextLine();
        //Obejto de paciente general
        Paciente general = new PacienteGnal(motivo,nombreGeneral,edadGeneral);

        System.out.print("\nIngrese nombre del paciente de urgencia: ");
        String nombreUrgencia = sc.nextLine();
        System.out.print("Ingrese edad: ");
        int edadUrgencia = sc.nextInt();
        sc.nextLine();
        System.out.print("Ingrese nivel de urgencia (Alta/Media/Baja): ");
        String nivel = sc.nextLine();

        Paciente urgencia = new PacienteUrgencia(nombreUrgencia, edadUrgencia, nivel);

        System.out.println("\nPacientes ingresados:");
        general.mostrarInfo();
        urgencia.mostrarInfo();

        GestorHospital gestor = new GestorHospital();
        Paciente[] lista = {general, urgencia};
        System.out.println("\nRegistro en hospital:");
        gestor.registrar(general);
        gestor.registrar(general, urgencia);
        gestor.registrar(lista);

        sc.close();
    }
    
}
