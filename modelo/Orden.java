/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author estudiante
 */
public class Orden {
    private int numero;
    private String placa;
    private String cliente;
    private int cilindraje;
    private String especialidad;
    private Mecanico mecanico;
    private String estado;

    public Orden(int numero, String placa, String cliente, int cilindraje, String especialidad) {
        this.numero = numero;
        this.placa = placa;
        this.cliente = cliente;
        this.cilindraje = cilindraje;
        this.especialidad = especialidad;
        this.mecanico = null;
        this.estado = "EN ESPERA";
    }

    public int getNumero() { 
        return numero; 
    
    }
    public String getPlaca() { 
        return placa; 
        
    }
    
    public String getCliente() {
        return cliente; 
    }
    
    public int getCilindraje() { 
        return cilindraje; 
    }
    
    public String getEspecialidad() {
        return especialidad; 
    }
    
    public Mecanico getMecanico() { 
        return mecanico; 
    
    }
    
    public void setMecanico(Mecanico mecanico) {
        this.mecanico = mecanico; 
    }
    
    public String getEstado() {
        return estado; 
    }
    public void setEstado(String estado) {
        this.estado = estado; 
    }

    @Override
    public String toString() {
        return numero + " (" + placa + ", " + cilindraje + " cc, " + especialidad + ")";
    }
}
