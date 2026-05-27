package apimonedas.servicios;

import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;
import apimonedas.entidades.CambioMoneda;
import apimonedas.entidades.CambioMonedaId;
import apimonedas.interfaces.ICambioMonedaServicio;
import apimonedas.repositorios.CambioMonedaRepositorio;

@Service
public class CambioMonedaServicio implements ICambioMonedaServicio {

    private CambioMonedaRepositorio repositorio;

    public CambioMonedaServicio(CambioMonedaRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public List<CambioMoneda> listar() { return repositorio.findAll(); }

    @Override
    public CambioMoneda guardar(CambioMoneda cambioMoneda) { return repositorio.save(cambioMoneda); }

    @Override
    public void eliminar(long idMoneda, LocalDate fecha) {
        repositorio.deleteById(new CambioMonedaId(idMoneda, fecha));
    }

    @Override
    public List<CambioMoneda> listarPorPeriodo(String sigla, LocalDate desde, LocalDate hasta) {
        return repositorio.findBySiglaAndFechaBetween(sigla, desde, hasta);
    }
}