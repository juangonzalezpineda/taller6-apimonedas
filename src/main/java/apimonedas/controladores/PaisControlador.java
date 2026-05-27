package apimonedas.controladores;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import apimonedas.entidades.Pais;
import apimonedas.interfaces.IPaisServicio;

@RestController
@RequestMapping("/api/paises")
public class PaisControlador {

    private IPaisServicio servicio;

    public PaisControlador(IPaisServicio servicio) {
        this.servicio = servicio;
    }

    @CrossOrigin(origins = "*")
    @RequestMapping(value = "/listar", method = RequestMethod.GET)
    public List<Pais> listar() { return servicio.listar(); }

    @CrossOrigin(origins = "*")
    @RequestMapping(value = "/obtener/{id}", method = RequestMethod.GET)
    public Pais obtener(@PathVariable long id) { return servicio.obtener(id); }

    @CrossOrigin(origins = "*")
    @RequestMapping(value = "/agregar", method = RequestMethod.POST)
    public Pais agregar(@RequestBody Pais pais) { return servicio.guardar(pais); }

    @CrossOrigin(origins = "*")
    @RequestMapping(value = "/actualizar/{id}", method = RequestMethod.PUT)
    public Pais actualizar(@PathVariable long id, @RequestBody Pais pais) {
        pais.setId(id);
        return servicio.guardar(pais);
    }

    @CrossOrigin(origins = "*")
    @RequestMapping(value = "/eliminar/{id}", method = RequestMethod.DELETE)
    public void eliminar(@PathVariable long id) { servicio.eliminar(id); }
}