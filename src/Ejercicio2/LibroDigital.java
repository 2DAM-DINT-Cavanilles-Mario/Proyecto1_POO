/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio2;

/**
 *
 * @author martorarm
 */
public class LibroDigital extends Libro {

    private double tamañoArchivo; // En MB

    public double getTamanoArchivo() {
        return tamañoArchivo;
    }

    public void setTamanoArchivo(double tamanoArchivo) {
        this.tamañoArchivo = tamanoArchivo;
    }

    @Override
    public String mostrarInfo() {
        return "LIBRO DIGITAL" +
               " - Título: " + getTitulo() + 
               " Autor: " + getAutor() +
               " Tamaño del archivo: " + tamañoArchivo + " MB";
    }
}