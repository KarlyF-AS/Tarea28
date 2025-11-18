import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 6666);
            System.out.println("Conectado al servidor");

            BufferedReader lector = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            PrintWriter escritor = new PrintWriter(socket.getOutputStream(), true);
            Scanner scanner = new Scanner(System.in);

            String mensaje;
            while (true) {
                System.out.print("Tú: ");
                mensaje = scanner.nextLine();
                escritor.println(mensaje);

                if (mensaje.equalsIgnoreCase("adios")) {
                    break;
                }

                String respuesta = lector.readLine();
                System.out.println("Servidor: " + respuesta);
            }
            socket.close();
            scanner.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}