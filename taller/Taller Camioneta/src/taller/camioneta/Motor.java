/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller.camioneta;

/**
 *
 * @author aula6
 */
public class Motor {
    private String tipoCombustible;
    private int cilindrada;
    private int caballosFuerza;
    private String serie;
    private boolean turbo;

    public Motor(String tipoCombustible, int cilindrada, int caballosFuerza, String serie, boolean turbo) {
        this.tipoCombustible = tipoCombustible;
        this.cilindrada = cilindrada;
        this.caballosFuerza = caballosFuerza;
        this.serie = serie;
        this.turbo = turbo;
    }

    public void inyectarCombustible() { System.out.println("Inyectando gasolina..."); }
    public void refrigerar() { System.out.println("Sistema de enfriamiento activo."); }
    public void generarTorque() { System.out.println("Generando fuerza mecánica."); }
    public void realizarMantenimiento() { System.out.println("Cambiando aceite del motor."); }
    public void apagar() { System.out.println("Motor detenido."); }

    String getTipoCombustible() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
