package sockets;

import java.io.*;
import java.net.*;

public class Client {
 public static void main(String[] args) {
     String ip_servidor = "localhost";
     int puerto = 8080;
     //Path para el archivo recibido
     String path_archivo_recibido = "archivo_recibido.txt";

     try (Socket socket = new Socket(ip_servidor, puerto);
          DataOutputStream salida = new DataOutputStream(socket.getOutputStream());
          DataInputStream entrada = new DataInputStream(socket.getInputStream());
    	  BufferedReader consola = new BufferedReader(new InputStreamReader(System.in));
          FileOutputStream archivo_recibido = new FileOutputStream(path_archivo_recibido)) {

         System.out.println("Conectado al servidor " + ip_servidor + " en el puerto " + puerto);

         //Solicitamos al usuario el comando
         System.out.print("Ingrese el comando: ");
         //Leemos el comando atraves de la consola
         //Ejemplo copiaremota /app/src/fuente.txt /app/src/copia_fuente.txt
         
         String comando = consola.readLine();
         
         while(validarComando(comando)) {
        	 System.out.println("Comando no reconocido");
        	 System.out.println("Escribe por ejemplo: copiaremota /app/src/fuente.txt /app/src/copia_fuente.txt\n");
        	 System.out.print("Ingrese el comando: ");
        	 comando = consola.readLine();
         }
         
         // Se envia el comando leido al servidor
         salida.writeUTF(comando);
         salida.flush();
         
         // Se leen los datos que el servidor envia para guardarlos en un archivo local
         byte[] buffer = new byte[1024];
         int bytesRead;
         while ((bytesRead = entrada.read(buffer)) != -1) {
        	 //Mientras no se termine de leer el contenido del archivo se escribe en el archivo local
        	 archivo_recibido.write(buffer, 0, bytesRead);
         }

         System.out.println("Archivo recibido y guardado como " + path_archivo_recibido);
     } catch (IOException e) {
         System.err.println("Error en la comunicación con el servidor: " + e.getMessage());
     }
 }
 
 //Metodo para validar que el comando contiene la palabra clave "copiaremota" seguida de dos cadenas 
 //de caracteres mas, sin validar que realmente sean rutas validas
 public static boolean validarComando(String comando) {
	 String datos[] = comando.split(" ");
     
     if(datos.length!=3 || !(datos[0].equals("copiaremota"))) {
    	 return true;
     }else {
    	 return false;
     }
 }
 
}