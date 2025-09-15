package com.gestorcitas.model;
import java.util.ArrayList;

public class Citas {
    private String nombre;
    private String apellido;
    private String motivo;
    private String fecha;
    private boolean confirmacion;
    private static ArrayList<Citas> citasGuardadas = new ArrayList<>();

    public Citas(){    }
    //Sobrecarga del metodo
    public Citas(String nombre, String apellido, String motivo, String fecha){
        this.nombre= nombre;
        this.apellido = apellido;
        this.motivo = motivo;
        this.fecha = fecha;
        this.confirmacion= false;
    }
    //setters
    public void setNombre(String nombre) { this.nombre = nombre;}

    public void setApellido(String apellido) { this.apellido = apellido;}

    public void setMotivo(String motivo) { this.motivo = motivo;}

    public void setFecha(String fecha) { this.fecha = fecha;}

    public void setconfirmacion(boolean confirmacion) { this.confirmacion = confirmacion;}
    //getters
    public String getNombre() { return nombre;}

    public String getApellido() { return apellido;}

    public String getMotivo() { return motivo;}

    public String getFecha() { return fecha;}

    public boolean getConfirmacion() { return confirmacion;}

    public static ArrayList<Citas> getCitasGuardadas() { return citasGuardadas;}

    public void guardarCita(){
        citasGuardadas.add(this);
    }

    public static void buscarPorNombre(String nombreBuscado) {
        boolean encontrado = false;

        for (Citas m : citasGuardadas) {
            if (m.nombre.equalsIgnoreCase(nombreBuscado)) {
                System.out.println(m);
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontraron citas para el nombre: " + nombreBuscado);
        }
    }

    public static void actualizarPorNombre(String nombreBuscado) {
        boolean encontrado = false;

        for (Citas c : citasGuardadas) {
            if (c.getNombre().equalsIgnoreCase(nombreBuscado)) {
                System.out.println("Cita encontrada: " + c);
                System.out.println("Ingrese nuevos datos (deje en blanco para mantener el actual):");

                System.out.print("Nuevo nombre: ");
                String nuevoNombre = ScannerComunitario.skinner.nextLine();
                if (!nuevoNombre.isEmpty())
                    c.setNombre(nuevoNombre);

                System.out.print("Nuevo apellido: ");
                String nuevoApellido = ScannerComunitario.skinner.nextLine();
                if (!nuevoApellido.isEmpty())
                    c.setApellido(nuevoApellido);

                System.out.print("Nuevo motivo: ");
                String nuevoMotivo = ScannerComunitario.skinner.nextLine();
                if (!nuevoMotivo.isEmpty())
                    c.setMotivo(nuevoMotivo);

                System.out.print("Nueva fecha: ");
                String nuevaFecha = ScannerComunitario.skinner.nextLine();
                if (!nuevaFecha.isEmpty())
                    c.setFecha(nuevaFecha);

                System.out.println("✅ Cita actualizada: " + c);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontró ninguna cita con el nombre: " + nombreBuscado);
        }
    }


    @Override
    public String toString() {
        return "Cita{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", motivo='" + motivo + '\'' +
                ", fecha='" + fecha + '\'' +
                '}';
    }
}
