package apimonedas.entidades;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public class CambioMonedaId implements Serializable {

    private long idmoneda;
    private LocalDate fecha;

    public CambioMonedaId() {}

    public CambioMonedaId(long idmoneda, LocalDate fecha) {
        this.idmoneda = idmoneda;
        this.fecha = fecha;
    }

    public long getIdmoneda() { return idmoneda; }
    public void setIdmoneda(long idmoneda) { this.idmoneda = idmoneda; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CambioMonedaId)) return false;
        CambioMonedaId that = (CambioMonedaId) o;
        return idmoneda == that.idmoneda && Objects.equals(fecha, that.fecha);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idmoneda, fecha);
    }
}
