package estudo.riscos;

public class TesteUnboxingNulo {

    public static void executar() {

        Integer numero = null;

        try {

            if (numero == 10) {
                System.out.println("Os números são iguais");
            }

        } catch (NullPointerException e) {

            System.out.println(
                    "Erro: ocorreu NullPointerException por causa do unboxing automático."
            );
        }
    }
}