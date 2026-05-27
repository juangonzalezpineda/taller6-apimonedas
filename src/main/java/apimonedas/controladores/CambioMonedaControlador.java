package apimonedas.controladores;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.*;
import apimonedas.entidades.CambioMoneda;
import apimonedas.interfaces.ICambioMonedaServicio;

@RestController
@RequestMapping("/api/cambios")
public class CambioMonedaControlador {

    private ICambioMonedaServicio servicio;

    public CambioMonedaControlador(ICambioMonedaServicio servicio) {
        this.servicio = servicio;
    }

    @CrossOrigin(origins = "*")
    @RequestMapping(value = "/listar", method = RequestMethod.GET)
    public List<CambioMoneda> listar() { return servicio.listar(); }

    @CrossOrigin(origins = "*")
    @RequestMapping(value = "/agregar", method = RequestMethod.POST)
    public CambioMoneda agregar(@RequestBody CambioMoneda cambioMoneda) { return servicio.guardar(cambioMoneda); }

    @CrossOrigin(origins = "*")
    @RequestMapping(value = "/eliminar/{idMoneda}/{fecha}", method = RequestMethod.DELETE)
    public void eliminar(@PathVariable long idMoneda, @PathVariable LocalDate fecha) {
        servicio.eliminar(idMoneda, fecha);
    }

    @CrossOrigin(origins = "*")
    @RequestMapping(value = "/listarporperiodo", method = RequestMethod.GET)
    public List<CambioMoneda> listarPorPeriodo(@RequestBody Map<String, String> filtro) {
        String sigla = filtro.get("sigla");
        LocalDate desde = LocalDate.parse(filtro.get("desde"));
        LocalDate hasta = LocalDate.parse(filtro.get("hasta"));
        return servicio.listarPorPeriodo(sigla, desde, hasta);
    }
}