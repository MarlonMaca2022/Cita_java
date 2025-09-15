package com.gestorcitas.model;
import java.util.Scanner;


public class Principal {

    public static void main(String[] args) {

        int opc = 0;
        do{

            System.out.println("/*/*/*/*/ ASIGNAR CITA /*/*/*/*/");
            System.out.println("1. Asignar Cita ");
            System.out.println("2. Consultar Cita ");
            System.out.println("3. Actualizar Cita ");
            System.out.println("4. Eliminar Cita ");
            System.out.println("5. Salir ");
            opc = ScannerComunitario.skinner.nextInt();

            switch (opc){
                case 1:
                    solicitardatos();
                break;
                case 2:
                    System.out.print("Ingrese el nombre del paciente a consultar: ");
                    String nombreBuscado = ScannerComunitario.skinner.next();
                    Citas.buscarPorNombre(nombreBuscado);
                break;
                case 3:
                    System.out.print("Ingrese el nombre de la cita a actualizar: ");
                    String nombreActualizar = ScannerComunitario.skinner.nextLine();
                    Citas.actualizarPorNombre(nombreActualizar);
                    break;
                case 5:
                    System.out.println("Hasta luego :D");
                break;
                default:
                    System.out.println("Escoge una opción valida");
                break;
            }


        }while(opc != 5);

    }

    public static void solicitardatos(){
        Scanner ner = new Scanner(System.in);

        System.out.println("¿Cúal es el nombre del paciente?: ");
        String nombre = ner.nextLine();
        System.out.println("Cual es el apellido del paciente?: ");
        String apellido = ner.nextLine();
        System.out.println("cual es el motivo de consulta: ");
        String motivo = ner.nextLine();
        System.out.println("Cual es la fecha para la cita?: ");
        String fecha = ner.nextLine();

        Citas cit = new Citas(nombre,apellido,motivo,fecha);

        System.out.println(cit);

        confirmarCita(cit);
    }

    public static void confirmarCita(Citas cit){
        Scanner sca = new Scanner(System.in);
        System.out.print("\n¿Desea confirmar la cita? (s/n): ");
        String respuesta = sca.nextLine();

        if(respuesta.equalsIgnoreCase("s")){
            cit.setconfirmacion(true);
            cit.guardarCita();
            System.out.println("La cita ha sido confirmada con éxito.");
        } else {
            cit.setconfirmacion(false);
            System.out.println("La cita no fue confirmada.");
        }

        // Mostrar estado actualizado
        System.out.println(cit);

        System.out.println("\n=== Todas las citas guardadas ===");
        for (Citas c : Citas.getCitasGuardadas()) {
            System.out.println(c);
        }
    }
}
