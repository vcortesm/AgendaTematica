package mx.com.qtx.GestorConcatoPersona.servicios.DTO;

import java.util.Objects;

public class TematicaDTO
{
    private int numTematica;
    private String descLarTematica;
    private String descCorTematica;
    private boolean activa;

    public TematicaDTO(int numTematica, String descLarTematica, String descCorTematica, boolean activa) {
        this.numTematica = numTematica;
        this.descLarTematica = descLarTematica;
        this.descCorTematica = descCorTematica;
        this.activa = activa;
    }

    public int getNumTematica() {
        return numTematica;
    }

    public void setNumTematica(int numTematica) {
        this.numTematica = numTematica;
    }

    public String getDescLarTematica() {
        return descLarTematica;
    }

    public void setDescLarTematica(String descLarTematica) {
        this.descLarTematica = descLarTematica;
    }

    public String getDescCorTematica() {
        return descCorTematica;
    }

    public void setDescCorTematica(String descCorTematica) {
        this.descCorTematica = descCorTematica;
    }

    public boolean isActiva() {
        return activa;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof TematicaDTO that)) return false;
        return numTematica == that.numTematica &&
                activa == that.activa &&
                Objects.equals(descLarTematica, that.descLarTematica) &&
                Objects.equals(descCorTematica, that.descCorTematica);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numTematica, descLarTematica, descCorTematica, activa);
    }
}
