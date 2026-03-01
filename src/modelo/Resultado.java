package modelo;

import java.util.List;

public class Resultado {
    private Trastorno trastorno;
    private double confianza;
    private List<String> explicacion;

    public Resultado(Trastorno t, double c, List<String> e){
        this.trastorno = t;
        this.confianza = c;
        this.explicacion = e;
    }

    public Trastorno getTrastorno(){ return trastorno; }
    public double getConfianza(){ return confianza; }
    public List<String> getExplicacion(){ return explicacion; }
}
