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
public class ProductoCliente extends Producto {

    private boolean estadoAprobado;
    private int nivelAvance;
    private Cliente cliente;
    private Curso curso;

    public ProductoCliente(int id, String nombre, LocalDate fechaInicio, int valor) {
        super(id, nombre, fechaInicio, fechaInicio, true, valor);
        this.estadoAprobado = false;
        this.nivelAvance = 0;
        this.cliente = cliente;
        this.curso = curso;
    }

    public boolean isEstadoAprobado() {
        return estadoAprobado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Curso getCurso() {
        return curso;
    }

    public float getNivelAvance() {
        return nivelAvance;
    }
}
