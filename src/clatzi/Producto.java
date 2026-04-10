/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clatzi;

import java.time.LocalDate;

/**
 *
 * @author User
 */
public class Producto {
   protected int id;
   protected String nombre;
   protected LocalDate fechaInicio;
   protected LocalDate fechaFin;
   protected boolean estadoActivo;
   protected float valor;
   
   public Producto (int id, String nombre, LocalDate fechaInicio, LocalDate fechaFinal, boolean estadoActivo, float valor){
       this.id = id;
       this.nombre = nombre;
       this.fechaInicio = fechaInicio;
       this.fechaFin = fechaFin;
       this.estadoActivo = estadoActivo;
       this.valor = valor;
   }
   
   public int getId() {
    return id;
}

public String getNombre() {
    return nombre;
}

public LocalDate getFechaInicio() {
    return fechaInicio;
}

public LocalDate getFechaFin() {
    return fechaFin;
}

public boolean isEstadoActivo() {
    return estadoActivo;
}

public float getValor() {
    return valor;
}
public void setEstadoActivo(boolean estadoActivo) {
    this.estadoActivo = estadoActivo;
}
}
