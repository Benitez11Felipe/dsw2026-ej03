package app;

import data.Persistencia;
import views.ListarVehiculosView;

public class Program {
    public static void main(String[] args) {

        // Antes no se ejecutaba y la lista de vehículos estaba vacía,
        // por lo que la tabla no mostraba información.
        Persistencia.inicializar();
        ListarVehiculosView view = new ListarVehiculosView();

        view.setVisible(true);

    }

}