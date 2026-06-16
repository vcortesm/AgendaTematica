package mx.com.qtx.GestorConcatoPersona.core;

import mx.com.qtx.GestorConcatoPersona.ObtetosNegocio.Tematica;
import org.springframework.context.annotation.Bean;

import java.util.List;

//falta una qe haga un implements de IGestorPersona
public interface IGestorPersonas
{
    List<String> recuperarTematica(int numPers);

}
