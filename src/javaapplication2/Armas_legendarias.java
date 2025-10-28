/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication2;

/**
 *
 * @author Duoc
 */
public class Armas_legendarias {

    private String Material;
    private String encantamiento_esp;
    private int codigo;
    private String nombre;
    private int valor_poder_magico;
    private int peso;
    private String tipo;

    public Armas_legendarias(String Material, String encantamiento_esp, int codigo, String nombre, int valor_poder_magico, int peso, String tipo) {
        this.Material = Material;
        this.encantamiento_esp = encantamiento_esp;
        this.codigo = codigo;
        this.nombre = nombre;
        this.valor_poder_magico = valor_poder_magico;
        this.peso = peso;
        this.tipo = tipo;
    }

    public Armas_legendarias() {
    }

    public String getMaterial() {
        return Material;
    }

    public void setMaterial(String Material) {
        this.Material = Material;
    }

    public String getEncantamiento_esp() {
        return encantamiento_esp;
    }

    public void setEncantamiento_esp(String encantamiento_esp) {
        this.encantamiento_esp = encantamiento_esp;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getValor_poder_magico() {
        return valor_poder_magico;
    }

    public void setValor_poder_magico(int valor_poder_magico) {
        this.valor_poder_magico = valor_poder_magico;
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void aumento_poder_mate() {
        if (Material.equalsIgnoreCase("mithril ")) {
       
        double aumento_poder = 1.25;

        double pal_aumentado = aumento_poder * valor_poder_magico;

        double final_poder = valor_poder_magico + pal_aumentado;

        System.out.println("VALOR AUMENTADO DE PODER A :    " + final_poder);
        }
    }

    @Override
    public String toString() {
        return "Armas_legendarias{" + "Material=" + Material + ", encantamiento_esp=" + encantamiento_esp + ", codigo=" + codigo + ", nombre=" + nombre + ", valor_poder_magico=" + valor_poder_magico + ", peso=" + peso + ", tipo=" + tipo + '}';
    }
    
    

}


