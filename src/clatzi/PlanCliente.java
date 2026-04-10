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
public class PlanCliente extends Producto {

    private Cliente cliente;
    private Plan plan;

    public PlanCliente(int id, String nombre, LocalDate fechaInicio, float valor, Cliente cliente, Plan plan) {
        super(id, nombre, fechaInicio, fechaInicio, true,  valor);
        this.cliente = cliente;
        this.plan = plan;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public Plan getPlan() {
        return plan;
    }
}
