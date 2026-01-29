public class Prueba {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("No se proporcionaron argumentos.");
            return;
        }

        String mensaje = args[0];
        System.out.println("Mensaje recibido pu...: " + mensaje);
    }
}
