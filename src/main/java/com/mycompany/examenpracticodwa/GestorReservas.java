/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.examenpracticodwa;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
/**
 *
 * @author Isaac
 */
public class GestorReservas {
    private List<Aula> aulas = new ArrayList<>();
    private List<Reserva> reservas = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        new GestorReservas().menu();
    }

    public void menu() {
        int opcion;
        do {
            System.out.println("\n--- GESTOR DE RESERVAS DE AULAS ITCA ---");
            System.out.println("1. Registrar aula");
            System.out.println("2. Listar aulas");
            System.out.println("3. Registrar reserva");
            System.out.println("4. Listar reservas");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> registrarAula();
                case 2 -> listarAulas();
                case 3 -> registrarReserva();
                case 4 -> listarReservas();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private void registrarAula() {
        System.out.print("Ingrese ID: ");
        int id = sc.nextInt(); sc.nextLine();
        System.out.print("Nombre del aula: ");
        String nombre = sc.nextLine();
        System.out.print("Tipo (1-TEORICA, 2-LABORATORIO, 3-AUDITORIO): ");
        int t = sc.nextInt(); sc.nextLine();
        TipoAula tipo = TipoAula.values()[t - 1];
        aulas.add(new Aula(id, nombre, tipo));
        System.out.println("Aula registrada exitosamente.");
    }

    private void listarAulas() {
        if (aulas.isEmpty()) {
            System.out.println("No hay aulas registradas.");
            return;
        }
        aulas.forEach(System.out::println);
    }

    private void registrarReserva() {
        try {
            if (aulas.isEmpty()) {
                System.out.println("Debe registrar aulas primero.");
                return;
            }

            listarAulas();
            System.out.print("Seleccione ID de aula: ");
            int idAula = sc.nextInt();
            sc.nextLine();

            Aula aula = aulas.stream()
                    .filter(a -> a.getId() == idAula)
                    .findFirst()
                    .orElseThrow(() -> new Exception("Aula no encontrada."));

            System.out.print("Responsable: ");
            String resp = sc.nextLine();

            System.out.print("Fecha (YYYY-MM-DD): ");
            LocalDate fecha = LocalDate.parse(sc.nextLine());

            System.out.print("Hora inicio (HH:MM): ");
            LocalTime inicio = LocalTime.parse(sc.nextLine());

            System.out.print("Hora fin (HH:MM): ");
            LocalTime fin = LocalTime.parse(sc.nextLine());

            System.out.print("Tipo de reserva (1-Clase, 2-Práctica, 3-Evento): ");
            int tipoR = sc.nextInt();
            sc.nextLine();

            Reserva r;
            if (tipoR == 1) {
                r = new ReservaClase(reservas.size() + 1, aula, resp, fecha, inicio, fin);
            } else if (tipoR == 2) {
                r = new ReservaPractica(reservas.size() + 1, aula, resp, fecha, inicio, fin);
            } else {
                System.out.print("Tipo de evento (1-CONFERENCIA, 2-TALLER, 3-REUNION): ");
                int te = sc.nextInt();
                sc.nextLine();
                r = new ReservaEvento(reservas.size() + 1, aula, resp, fecha, inicio, fin,
                        TipoEvento.values()[te - 1]);
            }

            // Verificar conflicto de horarios
            for (Reserva ex : reservas) {
                if (ex.getAula().equals(aula) && ex.getFecha().equals(fecha) &&
                        !(fin.isBefore(ex.getHoraInicio()) || inicio.isAfter(ex.getHoraFin()))) {
                    System.out.println("Conflicto de horario detectado. Reserva no registrada.");
                    return;
                }
            }

            r.validar();
            reservas.add(r);
            System.out.println("Reserva registrada correctamente.");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void listarReservas() {
        if (reservas.isEmpty()) {
            System.out.println("No hay reservas registradas.");
            return;
        }
        reservas.forEach(System.out::println);
    }
}
