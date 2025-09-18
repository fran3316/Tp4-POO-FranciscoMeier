/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package empleado;

import static empleado.Empleado.mostrarTotalEmpleados;

/**
 *
 * @author Fran
 */
public class Main {


    public static void main(String[] args) {
        Empleado empleado1 = new Empleado(12, "Francisco", "cajero",1400);
        Empleado empleado2 = new Empleado("Carlos", "gerente");
        Empleado empleado3 = new Empleado(12, "Jose", "repositor",1200);
        empleado1.actualizarSalario(50);
        empleado2.actualizarSalario(3000.2);
        System.out.println(empleado1.toString());
        System.out.println(empleado2.toString());
        System.out.println(empleado3.toString());
        mostrarTotalEmpleados();
    }
    
}
