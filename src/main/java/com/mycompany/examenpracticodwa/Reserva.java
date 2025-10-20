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
public abstract class Reserva implements Validable {
     protected int id;
    protected Aula aula;
    protected String responsable;
    protected LocalDate fecha;
    protected LocalTime horaInicio;
    protected LocalTime horaFin;
    protected EstadoReserva estado;

    public Reserva(int id, Aula aula, String responsable, LocalDate fecha,
                   LocalTime horaInicio, LocalTime horaFin) {
        this.id = id;
        this.aula = aula;
        this.responsable = responsable;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.estado = EstadoReserva.ACTIVA;
    }

    public Aula getAula() { return aula; }
    public LocalDate getFecha() { return fecha; }
    public LocalTime getHoraInicio() { return horaInicio; }
    public LocalTime getHoraFin() { return horaFin; }
    public EstadoReserva getEstado() { return estado; }
    public void cancelar() { estado = EstadoReserva.CANCELADA; }

    @Override
    public void validar() throws Exception {
        if (horaFin.isBefore(horaInicio)) {
            throw new Exception("La hora de fin no puede ser antes que la de inicio.");
        }
    }

    @Override
    public String toString() {
        return id + ". Aula: " + aula.getNombre() +
               ", Fecha: " + fecha +
               ", Horario: " + horaInicio + " - " + horaFin +
               ", Responsable: " + responsable +
               ", Estado: " + estado;
    }
}
