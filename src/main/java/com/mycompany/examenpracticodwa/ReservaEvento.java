/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.examenpracticodwa;
import java.time.LocalDate;
import java.time.LocalTime;
/**
 *
 * @author Isaac
 */
public class ReservaEvento extends Reserva{
     private TipoEvento tipoEvento;

    public ReservaEvento(int id, Aula aula, String responsable,
                         LocalDate fecha, LocalTime inicio, LocalTime fin,
                         TipoEvento tipoEvento) {
        super(id, aula, responsable, fecha, inicio, fin);
        this.tipoEvento = tipoEvento;
    }

    @Override
    public String toString() {
        return super.toString() + ", Tipo de evento: " + tipoEvento;
    }
}
