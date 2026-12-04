package com.quinteros.bibliotecamunicipal;

/*  // Iniciar Base de datos y cargar datos
import com.quinteros.bibliotecamunicipal.database.DatosIniciales;
import com.quinteros.bibliotecamunicipal.database.TablaMaterial;
 */
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class BibliotecaApplication extends Application {
/*  // Iniciar Base de datos y cargar datos
    @Override
    public void init() throws Exception {
        TablaMaterial.inicializar();
        DatosIniciales.cargar();
    }
*/

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(BibliotecaApplication.class.getResource("biblioteca-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1024, 768);
        stage.setTitle("Biblioteca Municipal");
        stage.setScene(scene);
        stage.show();
    }
}
