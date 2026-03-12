package estudo.cache;

public class TesteCacheInteger {

    public static void testar(int valor) {

        Integer numero1 = valor;
        Integer numero2 = valor;

        boolean mesmaReferencia = (numero1 == numero2);

        boolean estaNoCache = valor >= -128 && valor <= 127;

        System.out.println(
                "Valor: " + valor +
                " | dentro do cache: " + estaNoCache +
                " | mesma referência: " + mesmaReferencia
        );
    }
}