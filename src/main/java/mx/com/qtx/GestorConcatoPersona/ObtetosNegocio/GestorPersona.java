package mx.com.qtx.GestorConcatoPersona.ObtetosNegocio;

import mx.com.qtx.GestorConcatoPersona.core.IGestorPersonas;
import mx.com.qtx.GestorConcatoPersona.servicios.IGestorDatosSpring;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GestorPersona implements IGestorPersonas
{
    private IGestorDatosSpring misDatos;

    public GestorPersona(IGestorDatosSpring misDatos) {
        this.misDatos = misDatos;
    }

    @Override
    public List<String> recuperarTematica(int numPers)
    {
        List<String> tematicas = misDatos.ObtenerTematicas(numPers);

        return tematicas;
    }
}
