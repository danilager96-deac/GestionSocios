package model;

import java.time.LocalDate;

public class Cuota {
    private int id;
    private int socioId;
    private LocalDate fecha;
    private double importe;
    private boolean pagado;

    public Cuota() {}

    public Cuota(int id, int socioId, LocalDate fecha, double importe, boolean pagado) {
        this.id = id;
        this.socioId = socioId;
        this.fecha = fecha;
        this.importe = importe;
        this.pagado = pagado;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getSocioId() { return socioId; }
    public void setSocioId(int socioId) { this.socioId = socioId; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public double getImporte() { return importe; }
    public void setImporte(double importe) { this.importe = importe; }
    public boolean isPagado() { return pagado; }
    public void setPagado(boolean pagado) { this.pagado = pagado; }
}
