package br.com.unipe;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Grafo mapaUrbano = new Grafo(false, true);


        mapaUrbano.adicionaVertices("CD", "Av_Principal", "Bairro_Norte", "Zona_Comercial", "Rua_Sinuosa_Oeste", "Cliente");


        Map<String, double[]> coordenadas = new HashMap<>();
        coordenadas.put("cd", new double[]{0.0, 0.0});
        coordenadas.put("av_principal", new double[]{3.0, 2.0});
        coordenadas.put("bairro_norte", new double[]{1.0, 5.0});
        coordenadas.put("zona_comercial", new double[]{6.0, 6.0});
        coordenadas.put("rua_sinuosa_oeste", new double[]{-4.0, 2.0});
        coordenadas.put("cliente", new double[]{8.0, 7.0});


        mapaUrbano.addAresta("Rua 1", "CD", "Av_Principal", 5);
        mapaUrbano.addAresta("Rua 2", "CD", "Bairro_Norte", 12);


        mapaUrbano.addAresta("Rua Cilada", "CD", "Rua_Sinuosa_Oeste", 2);

        mapaUrbano.addAresta("Rua 3", "Av_Principal", "Zona_Comercial", 6);
        mapaUrbano.addAresta("Rua 4", "Bairro_Norte", "Zona_Comercial", 4);
        mapaUrbano.addAresta("Rua Final", "Zona_Comercial", "Cliente", 5);

        System.out.println("===================================================================");
        System.out.println("                DEMONSTRACAO DE BUSCA EM GRAFOS                    ");
        System.out.println("===================================================================");


        mapaUrbano.aStarSearch("CD", "Cliente", coordenadas);

        System.out.println("===================================================================");
    }
}