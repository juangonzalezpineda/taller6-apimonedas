package apimonedas.servicios;

import java.util.List;
import org.springframework.stereotype.Service;
import apimonedas.entidades.Pais;
import apimonedas.interfaces.IPaisServicio;
import apimonedas.repositorios.PaisRepositorio;

@Service
public class PaisServicio implements IPaisServicio {

    private PaisRepositorio repositorio;

    public PaisServicio(PaisRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public List<Pais> listar() { return repositorio.findAll(); }

    @Override
    public Pais obtener(long id) { return repositorio.findById(id).orElse(null); }

    @Override
    public Pais guardar(Pais pais) { return repositorio.save(pais); }

    @Override
    public void eliminar(long id) { repositorio.deleteById(id); }
}