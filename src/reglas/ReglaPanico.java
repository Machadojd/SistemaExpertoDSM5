package reglas;

import modelo.*;
import util.Claves;
import java.util.*;

public class ReglaPanico implements Regla{

    @Override
    public Resultado evaluar(Map<String,Object> r){
        if(!Boolean.TRUE.equals(r.get(Claves.FILTRO_PANICO))) return null;
        if(!Boolean.TRUE.equals(r.get(Claves.MALESTAR))) return null;

        Integer sintomas = (Integer) r.get(Claves.PANICO_SINTOMAS);
        if(sintomas != null && sintomas >= 4){
            Trastorno t = new Trastorno("Trastorno de Pánico (sugerido)",
                    Arrays.asList("Control respiratorio",
                                  "Evaluación psicológica"));
            return new Resultado(t, 0.75, Arrays.asList("≥4 síntomas durante ataques"));
        }
        return null;
    }
}
