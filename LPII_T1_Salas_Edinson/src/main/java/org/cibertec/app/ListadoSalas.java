package org.cibertec.app;

import java.text.SimpleDateFormat;
import java.util.List;
import org.cibertec.controlador.InventarioJpaController;
import org.cibertec.controlador.ProductosJpaController;
import org.cibertec.model.Inventario;
import org.cibertec.model.Productos;

public class ListadoSalas {

    public static void main(String[] args) {
        System.out.println("LISTADO DE INVENTARIOS REGISTRADOS ===\n");

        InventarioJpaController inventarioDAO = new InventarioJpaController();
        ProductosJpaController productoDAO = new ProductosJpaController();

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        List<Inventario> lista = inventarioDAO.findAllInventario();

        if (lista.isEmpty()) {
            System.out.println("No hay inventarios registrados.");
        } else {
            for (Inventario inv : lista) {
                Productos prod = productoDAO.findProductoById(inv.getIdProd());

                String nombreProd = (prod != null) ? prod.getNomProd() : "Desconocido";
                int categoria = (prod != null) ? prod.getIdCate() : 0;
          
                System.out.println("-------------------------------------------");
                System.out.println("N° Inventario : " + inv.getNroInventario());
                System.out.println("Fecha         : " + sdf.format(inv.getFecha()));
                System.out.println("Producto      : " + nombreProd);
                System.out.println("Categoría     : " + categoria);
                System.out.println("Costo Ingreso : " + inv.getCostoIngreso());
            }

            System.out.println("-------------------------------------------");
        }
    }
}
