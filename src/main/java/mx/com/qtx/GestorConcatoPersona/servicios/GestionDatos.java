package mx.com.qtx.GestorConcatoPersona.servicios;

import mx.com.qtx.GestorConcatoPersona.Controller.GstrPersonaController;
import mx.com.qtx.GestorConcatoPersona.core.IGestorPersonas;
import mx.com.qtx.GestorConcatoPersona.servicios.DTO.TematicaDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;

@Service
public class GestionDatos implements IGestorDatosSpring
{

    final private static Logger log = LoggerFactory.getLogger(GestionDatos.class);

    private List<TematicaDTO> todasLasTematicas;
    private Map<Integer, List<Integer>> tematicasPorPersona;

    public GestionDatos()
    {
        // Usando TU TematicaDTO
        todasLasTematicas = Arrays.asList(
                new TematicaDTO(1, "Inteligencia Artificial y Machine Learning", "IA/ML", true),
                new TematicaDTO(2, "Desarrollo de Aplicaciones Web Modernas", "Web Dev", true),
                new TematicaDTO(3, "Arquitectura de Software y Patrones de Diseño", "Arquitectura", true),
                new TematicaDTO(4, "Bases de Datos SQL y NoSQL", "BBDD", false),
                new TematicaDTO(5, "DevOps y Metodologías Ágiles", "DevOps", true),
                new TematicaDTO(6, "Ciberseguridad y Protección de Datos", "Seguridad", true),
                new TematicaDTO(7, "Cloud Computing (AWS, Azure, GCP)", "Cloud", true),
                new TematicaDTO(8, "Frontend con React y Angular", "Frontend", false),
                new TematicaDTO(9, "Backend con Spring Boot y Node.js", "Backend", true),
                new TematicaDTO(10, "Blockchain y Criptomonedas", "Blockchain", true)
        );

        tematicasPorPersona = new HashMap<>();
        tematicasPorPersona.put(1, Arrays.asList(1, 2, 3));
        tematicasPorPersona.put(2, Arrays.asList(4, 5, 6));
        tematicasPorPersona.put(3, Arrays.asList(7, 8, 9, 10));
        log.info("llene datos");
    }

    @Override
    public List<String> ObtenerTematicas(int numPers) {
        List<Integer> numerosTematicas = tematicasPorPersona.get(numPers);

        if (numerosTematicas == null) {
            return new ArrayList<>();
        }

        log.info("ObtenerTematicas");


        return todasLasTematicas.stream()
                .filter(t -> numerosTematicas.contains(t.getNumTematica()) && t.isActiva())
                .map(TematicaDTO::getDescLarTematica)
                .collect(Collectors.toList());
    }
}