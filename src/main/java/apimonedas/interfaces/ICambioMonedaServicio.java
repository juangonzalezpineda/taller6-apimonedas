package apimonedas.interfaces;

import java.time.LocalDate;
import java.util.List;
import apimonedas.entidades.CambioMoneda;

public interface ICambioMonedaServicio {
    public List<CambioMoneda> listar();
    public CambioMoneda guardar(CambioMoneda cambioMoneda);
    public void eliminar(long idMoneda, LocalDate fecha);
    public List<CambioMoneda> listarPorPeriodo(String sigla, LocalDate desde, LocalDate hasta);
}