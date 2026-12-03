package co.edu.univalle.poe.mvc.controller;

import co.edu.univalle.poe.mvc.model.Estado;
import co.edu.univalle.poe.mvc.model.Record;
import co.edu.univalle.poe.mvc.model.RecordJugador;
import co.edu.univalle.poe.mvc.model.RecordSerializable;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

import java.util.List;

public class RecordController {
    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtPuntaje;

    @FXML
    private Label lblMensaje;

    private Record record;

    public RecordController(){
        record = new Record();
    }

    @FXML
    public void guardarDatos(){

        String nombre = txtNombre.getText().strip();

        if (nombre.isEmpty()) {
            lblMensaje.setText("Ingrese el nombre del jugador.");
            return;
        }

        int puntaje;

        try {
            puntaje = Integer.parseInt(txtPuntaje.getText().strip());
        } catch (NumberFormatException e) {
            lblMensaje.setText("Ingrese un puntaje entero válido.");
            return;
        }

        if (puntaje < 0) {
            lblMensaje.setText("El puntaje debe ser mayor o igual a cero.");
            return;
        }

        RecordJugador recordJugador = new RecordJugador(nombre, puntaje);

        Estado estado;
        //estado = record.saveRecord(recordJugador);
        estado = record.saveVariousRecords(recordJugador);
        mostrarMensaje(estado,"");
    }

    @FXML
    public void cargarDatos(){
        /*RecordJugador recordJugador = record.loadRecord();
        txtNombre.setText(recordJugador.getNombre());
        txtPuntaje.setText(Integer.toString(recordJugador.getPuntaje()));*/

        List<RecordJugador> registros = record.loadVariousRecord();
        String salida="";

        for(RecordJugador recordJugador : registros){
            salida += "\n"+recordJugador.getNombre()+" - "+recordJugador.getPuntaje();
        }

        mostrarMensaje(Estado.MOSTRAR_RECORDS, salida);
    }

    private void mostrarMensaje(Estado estado, String salida){
        Alert alerta;
        switch (estado){
            case GUARDADO_OK:
                alerta = new Alert(Alert.AlertType.INFORMATION);
                alerta.setTitle("Guardado Existoso");
                alerta.setHeaderText("Datos guardados en archivo");
                alerta.setContentText("Se han guardado los datos existosamente");
                alerta.showAndWait();
                limpiarCajasTexto();
                break;
            case GUARDADO_ERROR:
                alerta = new Alert(Alert.AlertType.ERROR);
                alerta.setTitle("Error al guardar los datos");
                alerta.setHeaderText("No se han podido guardar los datos");
                alerta.setContentText("Se ha presentado una falla al intentar acceder al archivo");
                alerta.showAndWait();
                limpiarCajasTexto();
                break;
            case MOSTRAR_RECORDS:alerta = new Alert(Alert.AlertType.INFORMATION);
                alerta.setTitle("Datos almacenados");
                alerta.setHeaderText("Judador - Puntaje");
                alerta.setContentText(salida);
                alerta.showAndWait();
                limpiarCajasTexto();
                break;
        }
    }

    private void limpiarCajasTexto(){
        txtNombre.setText("");
        txtPuntaje.setText("");
    }

    /*private void mostrarGuardado(Estado estado) {
        Label visto = new Label();
        Circle fondo;
        if (estado == Estado.OK){
            fondo = new Circle(9, Color.web("#3A8C16"));
            visto.setText("✓");
            visto.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        }else{
            fondo = new Circle(9, Color.web("#C62828"));
            visto.setText("X");
            visto.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        }

        StackPane icono = new StackPane(fondo, visto);

        lblMensaje.setGraphic(icono);
        lblMensaje.setGraphicTextGap(6);
        lblMensaje.setText("Récord guardado");
        lblMensaje.setVisible(true);
    }*/

    @FXML
    public void guardarDatosSerializado(){
        RecordJugador recordJugador = new RecordJugador(txtNombre.getText().strip(),Integer.parseInt(txtPuntaje.getText().strip()));
        RecordSerializable recordSerializable = new RecordSerializable();
        recordSerializable.serializarObjeto(recordJugador);
        limpiarCajasTexto();
    }

    @FXML
    public void cargarDatosDeSerializado(){
        RecordSerializable recordSerializable = new RecordSerializable();
        RecordJugador recordJugador = recordSerializable.deserializarObjeto();
        txtNombre.setText(recordJugador.getNombre());
        txtPuntaje.setText(String.valueOf(recordJugador.getPuntaje()));
    }

}
