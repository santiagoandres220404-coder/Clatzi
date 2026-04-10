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
public class Clatzy {

    private ArrayList<Cliente> clientes;
    private ArrayList<Instructor> instructores;
    private ArrayList<Curso> cursos;
    private ArrayList<Plan> planes;

    public Clatzy() {
        this.clientes = new ArrayList<>();
        this.instructores = new ArrayList<>();
        this.cursos = new ArrayList<>();
        this.planes = new ArrayList<>();
    }

    public void addCliente(String nombre, String cedula, String telefono, String email) {
        Cliente c = new Cliente(nombre, cedula, telefono, email);
        clientes.add(c);
    }

    public void addInstructor(String nombre, String cedula, String telefono, String email) {
        Instructor i = new Instructor(nombre, cedula, telefono, email);
        instructores.add(i);
    }

    public void addCurso(int id, String nombre, LocalDate fecha, float valor, Instructor instructor) {
        Curso c = new Curso(id, nombre, fecha, valor, instructor);
        cursos.add(c);
        instructor.getCursos().add(c);
    }

    public void addPlan(String nombre, LocalDate fecha, int id, float valor) {
        Plan p = new Plan(id, nombre, fecha, valor);
        planes.add(p);
    }

    public Cliente getCliente(int index) {
        return clientes.get(index);
    }

    public Instructor getInstructor(int index) {
        return instructores.get(index);
    }

    public Curso getCurso(int index) {
        return cursos.get(index);
    }

    public Plan getPlan(int index) {
        return planes.get(index);
    }

    public void comprarPlan(Cliente cliente, Plan plan, LocalDate date) {

        // crear relación PlanCliente
        PlanCliente pc = new PlanCliente(
                0,
                "Plan de " + cliente.getNombre(),
                java.time.LocalDate.now(),
                plan.getValor(),
                cliente,
                plan
        );

        cliente.getPlanes().add(pc);
    }

    public void comprarCurso(Cliente cliente, Curso curso, LocalDate valor, int par) {

        // 1. Verificar si ya tiene el curso
        for (ProductoCliente pc : cliente.getProductos()) {
            if (pc.getCurso().equals(curso)) {
                System.out.println("El cliente ya tiene este curso");
                return;
            }
        }

        // 2. CASO: COMPRA CON PLAN (valor == null)
        if (valor == null) {

            // buscar plan activo del cliente
            if (!cliente.getPlanes().isEmpty()) {

                PlanCliente planCliente = cliente.getPlan(0);
                Plan plan = planCliente.getPlan();

                if (curso.getValor() <= plan.getValorMaximoCurso()) {

                    ProductoCliente pc = new ProductoCliente(
                            0,
                            "Curso " + curso.getNombre(),
                            java.time.LocalDate.now(),
                            0);

                    cliente.getProductos().add(pc);

                } else {
                    System.out.println("El plan no cubre este curso, debe comprar en efectivo");
                }

            } else {
                System.out.println("No tiene plan activo");
            }

            return;
        }

        if (valor == curso.getValor()) {
            System.out.println("El valor no es exacto, no se puede comprar");
            return;
        } else {
        }

        ProductoCliente pc = new ProductoCliente(
                0,
                "Curso " + curso.getNombre(),
                java.time.LocalDate.now(),
                0);

        cliente.getProductos().add(pc);
    }
    public Cliente getClienteMayorIngreso() {

    Cliente mejor = null;
    float max = 0;

    for (Cliente c : clientes) {
        float total = 0;

        for (ProductoCliente pc : c.getProductos()) {
            total += pc.getValor();
        }

        if (total > max) {
            max = total;
            mejor = c;
        }
    }

    return mejor;
}
}
