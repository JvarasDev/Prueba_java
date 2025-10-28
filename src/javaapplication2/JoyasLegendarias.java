/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication2;

/**
 *
 * @author Duoc
 */
public class JoyasLegendarias  implements    BendicionValar            {
    private int codigo;
    private String nombre;
    private int valor_poder_magico;
    private int peso;
    private String tipo;
    private String metal_precioso;
    private String gema_inscrutada;

    public JoyasLegendarias(int codigo, String nombre, int valor_poder_magico, int peso, String tipo, String metal_precioso, String gema_inscrutada) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.valor_poder_magico = valor_poder_magico;
        this.peso = peso;
        this.tipo = tipo;
        this.metal_precioso = metal_precioso;
        this.gema_inscrutada = gema_inscrutada;
    }

    public JoyasLegendarias() {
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

    public String getMetal_precioso() {
        return metal_precioso;
    }

    public void setMetal_precioso(String metal_precioso) {
        this.metal_precioso = metal_precioso;
    }

    public String getGema_inscrutada() {
        return gema_inscrutada;
    }

    public void setGema_inscrutada(String gema_inscrutada) {
        this.gema_inscrutada = gema_inscrutada;
    }

    @Override
    public void aplicar_vendicion() {
      if( peso <=5 ){
     int   total  =  valor_poder_magico * bono;
     int final_total= valor_poder_magico + total;
     
          System.out.println("el valor magico actualizado es:     "  +  final_total    );
          
      }
    }
    
    
    
    
    
    
    
}
