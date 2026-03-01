package reglas;

import modelo.*;
import util.Claves;
import java.util.*;

public class ReglaDepresion implements Regla {

    @Override
    public Resultado evaluar(Map<String,Object> r){
        if(!Boolean.TRUE.equals(r.get(Claves.FILTRO_DEPRESION))) return null;
        if(!Boolean.TRUE.equals(r.get(Claves.MALESTAR))) return null;

        int sintomas = 0;
        List<String> exp = new ArrayList<>();

        if(Boolean.TRUE.equals(r.get(Claves.DEP_ANIMO))){ sintomas++; exp.add("Ánimo bajo"); }
        if(Boolean.TRUE.equals(r.get(Claves.DEP_ANHEDONIA))){ sintomas++; exp.add("Anhedonia"); }
        if(Boolean.TRUE.equals(r.get(Claves.DEP_FATIGA))){ sintomas++; exp.add("Fatiga"); }
        if(Boolean.TRUE.equals(r.get(Claves.DEP_SUENO))){ sintomas++; exp.add("Alteración sueño"); }
        if(Boolean.TRUE.equals(r.get(Claves.DEP_CONCENTRACION))){ sintomas++; exp.add("Problemas concentración"); }

        Integer dias = (Integer) r.get(Claves.DEP_DIAS);
        if(dias == null || dias < 14) return null;

        if(sintomas >= 3){
            Trastorno t = new Trastorno("Episodio Depresivo Mayor (sugerido)",
                    Arrays.asList("Buscar evaluación profesional",
                                  "Mantener rutinas saludables",
                                  "Apoyo social"));
            return new Resultado(t, 0.7 + sintomas*0.05, exp);
        }
        return null;
    }
}
