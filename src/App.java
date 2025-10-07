public class App {
    public static void main(String[] args) throws Exception {

        float euros = 0;

        System.out.print("Por favor, introduzca la cantidad de euros que quiere convertir: ");
        euros = Float.parseFloat(System.console().readLine());
        System.out.printf("%.2f euros son %d pesetas", euros, Math.round(euros*166.386));
    }
}