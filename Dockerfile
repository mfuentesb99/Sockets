FROM openjdk:17

# Crea directorio de trabajo dentro del contenedor
WORKDIR /app

# Copia todo el código fuente (manteniendo estructura de carpetas)
COPY src/ ./src/

# Compila respetando estructura y paquetes
RUN javac src/sockets/Server.java

# Ejecuta el programa con su nombre de paquete completo
CMD ["java", "-cp", "src", "sockets.Server"]