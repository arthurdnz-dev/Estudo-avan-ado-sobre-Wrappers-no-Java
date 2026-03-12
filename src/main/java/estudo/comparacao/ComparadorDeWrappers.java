package estudo.comparacao;

public class ComparadorDeWrappers {

    public static void comparar(Integer a, Integer b) {

        boolean comparacaoReferencia = (a == b);
        boolean comparacaoValor = a.equals(b);

        System.out.println(
                "Comparando " + a + " e " + b +
                " | usando == : " + comparacaoReferencia +
                " | usando equals(): " + comparacaoValor
        );
    }
}