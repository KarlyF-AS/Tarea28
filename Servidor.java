import java.io.*;
import java.net.*;

public class Servidor {

    public static void main(String[] args) {
        try {
            ServerSocket servidor = new ServerSocket(6666);
            System.out.println("Servidor esperando conexiones...");

            while (true) {
                Socket socket = servidor.accept();
                System.out.println("Cliente conectado");

                GestorCliente hilo = new GestorCliente(socket);
                hilo.start();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

class GestorCliente extends Thread {

    private Socket socket;

    public GestorCliente(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (
            BufferedReader lector = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );
            PrintWriter escritor = new PrintWriter(socket.getOutputStream(), true)
        ){
            String mensaje;
            while ((mensaje = lector.readLine()) != null) {
                if (mensaje.equalsIgnoreCase("adios")) {
                    escritor.println("Hasta luego!");
                    break;
                }
                escritor.println("ECO: " + mensaje);
            }
            socket.close();
            System.out.println("Cliente desconectado");

        } catch (IOException e) {
            System.out.println("Error con cliente: " + e.getMessage());
        }finally {
            try {
                socket.close();
                System.out.println("Cliente desconectado");
            }catch (IOException e){
                e.printStackTrace();
            }
        }
    }
}
