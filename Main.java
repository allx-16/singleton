public class Main {
    public static void main(String[] args) {
        // Todas las partes del código obtienen la misma instancia
        AppConfig config1 = AppConfig.getInstance();
        AppConfig config2 = AppConfig.getInstance();

        config1.setTheme("Dark"); // El cambio se ve en todas las referencias

        config1.printConfig();
        config2.printConfig();

        System.out.println("Are these the same instance? " + (config1 == config2));
    }
}
