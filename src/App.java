public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Cálculo del tiempo de caída de un objeto.");
        System.out.print("Por favor, introduzca la altura (en metros) desde la que cae el objeto: ");
        float g = 9.81f;
        float h = Float.parseFloat(System.console().readLine());

        System.out.printf("""
                El objeto tarda %.2f segundos en caer.
                """, (Math.sqrt(2 * h / g)));

    }
}
