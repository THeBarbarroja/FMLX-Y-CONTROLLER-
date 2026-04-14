package app.controller;

import app.model.Inscripcion;
import app.service.InscripcionService;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class InscripcionController {
	@FXML private TextField txtAlumno;
	@FXML private TextField txtCurso;
	@FXML private TextField txtHoras;
	
	@FXML private Label lblhoras;
	@FXML private Label lblerror;
	@FXML private Button btnAgregar;
	@FXML private Button btnEliminar;
	@FXML private TableView <Inscripcion> tabla;
	InscripcionService serviceInscripcionService = new InscripcionService();
	@FXML
	public void initialize() {
		TableColumn<Inscripcion, String> colAlumno = new TableColumn<>("Alumno ");
	    TableColumn<Inscripcion, String> colCurso = new TableColumn<>("Curso ");
	    TableColumn<Inscripcion, Integer> colHoras = new TableColumn<>("Cantidad de horas");
	    
	    colCurso.setCellValueFactory(data ->
	    		new SimpleStringProperty(data.getValue().getCurso()));
	    
	    colAlumno.setCellValueFactory(data ->
		new SimpleStringProperty(data.getValue().getAlumno()));
	    
	    colHoras.setCellValueFactory(data ->
	    		new SimpleIntegerProperty(data.getValue().getHoras()).asObject());
	    
	    tabla.getColumns().addAll(colAlumno,colCurso,colHoras);
	    tabla.setItems(serviceInscripcionService.devolverLista());
	
	}
	@FXML
	public void agregar() {
		try {
        	serviceInscripcionService.crearInscripcion(txtAlumno.getText(),txtCurso.getText(),txtHoras.getText());
        	lblhoras.setText("Horas Totales: "+serviceInscripcionService.calcularHoras());
        	 txtAlumno.clear();
             txtCurso.clear();
             txtHoras.clear();
        }catch(Exception ex) {
        	lblerror.setText("ERROR: "+ex.getMessage());

        }
	  };	
	@FXML
	public void eliminar() {
		Inscripcion seleccionado=tabla.getSelectionModel().getSelectedItem();
    	if(seleccionado!= null ) {
    		serviceInscripcionService.removerInscripcion(seleccionado);
    		lblhoras.setText("Horas Totales: "+serviceInscripcionService.calcularHoras());
    	}
    	
	 };
	}
