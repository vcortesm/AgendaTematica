package mx.com.qtx.GestorConcatoPersona.Controller;

import mx.com.qtx.GestorConcatoPersona.core.IGestorPersonas;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

//<>
@RestController
public class GstrPersonaController
{
    final private static Logger log = LoggerFactory.getLogger(GstrPersonaController.class);
    private final IGestorPersonas gestorPersonas;

    public GstrPersonaController(IGestorPersonas gestorPersonas)
    {
        this.gestorPersonas = gestorPersonas;
    }


    @GetMapping(path = "/tematica/{numPers}", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<String> ObtenerTematica(@PathVariable String numPers)
    {
        log.info("Entre a tematica");

        List<String> tematicas = new ArrayList<>();

        tematicas = this.gestorPersonas.recuperarTematica(Integer.valueOf(numPers));
        log.info("Entre a tematica {} ", tematicas.toString());
        return tematicas;
    }

}
