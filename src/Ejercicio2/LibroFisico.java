/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio2;

/**
 *
 * @author martorarm
 */
public class LibroFisico extends Libro {

    private int numeroPaginas;

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    @Override
    public String mostrarInfo() {
        return "LIBRO FÍSICO" +
               " - Título: " + getTitulo() +
               " Autor: " + getAutor() +
               " Número de páginas: " + numeroPaginas;
    }
}