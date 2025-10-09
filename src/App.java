public class App {
    public static void main(String[] args) throws Exception {
        try {
            System.out.println("Cálculo del tiempo de caída de un objeto.");
            System.out.print("Por favor, introduzca la altura (en metros) desde la que cae el objeto: ");
            float g = 9.81f;
            float h = Float.parseFloat(System.console().readLine());
            Double t = (Math.sqrt(2 * h / g));
            if (Double.isNaN(t)){
                System.out.println("La altura no puede ser negativa");
            } else {
                System.out.printf("""
                    El objeto tarda %.2f segundos en caer.
                    """, t);
            }
        } catch (NumberFormatException ex){
            System.out.println("Introduce un valor valido por favor");
        } catch (Exception e){
            System.out.println("Ha ocurrido un error inesperado");
        }

    }
}
