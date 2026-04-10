/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clatzi;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class Plan extends Producto {

    private float valorMaximoCurso;

    public Plan(int id, String nombre, LocalDate fechaInicio, float valor) {
        super(id, nombre, fechaInicio, fechaInicio, true, valor);
        this.valorMaximoCurso = valorMaximoCurso;
    }
    public float getValorMaximoCurso() {
    return valorMaximoCurso;
}

}
