/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author Asus
 */
public class ejefifteen {
    private String nombre;
    private String curso;
    private double calificacion1;
    private double calificacion2;
    private double calificacion3;

    public ejefifteen(String nombre, String curso, double calificacion1, double calificacion2, double calificacion3) {
        this.nombre = nombre;
        this.curso = curso;
        this.calificacion1 = calificacion1;
        this.calificacion2 = calificacion2;
        this.calificacion3 = calificacion3;
    }

    public double calcularPromedio() {
        return (calificacion1 + calificacion2 + calificacion3) / 3;
    }

    public String determinarEstado() {
        double promedio = calcularPromedio();
        if (promedio >= 6) {
            return "Aprobado";
        } else {
            return "Reprobado";
        }
    }

    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Curso: " + curso);
        System.out.println("Promedio: " + calcularPromedio());
        System.out.println("Estado: " + determinarEstado());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese el curso matriculado: ");
        String curso = sc.nextLine();

        System.out.print("Ingresa la primera calificacion: ");
        double calificacion1 = sc.nextDouble();

        System.out.print("Ingrese la segunda calificacion: ");
        double calificacion2 = sc.nextDouble();

        System.out.print("Ingrese la tercera calificacion: ");
        double calificacion3 = sc.nextDouble();

        ejefifteen estudiante = new ejefifteen (nombre, curso, calificacion1, calificacion2, calificacion3);

        estudiante.mostrarInformacion();
    }
}


