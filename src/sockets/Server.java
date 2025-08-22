package sockets;

import java.io.*;
import java.net.*;

public class Server {
 public static void main(String[] args) {
     int puerto = 8080;

     try (ServerSocket socket_servidor = new ServerSocket(puerto)) {
         System.out.println("Servidor escuchando en el puerto " + puerto);

         while (true) {
             try (Socket socket_cliente = socket_servidor.accept();
                  DataInputStream entrada = new DataInputStream(socket_cliente.getInputStream());
                  DataOutputStream salida = new DataOutputStream(socket_cliente.getOutputStream())) {

                 System.out.println("Cliente conectado: " + socket_cliente.getInetAddress());

                 // Se lee el comando enviado por el cliente
                 String comando = entrada.readUTF();
                 
                 //Se valida que el comando tenga una estructura valida
                 String[] paths = comando.split(" ");
                 if((paths.length != 3) || !(paths[0].equals("copiaremota"))) {
                	 System.out.println("El comando ingresado es incorrecto");
                 }else {
                	 String fuente = paths[1];
                     String destino = paths[2];
                     System.out.println("Ruta de origen: " + fuente);
                     System.out.println("Ruta de destino: " + destino);

                     // Copiar el archivo de origen al destino
                     File archivo_fuente = new File(fuente);
                     File archivo_destino = new File(destino);
                     try (FileInputStream fileIn = new FileInputStream(archivo_fuente);
                          FileOutputStream fileOut = new FileOutputStream(archivo_destino)) {
                         byte[] buffer = new byte[1024];
                         int bytesRead;
                         //Se hace la copia del archivo origen al archivo destino
                         while ((bytesRead = fileIn.read(buffer)) != -1) {
                             fileOut.write(buffer, 0, bytesRead);
                         }
                         System.out.println("Archivo copiado a la ruta de destino");

                         // Se envia una copia del archivo de destino al cliente
                         try (FileInputStream destFileIn = new FileInputStream(archivo_destino)) {
                             while ((bytesRead = destFileIn.read(buffer)) != -1) {
                                 salida.write(buffer, 0, bytesRead);
                             }
                             System.out.println("Copia del archivo enviado al cliente");
                         }
                     } catch (IOException e) {
                         System.err.println("Error al copiar o enviar el archivo: " + e.getMessage());
                     }
                 }

             } catch (IOException e) {
                 System.err.println("Error en la comunicación con el cliente: " + e.getMessage());
             }
         }
     } catch (IOException e) {
         System.err.println("Error al iniciar el servidor: " + e.getMessage());
     }
 }
}