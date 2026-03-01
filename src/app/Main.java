package app;

import java.util.*;
import modelo.*;
import motor.Motor;
import reglas.*;
import util.Claves;

public class Main {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        Map<String,Object> r = new HashMap<>();

        System.out.println("  Sistema Experto DSM-5 (Dinámico)  ");
        System.out.println("Responde S o N según corresponda.\n");

        r.put(Claves.MALESTAR, preguntar(sc,"¿Hay malestar o deterioro funcional?"));
        r.put(Claves.NO_SUSTANCIAS, preguntar(sc,"¿No se explica por sustancias?"));

        // Filtros
        r.put(Claves.FILTRO_DEPRESION, preguntar(sc,"¿Predominan síntomas depresivos?"));
        r.put(Claves.FILTRO_ANSIEDAD, preguntar(sc,"¿Predomina preocupación constante?"));
        r.put(Claves.FILTRO_PANICO, preguntar(sc,"¿Hay ataques de pánico inesperados?"));
        r.put(Claves.FILTRO_TOC, preguntar(sc,"¿Hay obsesiones o compulsiones?"));

        // Bloques condicionales
        if(Boolean.TRUE.equals(r.get(Claves.FILTRO_DEPRESION))){
            r.put(Claves.DEP_ANIMO, preguntar(sc,"¿Ánimo bajo?"));
            r.put(Claves.DEP_ANHEDONIA, preguntar(sc,"¿Pérdida de interés?"));
            r.put(Claves.DEP_FATIGA, preguntar(sc,"¿Fatiga?"));
            r.put(Claves.DEP_SUENO, preguntar(sc,"¿Problemas de sueño?"));
            r.put(Claves.DEP_CONCENTRACION, preguntar(sc,"¿Problemas concentración?"));
            r.put(Claves.DEP_DIAS, preguntarNumero(sc,"¿Duración en días?", 0, 365));
        }

        if(Boolean.TRUE.equals(r.get(Claves.FILTRO_ANSIEDAD))){
            r.put(Claves.TAG_MESES, preguntarNumero(sc,"¿Duración en meses?", 0, 240));
            r.put(Claves.TAG_TENSION, preguntar(sc,"¿Tensión muscular?"));
            r.put(Claves.TAG_IRRITABILIDAD, preguntar(sc,"¿Irritabilidad?"));
            r.put(Claves.TAG_SUENO, preguntar(sc,"¿Alteración sueño?"));
        }

        if(Boolean.TRUE.equals(r.get(Claves.FILTRO_PANICO))){
            r.put(Claves.PANICO_SINTOMAS, preguntarNumero(sc,"¿Cuántos síntomas durante el ataque?", 0, 20));
        }

        if(Boolean.TRUE.equals(r.get(Claves.FILTRO_TOC))){
            r.put(Claves.TOC_OBSESIONES, preguntar(sc,"¿Obsesiones?"));
            r.put(Claves.TOC_COMPULSIONES, preguntar(sc,"¿Compulsiones?"));
            r.put(Claves.TOC_TIEMPO, preguntar(sc,"¿Más de 1 hora al día?"));
        }

        List<Regla> reglas = Arrays.asList(
                new ReglaDepresion(),
                new ReglaTAG(),
                new ReglaPanico(),
                new ReglaTOC()
        );

        Motor motor = new Motor();
        List<Resultado> resultados = motor.evaluar(reglas, r);

        System.out.println("\n  RESULTADOS  ");
        if(resultados.isEmpty()){
            System.out.println("No hay coincidencias suficientes.");
        }else{
            for(Resultado res : resultados){
                System.out.println("Diagnóstico: " + res.getTrastorno().getNombre());
                System.out.println("Confianza: " + (res.getConfianza()*100)+"%");
                
                System.out.println("Criterios cumplidos:");
                for(String e : res.getExplicacion())
                    System.out.println(" - " + e);

                System.out.println("Recomendaciones:");
                for(String rec : res.getTrastorno().getRecomendaciones())
                    System.out.println(" * " + rec);

                System.out.println();
            }
        }
        sc.close();
    }

    static boolean preguntar(Scanner sc, String texto){
        while(true){
            System.out.print(texto + " (S/N): ");
            String entrada = sc.nextLine().trim().toUpperCase();

            if(entrada.equals("S") || entrada.equals("SI") || entrada.equals("SÍ")){
                return true;
            }

            if(entrada.equals("N") || entrada.equals("NO")){
                return false;
            }

            System.out.println("Entrada inválida. Debes responder S o N.");
        }
    }

    static int preguntarNumero(Scanner sc, String texto, int min, int max){
        while(true){
            System.out.print(texto + " (" + min + "-" + max + "): ");
            String entrada = sc.nextLine().trim();
            try{
                int numero = Integer.parseInt(entrada);
                if(numero < min || numero > max){
                    System.out.println("Número fuera de rango.");
                    continue;
                }
                return numero;
            }catch(NumberFormatException e){
                System.out.println("Entrada inválida. Debes ingresar un número.");
            }
        }
    }
}
