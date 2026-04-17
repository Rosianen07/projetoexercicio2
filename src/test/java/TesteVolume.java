import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;

public class TesteVolume {

    @Test
    public void testeVolumeCubo() {
        double aresta = 6.0;
        double volume = com.iterasys.Volume.volumeCubo(aresta);

        double resultadoEsperado = 216.0; 
        double resultadoAtual = volume;
        assertEquals(resultadoEsperado, resultadoAtual);

    }

    // Teste DDT - Volume do paralelepípedo
    @ParameterizedTest
    @CsvSource(value = {
            "5.0, 3.0, 2.0, 30.0", // comprimento, largura, altura, resultado esperado
            "3.5, 4.5, 1.5, 23.625",
            "6.0, 7.0, 8.0, 336.0"
    }, delimiter = ',')

    public void testeVolumeParalelepipedoDDT(double comprimento, double largura, double altura,
            double resultadoEsperado) {
        double resultadoAtual = com.iterasys.Volume.volumeParalelipipedo(comprimento, largura, altura);
        assertEquals(resultadoEsperado, resultadoAtual);
    }

    // Teste DDT - Volume da esfera usando CSV
    @ParameterizedTest
    @CsvFileSource(resources = "/csv/esfera.csv", numLinesToSkip = 1, delimiter = ',')
    public void testeVolumeEsferaDDT(double raio, double resultadoEsperado) {
        double resultadoAtual = com.iterasys.Volume.volumeEsfera(raio);
        assertEquals(resultadoEsperado, resultadoAtual, 0.10); // Permite uma margem de erro de 0.01
    }
}
