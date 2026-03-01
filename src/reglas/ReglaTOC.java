package reglas;

import modelo.*;
import util.Claves;
import java.util.*;

public class ReglaTOC implements Regla{

    @Override
    public Resultado evaluar(Map<String,Object> r){
        if(!Boolean.TRUE.equals(r.get(Claves.FILTRO_TOC))) return null;
        if(!Boolean.TRUE.equals(r.get(Claves.MALESTAR))) return null;

        if(Boolean.TRUE.equals(r.get(Claves.TOC_OBSESIONES)) &&
           Boolean.TRUE.equals(r.get(Claves.TOC_COMPULSIONES)) &&
           Boolean.TRUE.equals(r.get(Claves.TOC_TIEMPO))){

            Trastorno t = new Trastorno("TOC (sugerido)",
                    Arrays.asList("Terapia cognitivo conductual",
                                  "Buscar ayuda profesional"));
            return new Resultado(t, 0.85, Arrays.asList("Obsesiones + compulsiones + >1h día"));
        }
        return null;
    }
}
