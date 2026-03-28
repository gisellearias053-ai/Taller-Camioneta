/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package taller.camioneta;

/**
 *
 * @author aula6
 */
public class TallerCamioneta {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic herepublic class Main {
    
        Camioneta miTroca = new Camioneta("Toyota", "Hilux", "Blanco", 1.2, true);
        Motor miMotor = new Motor("Diesel", 2800, 204, "V6-990", true);
        Propietario conductor = new Propietario("Carlos Pérez", "123456", 35, "B2", 10);

        // Imprimir 1 atributo de cada objeto
        System.out.println("Marca de la camioneta: " + miTroca.getMarca());
        System.out.println("Tipo de combustible del motor: " + miMotor.getTipoCombustible());
        System.out.println("Nombre del propietario: " + conductor.getNombre());
    }
}

