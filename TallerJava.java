/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tallerjava;
import java.util.Scanner;
import javax.swing.JOptionPane;
/**
 *
 * @author Acer
 */
public class TallerJava {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Ejercicio5();
    }
    public static void Ejercicio1(){
    //1.      Calcular la media (promedio) de 5 números.
        Scanner lector = new Scanner(System.in);
    System.out.print("Ingrese el primer numero: ");
    double n1 = lector.nextDouble();
    System.out.print("Ingrese el segundo numero: ");
    double n2 = lector.nextDouble();
    System.out.print("Ingrese el tercer numero: ");
    double n3 = lector.nextDouble();
    System.out.print("Ingrese el cuarto numero: ");
    double n4 = lector.nextDouble();
    System.out.print("Ingrese el quinto numero: ");
    double n5 = lector.nextDouble();
    double suma = n1 + n2 + n3 + n4 + n5;
    double promedio = suma/5;
    System.out.println("El promedio de los numeros es: "+promedio);
    }
    public static void Ejercicio2(){
    /*
    2.      Elaborar un algoritmo para calcular el promedio final de la materia de programacion orientada a objetos.
    Dicha calificación se compone de los siguientes porcentajes.
    20% ----- 1. parcial
    25% ----- 2. parcial
    25% ----- 3. parcial
    10% ----- quizes
    20% ----- proyecto final.
    */
    float parcial1= Float.parseFloat(JOptionPane.showInputDialog("Ingrese la nota del parcial 1:"));
        float parcial2= Float.parseFloat(JOptionPane.showInputDialog("Ingrese la nota del parcial 2:"));
        float parcial3= Float.parseFloat(JOptionPane.showInputDialog("Ingrese la nota del parcial 3:"));
        float quizes= Float.parseFloat(JOptionPane.showInputDialog("Ingrese la nota de los quizes: "));
        float proyecto= Float.parseFloat(JOptionPane.showInputDialog("Ingrese la nota del proyecto: "));
        float valorparcial1 = parcial1 * 0.2f;
        float valorparcial2 = parcial2 * 0.25f;
        float valorparcial3 = parcial3 * 0.25f;
        float valorquizes = quizes * 0.1f;
        float valorproyecto = proyecto * 0.2f;
        float promedio = valorparcial1 + valorparcial2 + valorparcial3 + valorquizes + valorproyecto;
        String notafinal = String.format("%.2f",promedio);
        JOptionPane.showMessageDialog(null, "La nota final de la materia es: "+notafinal);
    }
    public static void Ejercicio3(){
    //3. Calcular el sueldo mensual de un empleado tomando como datos de entrada: el nombre, horas trabajadas y el pago por hora.
    String nombre = JOptionPane.showInputDialog("Ingrese el nombre del empleado: ");
    int horasTrabajadas = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cantidad de horas trabajadas: "));
    double pagoPorHora = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el pago por hora: "));
    double pago = horasTrabajadas*pagoPorHora;
    String sueldo = String.format("%.2f",pago);
    JOptionPane.showMessageDialog(null, "El sueldo mensual de "+nombre+" es: $"+sueldo);
    }
    public static void Ejercicio4(){
    //4. Elaborar un algoritmo para determinar si un número es par o impar.
    int numero = Integer.parseInt(JOptionPane.showInputDialog("Digite un numero: "));
    if (numero % 2 == 0 ){
        JOptionPane.showMessageDialog(null, "El numero es par");
    }else JOptionPane.showMessageDialog(null, "El numero es impar");
    }
    public static void Ejercicio5(){
    //5.      Elaborar un algoritmo para leer 3 números y determinar si uno es la suma de los otros dos
    double n1 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el primer numero: "));
    double n2 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el segundo numero: "));
    double n3 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el tercero numero: "));
    if (n1 == n2 + n3){
        JOptionPane.showMessageDialog(null, "El primer numero es la suma de los otros dos");
    }else if (n2 == n1 + n3){
        JOptionPane.showMessageDialog(null, "El segundo numero es la suma de los otros dos");
    }else if (n3 == n1 + n2){
        JOptionPane.showMessageDialog(null, "El tercer numero es la suma de los otros dos");
    }else {
        JOptionPane.showMessageDialog(null, "Ningun numero es la suma de los otros dos");
    }
    }
}
