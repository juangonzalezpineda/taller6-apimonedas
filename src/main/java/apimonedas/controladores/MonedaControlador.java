package apimonedas.controladores;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import apimonedas.entidades.Moneda;
import apimonedas.interfaces.IMonedaServicio;

@RestController
@RequestMapping("/api/monedas")
public class MonedaControlador {

    private IMonedaServicio servicio;

    public MonedaControlador(IMonedaServicio servicio) {
        this.servicio = servicio;
    }

    @CrossOrigin(origins = "*")
    @RequestMapping(value = "/listar", method = RequestMethod.GET)
    public List<Moneda> listar() { return servicio.listar(); }

    @CrossOrigin(origins = "*")
    @RequestMapping(value = "/obtener/{id}", method = RequestMethod.GET)
    public Moneda obtener(@PathVariable long id) { return servicio.obtener(id); }

    @CrossOrigin(origins = "*")
    @RequestMapping(value = "/agregar", method = RequestMethod.POST)
    public Moneda agregar(@RequestBody Moneda moneda) { return servicio.guardar(moneda); }

    @CrossOrigin(origins = "*")
    @RequestMapping(value = "/actualizar/{id}", method = RequestMethod.PUT)
    public Moneda actualizar(@PathVariable long id, @RequestBody Moneda moneda) {
        moneda.setId(id);
        return servicio.guardar(moneda);
    }

    @CrossOrigin(origins = "*")
    @RequestMapping(value = "/eliminar/{id}", method = RequestMethod.DELETE)
    public void eliminar(@PathVariable long id) { servicio.eliminar(id); }
}