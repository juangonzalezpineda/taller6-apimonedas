package apimonedas.servicios;

import java.util.List;
import org.springframework.stereotype.Service;
import apimonedas.entidades.Moneda;
import apimonedas.interfaces.IMonedaServicio;
import apimonedas.repositorios.MonedaRepositorio;

@Service
public class MonedaServicio implements IMonedaServicio {

    private MonedaRepositorio repositorio;

    public MonedaServicio(MonedaRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public List<Moneda> listar() { return repositorio.findAll(); }

    @Override
    public Moneda obtener(long id) { return repositorio.findById(id).orElse(null); }

    @Override
    public Moneda guardar(Moneda moneda) { return repositorio.save(moneda); }

    @Override
    public void eliminar(long id) { repositorio.deleteById(id); }
}