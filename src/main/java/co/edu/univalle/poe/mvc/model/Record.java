package co.edu.univalle.poe.mvc.model;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class Record {
    private static final Path RUTA_RECORD = Path.of(
            "src", "main", "java",
            "co", "edu", "univalle", "poe", "mvc", "model",
            "record.txt"
    );

    private BufferedWriter writer;
    private BufferedReader reader;
    private Estado estado;

    /**
     * Sobreescribe el archivo (el archivo conserva solo un único archivo)
     * @param recordJugador objeto que contiene los datos del registro a guardar (nombre y puntaje)
     * @return devuelve el valor de la enumeración correspondiente al resultado de la operación:
     * Estado.GURADADO_OK indica que el guardado del registro fue exitoso
     * Estado.GUARDADO_ERROR indica que ocurríó un error al intentar acceder al archivo y no se guardaron los datos.
     */

    public Estado saveRecord(RecordJugador recordJugador){

        String linea = recordJugador.getNombre()+","+ recordJugador.getPuntaje();

        try {
            writer = Files.newBufferedWriter(RUTA_RECORD, StandardCharsets.UTF_8);
            writer.write(linea);
            writer.newLine();
            estado = Estado.GUARDADO_OK;
        } catch (IOException e) {
            estado = Estado.GUARDADO_ERROR;
        }finally {
            try {
                writer.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return estado;
    }


    /**
     * Devuelve el primer registro guardado en el archivo
     * @return Objeto que representa los datos del registro guardado. Para este caso se devuelve un objeto RecordJugador
     * que tiene dos atributos: Nombre y puntaje.
     */
    public RecordJugador loadRecord() {
        RecordJugador recordJugador;
        String linea;
        try {
            reader = Files.newBufferedReader(RUTA_RECORD);
            linea = reader.readLine();
            String[] partes = linea.split(",");
            recordJugador = new RecordJugador(partes[0], Integer.parseInt(partes[1]));

        } catch (IOException e) {
            throw new RuntimeException(e);
        }finally{
            try {
                reader.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return recordJugador;
    }


    public Estado saveVariousRecords(RecordJugador recordJugador){

        String linea = recordJugador.getNombre()+","+ recordJugador.getPuntaje();

        try {
            writer = Files.newBufferedWriter(RUTA_RECORD, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            writer.write(linea);
            writer.newLine();
            estado = Estado.GUARDADO_OK;
        } catch (IOException e) {
            estado = Estado.GUARDADO_ERROR;
        }finally {
            try {
                writer.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return estado;
    }


    public List<RecordJugador> loadVariousRecord(){
        List<RecordJugador> registros = new ArrayList<>();
        String linea;

        try {
            reader = Files.newBufferedReader(RUTA_RECORD);
            linea = reader.readLine();
            while(linea!=null){
                String[] partes = linea.split(",");
                registros.add(new RecordJugador(partes[0], Integer.parseInt(partes[1])));
                linea = reader.readLine();
            }
            reader.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return registros;
    }
}

