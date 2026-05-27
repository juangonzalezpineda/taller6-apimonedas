package apimonedas.interfaces;

import java.util.List;
import apimonedas.entidades.Moneda;

public interface IMonedaServicio {
    public List<Moneda> listar();
    public Moneda obtener(long id);
    public Moneda guardar(Moneda moneda);
    public void eliminar(long id);
}