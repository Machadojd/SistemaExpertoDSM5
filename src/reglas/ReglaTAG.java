package reglas;

import modelo.*;
import util.Claves;
import java.util.*;

public class ReglaTAG implements Regla{

    @Override
    public Resultado evaluar(Map<String,Object> r){
        if(!Boolean.TRUE.equals(r.get(Claves.FILTRO_ANSIEDAD))) return null;
        if(!Boolean.TRUE.equals(r.get(Claves.MALESTAR))) return null;

        Integer meses = (Integer) r.get(Claves.TAG_MESES);
        if(meses == null || meses < 6) return null;

        int sintomas = 0;
        List<String> exp = new ArrayList<>();

        if(Boolean.TRUE.equals(r.get(Claves.TAG_TENSION))){ sintomas++; exp.add("Tensión muscular"); }
        if(Boolean.TRUE.equals(r.get(Claves.TAG_IRRITABILIDAD))){ sintomas++; exp.add("Irritabilidad"); }
        if(Boolean.TRUE.equals(r.get(Claves.TAG_SUENO))){ sintomas++; exp.add("Alteración sueño"); }

        if(sintomas >= 2){
            Trastorno t = new Trastorno("Trastorno Ansiedad Generalizada (sugerido)",
                    Arrays.asList("Técnicas respiración",
                                  "Reducir cafeína",
                                  "Buscar apoyo profesional"));
            return new Resultado(t, 0.65 + sintomas*0.05, exp);
        }
        return null;
    }
}
