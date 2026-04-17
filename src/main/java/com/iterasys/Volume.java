package com.iterasys;

public class Volume {
    public static double volumeCubo(double aresta) {
        return aresta * aresta * aresta;
    }

    public static double volumeParalelipipedo(double comprimento, double largura, double altura) {
        return comprimento * largura * altura;
    }

    public static double volumeEsfera(double raio) {
        return (4.0 / 3.0) * Math.PI * Math.pow(raio, 3);
    }

}