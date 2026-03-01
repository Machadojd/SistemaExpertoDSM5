package motor;

import modelo.Resultado;
import reglas.Regla;
import java.util.*;

public class Motor {

    public List<Resultado> evaluar(List<Regla> reglas, Map<String,Object> respuestas){
        List<Resultado> resultados = new ArrayList<>();
        for(Regla r : reglas){
            Resultado res = r.evaluar(respuestas);
            if(res != null) resultados.add(res);
        }
        resultados.sort((a,b)->Double.compare(b.getConfianza(), a.getConfianza()));
        return resultados;
    }
}
