/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.examenpracticodwa;

/**
 *
 * @author Isaac
 */
public class Aula {
    private int id;
    private String nombre;
    private TipoAula tipo;

    public Aula(int id, String nombre, TipoAula tipo) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public TipoAula getTipo() { return tipo; }

    @Override
    public String toString() {
        return id + ". " + nombre + " (" + tipo + ")";
    }
}
