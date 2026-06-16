package mx.com.qtx.GestorConcatoPersona.ObtetosNegocio;

public class Tematica
{
    private int numTematica;
    private int idPersona;
    private String descLarTematica;
    private String descCorTematica;
    private boolean activa;

    public Tematica(int numTematica, int idPersona, String descLarTematica, String descCorTematica, boolean activa)
    {
        this.numTematica = numTematica;
        this.idPersona = idPersona;
        this.descLarTematica = descLarTematica;
        this.descCorTematica = descCorTematica;
        this.activa = activa;
    }

    public int getIdPersona() { return idPersona;   }

    public void setIdPersona(int idPersona) {   this.idPersona = idPersona; }

    public int getNumTematica() {   return numTematica; }

    public void setNumTematica(int numTematica) {   this.numTematica = numTematica; }

    public String getDescLarTematica() {    return descLarTematica; }

    public void setDescLarTematica(String descLarTematica) {    this.descLarTematica = descLarTematica; }

    public String getDescCorTematica() {    return descCorTematica; }

    public void setDescCorTematica(String descCorTematica) {    this.descCorTematica = descCorTematica; }

    public boolean isActiva() { return activa;  }

    public void setActiva(boolean activa) { this.activa = activa;   }

    @Override
    public String toString() {
        return "Tematica{" +
                "numTematica=" + numTematica +
                ", idPersona=" + idPersona +
                ", descLarTematica='" + descLarTematica + '\'' +
                ", descCorTematica='" + descCorTematica + '\'' +
                ", activa=" + activa +
                '}';
    }
}
