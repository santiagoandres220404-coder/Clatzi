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
public class Curso extends Producto {

    private ArrayList<Instructor> instructores;
    private ArrayList<ProductoCliente> productosCliente;

    public Curso(int id, String nombre, LocalDate fechaInicio, float valor, Instructor instructor) {
        super(id, nombre, fechaInicio, fechaInicio, true, valor);
        this.instructores = new ArrayList<>();
        this.productosCliente = new ArrayList<>();
        this.instructores.add(instructor);
    }

    public ArrayList<Instructor> getInstructores() {
        return instructores;
    }

    public ArrayList<ProductoCliente> getProductosCliente() {
        return productosCliente;
    }

}
