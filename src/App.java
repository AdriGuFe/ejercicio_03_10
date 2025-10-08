public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Por favor, introduzca el número de Mb: ");
        double mb = Double.parseDouble(System.console().readLine());
        System.out.printf("%.1fMb son %.1fKb", mb, mb*1024.0);
    }

}
