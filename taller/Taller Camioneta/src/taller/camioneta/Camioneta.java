/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller.camioneta;

/**
 *
 * @author aula6
 */
public class Camioneta {

    private String marca;
    private String modelo;
    private String color;
    private double capacidadCarga; // en toneladas
    private boolean es4x4;

  
    public Camioneta(String marca, String modelo, String color, double capacidadCarga, boolean es4x4) {
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
        this.capacidadCarga = capacidadCarga;
        this.es4x4 = es4x4;
    }


    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
  

    public void encender() { System.out.println("La camioneta está encendida."); }
    public void acelerar() { System.out.println("Acelerando motor..."); }
    public void frenar() { System.out.println("Frenado de emergencia activado."); }
    public void activar4x4() { System.out.println("Tracción total activada."); }
    public void cargarMercancia() { System.out.println("Cargando la batea..."); }
}

