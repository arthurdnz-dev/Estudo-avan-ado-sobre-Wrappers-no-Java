package estudo;

import estudo.cache.TesteCacheInteger;
import estudo.comparacao.ComparadorDeWrappers;
import estudo.riscos.TesteUnboxingNulo;
import estudo.util.FormatadorConsole;

public class ProgramaPrincipal {

    public static void main(String[] args) {

        FormatadorConsole.titulo("Estudo sobre Wrappers no Java");

        // Testando comparação entre wrappers
        ComparadorDeWrappers.comparar(200, 200);
        ComparadorDeWrappers.comparar(100, 100);

        // Testando comportamento do cache do Integer
        TesteCacheInteger.testar(127);
        TesteCacheInteger.testar(128);

        // Testando risco de NullPointerException com unboxing
        TesteUnboxingNulo.executar();

        FormatadorConsole.fim();
    }
}