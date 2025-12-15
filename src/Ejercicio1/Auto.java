/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio1;

/**
 *
 * @author martorarm
 */
public class Auto extends Vehiculo {
    
    private String tipoCombustible;

    public String getTipoCombustible() {
        return tipoCombustible;
    }

    public void setTipoCombustible(String tipoCombustible) {
        this.tipoCombustible = tipoCombustible;
    }

    @Override
    public String mostrarInfo() {
        return "AUTO - Marca: " + getMarca() +
               " Color: " + getColor() + 
               " Tipo de combustible: " + tipoCombustible;
    }
}