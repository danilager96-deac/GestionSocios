package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Reserva {
    private int id;
    private int socioId;
    private int instalacionId;
    private LocalDate fechaReserva;
    private LocalTime horaInicio;
    private LocalTime horaFin;

    public Reserva() {}

    public Reserva(int id, int socioId, int instalacionId, LocalDate fechaReserva,
                   LocalTime horaInicio, LocalTime horaFin) {
        this.id = id;
        this.socioId = socioId;
        this.instalacionId = instalacionId;
        this.fechaReserva = fechaReserva;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getSocioId() { return socioId; }
    public void setSocioId(int socioId) { this.socioId = socioId; }
    public int getInstalacionId() { return instalacionId; }
    public void setInstalacionId(int instalacionId) { this.instalacionId = instalacionId; }
    public LocalDate getFechaReserva() { return fechaReserva; }
    public void setFechaReserva(LocalDate fechaReserva) { this.fechaReserva = fechaReserva; }
    public LocalTime getHoraInicio() { return horaInicio; }
    public void setHoraInicio(LocalTime horaInicio) { this.horaInicio = horaInicio; }
    public LocalTime getHoraFin() { return horaFin; }
    public void setHoraFin(LocalTime horaFin) { this.horaFin = horaFin; }
}
