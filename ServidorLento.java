
import java.io.*;
import java.net.*;

public class ServidorLento {
    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(12345);
            System.out.println("Servidor iniciado. Esperando conexión del cliente...");

            Socket socket = server.accept();
            System.out.println("Cliente conectado desde: " + socket.getInetAddress());

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            //Parte 2: Modificacion sincronica
            // Agregamos un writer para informar cuando el sv haya recibido el msg del cliente
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

            String msg;
            while ((msg = in.readLine()) != null) {
                Thread.sleep(1000); // Simula procesamiento lento
                System.out.println("Procesando internamente: " + msg);

                // Parte 2: Volvemos el sistema sincrónico
                // Hacemos que el servidor avise que recibió el mensaje
                output.println("Acuso Recibo - Mensaje validado por el sv: " + msg);
            }

            in.close();
            socket.close();
            server.close();
            System.out.println("El cliente cerró la conexión.");
        } catch (Exception e) {
            System.out.println("Error en el servidor: " + e.getMessage());
        }
    }
}
