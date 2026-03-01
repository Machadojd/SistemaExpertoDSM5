package reglas;

import modelo.Resultado;
import java.util.Map;

public interface Regla {
    Resultado evaluar(Map<String,Object> respuestas);
}
