package co.edu.univalle.poe.mvc.model;

import java.io.*;
import java.nio.file.FileStore;
import java.nio.file.Files;
import java.nio.file.Path;

public class RecordSerializable {
    private static final Path RUTA_RECORD = Path.of(
            "src", "main", "java",
            "co", "edu", "univalle", "poe", "mvc", "model",
            "recordSerializado.ser"
    );


    private ObjectOutputStream escritor;
    private ObjectInputStream lector;

    public void serializarObjeto(RecordJugador recordJugador){
        try {
            escritor = new ObjectOutputStream(Files.newOutputStream(RUTA_RECORD));
            escritor.writeObject(recordJugador);
            escritor.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public RecordJugador deserializarObjeto()  {
        try (InputStream entrada = Files.newInputStream(RUTA_RECORD);
             ObjectInputStream lector = new ObjectInputStream(entrada))
           {
            Object objeto = lector.readObject();

            if (objeto instanceof RecordJugador recordJugador) {
                return recordJugador;
            }

            throw new IOException("El archivo no contiene un RecordJugador.");

        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("No se pudo recuperar el récord.", e);
        }
    }

    }//cierre de la clase