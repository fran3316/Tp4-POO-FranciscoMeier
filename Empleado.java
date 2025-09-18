/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package empleado;

/**
 *
 * @author Fran
 */
public class Empleado {

   private int id;
   private String nombre;
   private String puesto;
   private double salario;
   private static int totalEmpleados = 0;
   
   //Constructores
   
   public Empleado(int id, String nombre, String puesto, double salario){
       this.id = id;
       this.nombre = nombre;
       this.puesto = puesto;
       this.salario = salario;
       totalEmpleados++; // cada vez que se crea un empleado aumenta en 1 totalEmpleados.  
   }
   
   public Empleado(String nombre, String puesto){
       
       this(0000,nombre,puesto,1.0);
       totalEmpleados++; // cada vez que se crea un empleado aumenta en 1 totalEmpleados.   
   }
   
   //Metodos
   
   public void actualizarSalario(int Porcentaje){
       this.salario = salario +(salario *Porcentaje/100);
   }
   
     public void actualizarSalario(double dineroEnPesos){
       this.salario = salario + dineroEnPesos;
   }
   //Metodo toString()
   
   public String toString(){
       return "Empleado[id: "+ id+", nombre: "+nombre+", puesto: "+puesto+", salario:"+salario+"]";
   }
   //Metodo static
   public static void mostrarTotalEmpleados(){
       System.out.println(Empleado.totalEmpleados);
   }
  //Metodos getters
   
   public int  getId(){
       return id;
   }
   
   public String getNombre(){
       return nombre;
   }
   
   public String getPuesto(){
       return puesto;
   }
   
   public double getSalario(){
       return salario;
   }
   
   //Metodos setters
   
   public void setId(int id){
       this.id = id;
   }
    public void setNombre(String nombre){
       this.nombre = nombre;
   }
    public void setPuesto(String puesto){
       this.puesto = puesto;
   }
   public void setSalario(double salario){
       this.salario = salario;
   }
   
    public static void main(String[] args) {
        Empleado empleado1 = new Empleado(1,"francisco","encargado",1000);
        System.out.println(empleado1.toString());
        mostrarTotalEmpleados();
    }
    
}
