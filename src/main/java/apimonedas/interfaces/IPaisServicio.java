package apimonedas.interfaces;

import java.util.List;
import apimonedas.entidades.Pais;

public interface IPaisServicio {
    public List<Pais> listar();
    public Pais obtener(long id);
    public Pais guardar(Pais pais);
    public void eliminar(long id);
}