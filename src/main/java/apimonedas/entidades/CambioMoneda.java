package apimonedas.entidades;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "cambiomoneda")
@IdClass(CambioMonedaId.class)
public class CambioMoneda {

    @Id
    @ManyToOne
    @JoinColumn(name = "idmoneda", referencedColumnName = "id")
    private Moneda idmoneda;

    @Id
    @Column(name = "fecha")
    private LocalDate fecha;

    @Column(name = "cambio")
    private float cambio;

    public CambioMoneda() {}

    public CambioMoneda(Moneda idmoneda, LocalDate fecha, float cambio) {
        this.idmoneda = idmoneda;
        this.fecha = fecha;
        this.cambio = cambio;
    }

    public Moneda getIdmoneda() { return idmoneda; }
    public void setIdmoneda(Moneda idmoneda) { this.idmoneda = idmoneda; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public float getCambio() { return cambio; }
    public void setCambio(float cambio) { this.cambio = cambio; }
}