/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.codeup.registroacademico.domain;

/**
 *
 * @author Coder
 */
import java.util.List; 

public class Estudiante {
    private final String id;
    private String nombre;
    private int edad;
    private List<Nota> notas;
    
    public Estudiante(String nombre, int edad, List<Nota> notas){
        
        this.nombre = nombre;
        this.edad = edad;
        this.notas = notas;
    }
    
    /*/Calcula el promedio de las tres notas
    public double calcularPromedio(){
        return (nota1 + nota2 + nota3) / 3.0;
    }
    
    //Devuelve la nota más alta
    public double notaMaxima(){
        return Math.max(nota1, Math.max(nota2, nota3));
    }
    
    //Indica si el estudiante está aprobado (promedio
    public boolean estaAprobado() {
        return calcularPromedio() >=3.0;
    }/*/
     
}
