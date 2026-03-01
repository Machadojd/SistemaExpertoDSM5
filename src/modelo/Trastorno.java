package modelo;

import java.util.List;

public class Trastorno {
    private String nombre;
    private List<String> recomendaciones;

    public Trastorno(String nombre, List<String> recomendaciones){
        this.nombre = nombre;
        this.recomendaciones = recomendaciones;
    }

    public String getNombre(){ return nombre; }
    public List<String> getRecomendaciones(){ return recomendaciones; }
}
