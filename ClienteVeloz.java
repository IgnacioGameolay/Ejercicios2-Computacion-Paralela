
import java.io.*;
import java.net.*;

public class ClienteVeloz {

    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 12345);
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            System.out.println("Conectado al servidor.");
            for (int i = 1; i <= 20; i++) {
                out.println("Mensaje número " + i);
                //Parte 2: Modificacion sincronica
                //Ahora el cliente espera a la respuesta del sv antes de mandar otro msg.
                String confirmacion = input.readLine();
                if (confirmacion == null){
                    System.out.println("No se pudo establecer conexion con el srevidor");
                    break;
                } else {
                    System.out.println("El servidor respondio con: " + confirmacion);
                }

                System.out.println("Cliente: Enviado mensaje " + i);
            }

            System.out.println("Cliente: ¡Terminé de enviar todo!");
            out.close();
            socket.close();
        } catch (Exception e) {
            System.out.println("Error en el cliente: " + e.getMessage());
        }
    }
}