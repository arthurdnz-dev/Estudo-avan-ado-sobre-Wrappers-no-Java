package estudo.util;

public class FormatadorConsole {

    public static void titulo(String texto) {

        System.out.println("\n-----------------------------");
        System.out.println(texto);
        System.out.println("-----------------------------\n");
    }

    public static void fim() {

        System.out.println("\n--- fim do programa ---");
    }
}