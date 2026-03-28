/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller.camioneta;

/**
 *
 * @author aula6
 */
public class Propietario {
    private String nombre;
    private String cedula;
    private int edad;
    private String tipoLicencia;
    private int añosExperiencia;

    public Propietario(String nombre, String cedula, int edad, String tipoLicencia, int añosExperiencia) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.edad = edad;
        this.tipoLicencia = tipoLicencia;
        this.añosExperiencia = añosExperiencia;
    }

    // (Getters y Setters aquí)

    public void conducir() { System.out.println(nombre + " está manejando."); }
    public void estacionar() { System.out.println("Buscando lugar para parquear."); }
    public void mostrarLicencia() { System.out.println("Licencia tipo: " + tipoLicencia); }
    public void renovarSeguro() { System.out.println("Seguro renovado exitosamente."); }
    public void pagarPeaje() { System.out.println("Peaje pagado."); }

    String getNombre() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

